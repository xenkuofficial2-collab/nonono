package defpackage;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class YDVLxK1bf implements WfVAZebBs {
    public static final Pattern wZgCypW = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    public final dsS3s AAWjF6fH;
    public final boolean ADIKda;
    public LinkedHashMap ETXmI;
    public float yzolvGg = -3.4028235E38f;
    public float LyrUgTu = -3.4028235E38f;
    public final xi0 QVd7WzeM = new xi0();

    public YDVLxK1bf(List list) {
        if (list == null || list.isEmpty()) {
            this.ADIKda = false;
            this.AAWjF6fH = null;
            return;
        }
        this.ADIKda = true;
        byte[] bArr = (byte[]) list.get(0);
        Charset charset = StandardCharsets.UTF_8;
        String str = new String(bArr, charset);
        PoseTrack_ATPsxy9L.IexGxNR(str.startsWith("Format:"));
        dsS3s f6rOkeW = dsS3s.f6rOkeW(str);
        f6rOkeW.getClass();
        this.AAWjF6fH = f6rOkeW;
        f6rOkeW(new xi0((byte[]) list.get(1)), charset);
    }

    public static int ezDzCv6(long j, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                i = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j) {
                i = size + 1;
                break;
            }
        }
        arrayList.add(i, Long.valueOf(j));
        arrayList2.add(i, i == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i - 1)));
        return i;
    }

    public static long whjgU(String str) {
        Matcher matcher = wZgCypW.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String group = matcher.group(1);
        String str2 = to0.f6rOkeW;
        long parseLong = Long.parseLong(group) * 3600000000L;
        long parseLong2 = Long.parseLong(matcher.group(2)) * 60000000;
        return parseLong + parseLong2 + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:74:0x01b1. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a2 A[Catch: RuntimeException -> 0x01d1, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x01d1, blocks: (B:64:0x0196, B:66:0x01a2, B:73:0x01a9, B:68:0x01c0, B:75:0x01b4), top: B:63:0x0196 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c5  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // defpackage.WfVAZebBs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void QVd7WzeM(byte[] bArr, int i, int i2, Graphics_dVNAZ1rfE dvnaz1rfe) {
        dsS3s dss3s;
        Charset charset;
        dsS3s dss3s2;
        xi0 xi0Var;
        int parseInt;
        long whjgU;
        int i3;
        float f;
        float f2;
        int i4;
        Layout.Alignment alignment;
        int i5;
        PointF pointF;
        float f3;
        float f4;
        float f5;
        int i6;
        Integer num;
        dsS3s dss3s3;
        xi0 xi0Var2;
        Matcher matcher;
        int i7;
        Matcher matcher2;
        Matcher matcher3;
        boolean find;
        boolean find2;
        PointF pointF2;
        String str;
        String str2;
        int Ads_i8;
        YDVLxK1bf yDVLxK1bf = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        xi0 xi0Var3 = yDVLxK1bf.QVd7WzeM;
        xi0Var3.nccOKIk2y(i + i2, bArr);
        xi0Var3.JDp16(i);
        Charset VqSO4Lt = xi0Var3.VqSO4Lt();
        if (VqSO4Lt == null) {
            VqSO4Lt = StandardCharsets.UTF_8;
        }
        if (yDVLxK1bf.ADIKda) {
            dss3s = yDVLxK1bf.AAWjF6fH;
        } else {
            yDVLxK1bf.f6rOkeW(xi0Var3, VqSO4Lt);
            dss3s = null;
        }
        while (true) {
            String LyrUgTu = xi0Var3.LyrUgTu(VqSO4Lt);
            int UI_i9 = 1;
            if (LyrUgTu == null) {
                int i10 = 0;
                while (i10 < arrayList.size()) {
                    List list = (List) arrayList.get(i10);
                    if (list.isEmpty()) {
                        if (i10 != 0) {
                            i10++;
                        } else {
                            i10 = 0;
                        }
                    }
                    if (i10 == arrayList.size() - 1) {
                        Analytics_xd5R7wH.ADIKda();
                        return;
                    } else {
                        long longValue = ((Long) arrayList2.get(i10)).longValue();
                        dvnaz1rfe.mo5wZgCypW(new jc66USgmO(longValue, ((Long) arrayList2.get(i10 + 1)).longValue() - longValue, list));
                        i10++;
                    }
                }
                return;
            }
            if (LyrUgTu.startsWith("Format:")) {
                dss3s = dsS3s.f6rOkeW(LyrUgTu);
            } else {
                if (LyrUgTu.startsWith("Dialogue:")) {
                    if (dss3s == null) {
                        EffectDef_ZbzY8.EdgpIq("Skipping dialogue line before complete format: ".concat(LyrUgTu));
                    } else {
                        int i11 = dss3s.f6rOkeW;
                        PoseTrack_ATPsxy9L.IexGxNR(LyrUgTu.startsWith("Dialogue:"));
                        String substring = LyrUgTu.substring(9);
                        int i12 = dss3s.UgSSdblux;
                        String[] split = substring.split(",", i12);
                        if (split.length != i12) {
                            EffectDef_ZbzY8.EdgpIq("Skipping dialogue line with fewer columns than format: ".concat(LyrUgTu));
                        } else {
                            if (i11 != -1) {
                                try {
                                    parseInt = Integer.parseInt(split[i11].trim());
                                } catch (RuntimeException unused) {
                                    cJndfciT.nccOKIk2y(split[i11], "Fail to parse layer: ");
                                }
                                whjgU = whjgU(split[dss3s.whjgU]);
                                if (whjgU != -9223372036854775807L) {
                                    EffectDef_ZbzY8.EdgpIq("Skipping invalid timing: ".concat(LyrUgTu));
                                    charset = VqSO4Lt;
                                    dss3s2 = dss3s;
                                    xi0Var = xi0Var3;
                                } else {
                                    long whjgU2 = whjgU(split[dss3s.ezDzCv6]);
                                    if (whjgU2 == -9223372036854775807L || whjgU2 <= whjgU) {
                                        charset = VqSO4Lt;
                                        dss3s2 = dss3s;
                                        xi0Var = xi0Var3;
                                        EffectDef_ZbzY8.EdgpIq("Skipping invalid timing: ".concat(LyrUgTu));
                                    } else {
                                        LinkedHashMap linkedHashMap = yDVLxK1bf.ETXmI;
                                        tiLYYe30L tilyye30l = (linkedHashMap == null || (Ads_i8 = dss3s.ul9uLJUM) == -1) ? null : (tiLYYe30L) linkedHashMap.get(split[Ads_i8].trim());
                                        String str3 = split[dss3s.l844Z];
                                        Matcher matcher4 = PDDEupA.f6rOkeW.matcher(str3);
                                        PointF pointF3 = null;
                                        int i13 = -1;
                                        while (matcher4.find()) {
                                            String group = matcher4.group(UI_i9);
                                            group.getClass();
                                            Charset charset2 = VqSO4Lt;
                                            try {
                                                matcher2 = PDDEupA.whjgU.matcher(group);
                                                dss3s3 = dss3s;
                                            } catch (RuntimeException unused2) {
                                                dss3s3 = dss3s;
                                            }
                                            try {
                                                matcher3 = PDDEupA.ezDzCv6.matcher(group);
                                                find = matcher2.find();
                                                find2 = matcher3.find();
                                            } catch (RuntimeException unused3) {
                                                xi0Var2 = xi0Var3;
                                                try {
                                                    matcher = PDDEupA.ul9uLJUM.matcher(group);
                                                    if (matcher.find()) {
                                                    }
                                                    i7 = -1;
                                                    if (i7 != -1) {
                                                    }
                                                } catch (RuntimeException unused4) {
                                                }
                                                VqSO4Lt = charset2;
                                                dss3s = dss3s3;
                                                xi0Var3 = xi0Var2;
                                                UI_i9 = 1;
                                            }
                                            if (find) {
                                                if (find2) {
                                                    xi0Var2 = xi0Var3;
                                                    try {
                                                        StringBuilder sb = new StringBuilder(group.length() + 82);
                                                        sb.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                                                        sb.append(group);
                                                        sb.append("'");
                                                        EffectDef_ZbzY8.UhKhm3qDn(sb.toString());
                                                    } catch (RuntimeException unused5) {
                                                    }
                                                } else {
                                                    xi0Var2 = xi0Var3;
                                                }
                                                str = matcher2.group(1);
                                                str2 = matcher2.group(2);
                                            } else {
                                                xi0Var2 = xi0Var3;
                                                if (find2) {
                                                    String group2 = matcher3.group(1);
                                                    String group3 = matcher3.group(2);
                                                    str = group2;
                                                    str2 = group3;
                                                } else {
                                                    pointF2 = null;
                                                    if (pointF2 != null) {
                                                        pointF3 = pointF2;
                                                    }
                                                    matcher = PDDEupA.ul9uLJUM.matcher(group);
                                                    if (matcher.find()) {
                                                        String group4 = matcher.group(1);
                                                        if (group4 == null) {
                                                            throw null;
                                                        }
                                                        try {
                                                            i7 = Integer.parseInt(group4.trim());
                                                        } catch (NumberFormatException unused6) {
                                                        }
                                                        switch (i7) {
                                                            case 1:
                                                            case 2:
                                                            case 3:
                                                            case 4:
                                                            case 5:
                                                            case 6:
                                                            case 7:
                                                            case 8:
                                                            case 9:
                                                                break;
                                                            default:
                                                                EffectDef_ZbzY8.EdgpIq("Ignoring unknown alignment: ".concat(group4));
                                                                break;
                                                        }
                                                        if (i7 != -1) {
                                                            i13 = i7;
                                                            VqSO4Lt = charset2;
                                                            dss3s = dss3s3;
                                                            xi0Var3 = xi0Var2;
                                                            UI_i9 = 1;
                                                        }
                                                        VqSO4Lt = charset2;
                                                        dss3s = dss3s3;
                                                        xi0Var3 = xi0Var2;
                                                        UI_i9 = 1;
                                                    }
                                                    i7 = -1;
                                                    if (i7 != -1) {
                                                    }
                                                    VqSO4Lt = charset2;
                                                    dss3s = dss3s3;
                                                    xi0Var3 = xi0Var2;
                                                    UI_i9 = 1;
                                                }
                                            }
                                            if (str == null) {
                                                throw null;
                                            }
                                            float parseFloat = Float.parseFloat(str.trim());
                                            if (str2 == null) {
                                                throw null;
                                            }
                                            pointF2 = new PointF(parseFloat, Float.parseFloat(str2.trim()));
                                            if (pointF2 != null) {
                                            }
                                            matcher = PDDEupA.ul9uLJUM.matcher(group);
                                            if (matcher.find()) {
                                            }
                                            i7 = -1;
                                            if (i7 != -1) {
                                            }
                                            VqSO4Lt = charset2;
                                            dss3s = dss3s3;
                                            xi0Var3 = xi0Var2;
                                            UI_i9 = 1;
                                        }
                                        charset = VqSO4Lt;
                                        dss3s2 = dss3s;
                                        xi0Var = xi0Var3;
                                        String replace = PDDEupA.f6rOkeW.matcher(str3).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                        float f6 = yDVLxK1bf.yzolvGg;
                                        float UI_f7 = yDVLxK1bf.LyrUgTu;
                                        SpannableString spannableString = new SpannableString(replace);
                                        if (tilyye30l != null) {
                                            boolean Ads_z = tilyye30l.HFMOOd6dn;
                                            Integer num2 = tilyye30l.ezDzCv6;
                                            if (num2 != null) {
                                                f = -3.4028235E38f;
                                                spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                            } else {
                                                f = -3.4028235E38f;
                                            }
                                            if (tilyye30l.AAWjF6fH == 3 && (num = tilyye30l.ul9uLJUM) != null) {
                                                spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                            }
                                            float f8 = tilyye30l.l844Z;
                                            if (f8 == f || UI_f7 == f) {
                                                f5 = -3.4028235E38f;
                                                i6 = Integer.MIN_VALUE;
                                            } else {
                                                f5 = f8 / UI_f7;
                                                i6 = 1;
                                            }
                                            boolean z2 = tilyye30l.UgSSdblux;
                                            if (z2 && Ads_z) {
                                                i3 = 0;
                                                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                            } else {
                                                i3 = 0;
                                                if (z2) {
                                                    spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                                } else if (Ads_z) {
                                                    spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                                }
                                            }
                                            if (tilyye30l.pCMOplmOO) {
                                                spannableString.setSpan(new UnderlineSpan(), i3, spannableString.length(), 33);
                                            }
                                            if (tilyye30l.ADIKda) {
                                                spannableString.setSpan(new StrikethroughSpan(), i3, spannableString.length(), 33);
                                            }
                                            f2 = f5;
                                            i4 = i6;
                                        } else {
                                            i3 = 0;
                                            f = -3.4028235E38f;
                                            f2 = -3.4028235E38f;
                                            i4 = Integer.MIN_VALUE;
                                        }
                                        int i14 = i13;
                                        if (i14 == -1) {
                                            i14 = tilyye30l != null ? tilyye30l.whjgU : -1;
                                        }
                                        switch (i14) {
                                            case 0:
                                            default:
                                                cJndfciT.rGxYDgGQl(np0.ezDzCv6(i14, 19), i14, "Unknown alignment: ");
                                            case -1:
                                                alignment = null;
                                                break;
                                            case 1:
                                            case 4:
                                            case 7:
                                                alignment = Layout.Alignment.ALIGN_NORMAL;
                                                break;
                                            case 2:
                                            case 5:
                                            case 8:
                                                alignment = Layout.Alignment.ALIGN_CENTER;
                                                break;
                                            case 3:
                                            case 6:
                                            case 9:
                                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                break;
                                        }
                                        int i15 = Integer.MIN_VALUE;
                                        switch (i14) {
                                            case 0:
                                            default:
                                                cJndfciT.rGxYDgGQl(np0.ezDzCv6(i14, 19), i14, "Unknown alignment: ");
                                            case -1:
                                                i5 = Integer.MIN_VALUE;
                                                break;
                                            case 1:
                                            case 4:
                                            case 7:
                                                i5 = i3;
                                                break;
                                            case 2:
                                            case 5:
                                            case 8:
                                                i5 = 1;
                                                break;
                                            case 3:
                                            case 6:
                                            case 9:
                                                i5 = 2;
                                                break;
                                        }
                                        switch (i14) {
                                            case -1:
                                                pointF = pointF3;
                                                break;
                                            case 0:
                                            default:
                                                cJndfciT.rGxYDgGQl(np0.ezDzCv6(i14, 19), i14, "Unknown alignment: ");
                                                pointF = pointF3;
                                                break;
                                            case 1:
                                            case 2:
                                            case 3:
                                                pointF = pointF3;
                                                i15 = 2;
                                                break;
                                            case 4:
                                            case 5:
                                            case 6:
                                                pointF = pointF3;
                                                i15 = 1;
                                                break;
                                            case 7:
                                            case 8:
                                            case 9:
                                                i15 = i3;
                                                pointF = pointF3;
                                                break;
                                        }
                                        if (pointF == null || UI_f7 == f || f6 == f) {
                                            float Ads_f9 = i5 != 0 ? i5 != 1 ? i5 != 2 ? f : 0.95f : 0.5f : 0.05f;
                                            f3 = i15 != 0 ? i15 != 1 ? i15 != 2 ? f : 0.95f : 0.5f : 0.05f;
                                            f4 = Ads_f9;
                                        } else {
                                            float f10 = pointF.x / f6;
                                            f3 = pointF.y / UI_f7;
                                            f4 = f10;
                                        }
                                        Graphics_my myVar = new Graphics_my(spannableString, alignment, null, null, f3, i3, i15, f4, i5, i4, f2, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, TimelineKeyframeEngine.ezDzCv6, parseInt);
                                        int ezDzCv6 = ezDzCv6(whjgU2, arrayList2, arrayList);
                                        for (int ezDzCv62 = ezDzCv6(whjgU, arrayList2, arrayList); ezDzCv62 < ezDzCv6; ezDzCv62++) {
                                            ((List) arrayList.get(ezDzCv62)).add(myVar);
                                        }
                                    }
                                }
                                yDVLxK1bf = this;
                                VqSO4Lt = charset;
                                dss3s = dss3s2;
                                xi0Var3 = xi0Var;
                            }
                            parseInt = 0;
                            whjgU = whjgU(split[dss3s.whjgU]);
                            if (whjgU != -9223372036854775807L) {
                            }
                            yDVLxK1bf = this;
                            VqSO4Lt = charset;
                            dss3s = dss3s2;
                            xi0Var3 = xi0Var;
                        }
                    }
                }
                charset = VqSO4Lt;
                dss3s2 = dss3s;
                xi0Var = xi0Var3;
                yDVLxK1bf = this;
                VqSO4Lt = charset;
                dss3s = dss3s2;
                xi0Var3 = xi0Var;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW(xi0 xi0Var, Charset charset) {
        tiLYYe30L tilyye30l;
        String trim;
        int i;
        Integer f6rOkeW;
        Integer f6rOkeW2;
        float f;
        boolean Ads_z;
        boolean z2;
        boolean z3;
        boolean Ads_z4;
        int i2;
        int i3;
        int parseInt;
        int i4;
        while (true) {
            String LyrUgTu = xi0Var.LyrUgTu(charset);
            if (LyrUgTu == null) {
                return;
            }
            int i5 = 91;
            int i6 = 0;
            if ("[Script Info]".equalsIgnoreCase(LyrUgTu)) {
                while (true) {
                    String LyrUgTu2 = xi0Var.LyrUgTu(charset);
                    if (LyrUgTu2 == null) {
                        break;
                    }
                    if (xi0Var.wG8XtF() != 0) {
                        if ((xi0Var.rGxYDgGQl(charset) != 0 ? EffectDef_QiFiuoIc.AAWjF6fH(r2 >>> 8) : 1114112) == 91) {
                            break;
                        }
                    }
                    String[] split = LyrUgTu2.split(":");
                    if (split.length == 2) {
                        String tGbU5au = EffectDef_p54LN8d.tGbU5au(split[0].trim());
                        switch (tGbU5au.hashCode()) {
                            case 1879649548:
                                if (!tGbU5au.equals("playresx")) {
                                    break;
                                } else {
                                    this.yzolvGg = Float.parseFloat(split[1].trim());
                                    break;
                                }
                            case 1879649549:
                                if (!tGbU5au.equals("playresy")) {
                                    break;
                                } else {
                                    try {
                                        this.LyrUgTu = Float.parseFloat(split[1].trim());
                                        break;
                                    } catch (NumberFormatException unused) {
                                        break;
                                    }
                                }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(LyrUgTu)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (true) {
                    GLRender_rvaodXcE rvaodxce = null;
                    while (true) {
                        String LyrUgTu3 = xi0Var.LyrUgTu(charset);
                        if (LyrUgTu3 != null) {
                            if (xi0Var.wG8XtF() != 0) {
                                if ((xi0Var.rGxYDgGQl(charset) != 0 ? EffectDef_QiFiuoIc.AAWjF6fH(r0 >>> 8) : 1114112) == i5) {
                                }
                            }
                            if (LyrUgTu3.startsWith("Format:")) {
                                String[] split2 = TextUtils.split(LyrUgTu3.substring(7), ",");
                                int i7 = i6;
                                int Ads_i8 = -1;
                                int UI_i9 = -1;
                                int i10 = -1;
                                int i11 = -1;
                                int i12 = -1;
                                int i13 = -1;
                                int i14 = -1;
                                int i15 = -1;
                                int i16 = -1;
                                int i17 = -1;
                                while (true) {
                                    int length = split2.length;
                                    if (i7 < length) {
                                        String tGbU5au2 = EffectDef_p54LN8d.tGbU5au(split2[i7].trim());
                                        switch (tGbU5au2.hashCode()) {
                                            case -1178781136:
                                                if (!tGbU5au2.equals("italic")) {
                                                    break;
                                                } else {
                                                    i14 = i7;
                                                    break;
                                                }
                                            case -1026963764:
                                                if (!tGbU5au2.equals("underline")) {
                                                    break;
                                                } else {
                                                    i15 = i7;
                                                    break;
                                                }
                                            case -192095652:
                                                if (!tGbU5au2.equals("strikeout")) {
                                                    break;
                                                } else {
                                                    i16 = i7;
                                                    break;
                                                }
                                            case -70925746:
                                                if (!tGbU5au2.equals("primarycolour")) {
                                                    break;
                                                } else {
                                                    i10 = i7;
                                                    break;
                                                }
                                            case 3029637:
                                                if (!tGbU5au2.equals("bold")) {
                                                    break;
                                                } else {
                                                    i13 = i7;
                                                    break;
                                                }
                                            case 3373707:
                                                if (!tGbU5au2.equals("name")) {
                                                    break;
                                                } else {
                                                    Ads_i8 = i7;
                                                    break;
                                                }
                                            case 366554320:
                                                if (!tGbU5au2.equals("fontsize")) {
                                                    break;
                                                } else {
                                                    i12 = i7;
                                                    break;
                                                }
                                            case 767321349:
                                                if (!tGbU5au2.equals("borderstyle")) {
                                                    break;
                                                } else {
                                                    i17 = i7;
                                                    break;
                                                }
                                            case 1767875043:
                                                if (!tGbU5au2.equals("alignment")) {
                                                    break;
                                                } else {
                                                    UI_i9 = i7;
                                                    break;
                                                }
                                            case 1988365454:
                                                if (!tGbU5au2.equals("outlinecolour")) {
                                                    break;
                                                } else {
                                                    i11 = i7;
                                                    break;
                                                }
                                        }
                                        i7++;
                                    } else if (Ads_i8 != -1) {
                                        rvaodxce = new GLRender_rvaodXcE(Ads_i8, UI_i9, i10, i11, i12, i13, i14, i15, i16, i17, length);
                                    }
                                }
                            } else {
                                if (LyrUgTu3.startsWith("Style:")) {
                                    if (rvaodxce == null) {
                                        EffectDef_ZbzY8.EdgpIq("Skipping 'Style:' line before 'Format:' line: ".concat(LyrUgTu3));
                                    } else {
                                        PoseTrack_ATPsxy9L.IexGxNR(LyrUgTu3.startsWith("Style:"));
                                        String[] split3 = TextUtils.split(LyrUgTu3.substring(6), ",");
                                        int length2 = split3.length;
                                        int i18 = rvaodxce.QVd7WzeM;
                                        if (length2 != i18) {
                                            String str = to0.f6rOkeW;
                                            Locale locale = Locale.US;
                                            StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("Skipping malformed 'Style:' line (expected ", " values, found ", i18, "): '", length2);
                                            qLct9R1Ik.append(LyrUgTu3);
                                            qLct9R1Ik.append("'");
                                            EffectDef_ZbzY8.EdgpIq(qLct9R1Ik.toString());
                                        } else {
                                            try {
                                                trim = split3[rvaodxce.f6rOkeW].trim();
                                                int i19 = rvaodxce.whjgU;
                                                if (i19 != -1) {
                                                    String trim2 = split3[i19].trim();
                                                    try {
                                                        i4 = Integer.parseInt(trim2.trim());
                                                    } catch (NumberFormatException unused2) {
                                                    }
                                                    switch (i4) {
                                                        case 1:
                                                        case 2:
                                                        case 3:
                                                        case 4:
                                                        case 5:
                                                        case 6:
                                                        case 7:
                                                        case 8:
                                                        case 9:
                                                            break;
                                                        default:
                                                            EffectDef_ZbzY8.EdgpIq("Ignoring unknown alignment: ".concat(String.valueOf(trim2)));
                                                            i4 = -1;
                                                            break;
                                                    }
                                                    i = i4;
                                                } else {
                                                    i = -1;
                                                }
                                                int i20 = rvaodxce.ezDzCv6;
                                                f6rOkeW = i20 != -1 ? tiLYYe30L.f6rOkeW(split3[i20].trim()) : null;
                                                int DataModel_i21 = rvaodxce.ul9uLJUM;
                                                f6rOkeW2 = DataModel_i21 != -1 ? tiLYYe30L.f6rOkeW(split3[DataModel_i21].trim()) : null;
                                                int i22 = rvaodxce.l844Z;
                                                float f2 = -3.4028235E38f;
                                                if (i22 != -1) {
                                                    String trim3 = split3[i22].trim();
                                                    try {
                                                        f2 = Float.parseFloat(trim3);
                                                    } catch (NumberFormatException e) {
                                                        StringBuilder sb = new StringBuilder(String.valueOf(trim3).length() + 29);
                                                        sb.append("Failed to parse font size: '");
                                                        sb.append(trim3);
                                                        sb.append("'");
                                                        EffectDef_ZbzY8.ABtCvv(sb.toString(), e);
                                                    }
                                                }
                                                f = f2;
                                                int i23 = rvaodxce.UgSSdblux;
                                                Ads_z = i23 != -1 && tiLYYe30L.whjgU(split3[i23].trim());
                                                int i24 = rvaodxce.HFMOOd6dn;
                                                z2 = i24 != -1 && tiLYYe30L.whjgU(split3[i24].trim());
                                                int i25 = rvaodxce.pCMOplmOO;
                                                z3 = i25 != -1 && tiLYYe30L.whjgU(split3[i25].trim());
                                                int i26 = rvaodxce.ADIKda;
                                                Ads_z4 = i26 != -1 && tiLYYe30L.whjgU(split3[i26].trim());
                                                i2 = rvaodxce.AAWjF6fH;
                                            } catch (RuntimeException e2) {
                                                StringBuilder sb2 = new StringBuilder(LyrUgTu3.length() + 36);
                                                sb2.append("Skipping malformed 'Style:' line: '");
                                                sb2.append(LyrUgTu3);
                                                sb2.append("'");
                                                EffectDef_ZbzY8.ABtCvv(sb2.toString(), e2);
                                            }
                                            if (i2 != -1) {
                                                String trim4 = split3[i2].trim();
                                                try {
                                                    parseInt = Integer.parseInt(trim4.trim());
                                                } catch (NumberFormatException unused3) {
                                                }
                                                if (parseInt == 1 || parseInt == 3) {
                                                    i3 = parseInt;
                                                    tilyye30l = new tiLYYe30L(trim, i, f6rOkeW, f6rOkeW2, f, Ads_z, z2, z3, Ads_z4, i3);
                                                    if (tilyye30l != null) {
                                                        linkedHashMap.put(tilyye30l.f6rOkeW, tilyye30l);
                                                    }
                                                }
                                                EffectDef_ZbzY8.EdgpIq("Ignoring unknown BorderStyle: ".concat(String.valueOf(trim4)));
                                            }
                                            i3 = -1;
                                            tilyye30l = new tiLYYe30L(trim, i, f6rOkeW, f6rOkeW2, f, Ads_z, z2, z3, Ads_z4, i3);
                                            if (tilyye30l != null) {
                                            }
                                        }
                                        tilyye30l = null;
                                        if (tilyye30l != null) {
                                        }
                                    }
                                }
                                i5 = 91;
                                i6 = 0;
                            }
                        }
                    }
                }
                this.ETXmI = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(LyrUgTu)) {
                EffectDef_ZbzY8.UhKhm3qDn("[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(LyrUgTu)) {
                return;
            }
        }
    }
}
