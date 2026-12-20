package defpackage;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class txnOcFrAq implements WfVAZebBs {
    public static final Pattern ETXmI = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");
    public static final Pattern yzolvGg = Pattern.compile("\\{\\\\.*?\\}");
    public final StringBuilder ADIKda = new StringBuilder();
    public final ArrayList AAWjF6fH = new ArrayList();
    public final xi0 QVd7WzeM = new xi0();

    public static long f6rOkeW(Matcher matcher, int i) {
        String group = matcher.group(i + 1);
        long parseLong = group != null ? Long.parseLong(group) * 3600000 : 0L;
        String group2 = matcher.group(i + 2);
        group2.getClass();
        long parseLong2 = (Long.parseLong(group2) * 60000) + parseLong;
        String group3 = matcher.group(i + 3);
        group3.getClass();
        long parseLong3 = (Long.parseLong(group3) * 1000) + parseLong2;
        String group4 = matcher.group(i + 4);
        if (group4 != null) {
            parseLong3 += Long.parseLong(group4);
        }
        return parseLong3 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0132, code lost:
    
        if (r8.equals("{\\Timeline_an1}") != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010a, code lost:
    
        if (r8.equals("{\\an9}") != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012c, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0143, code lost:
    
        if (r8.equals("{\\an9}") != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0155, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x014c, code lost:
    
        if (r8.equals("{\\an8}") != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0153, code lost:
    
        if (r8.equals("{\\an7}") != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x015b, code lost:
    
        if (r8.equals("{\\an3}") != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x016d, code lost:
    
        r8 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0164, code lost:
    
        if (r8.equals("{\\an2}") != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x016b, code lost:
    
        if (r8.equals("{\\Timeline_an1}") != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0111, code lost:
    
        if (r8.equals("{\\an7}") != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0134, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x011a, code lost:
    
        if (r8.equals("{\\an6}") != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0123, code lost:
    
        if (r8.equals("{\\an4}") != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x012a, code lost:
    
        if (r8.equals("{\\an3}") != false) goto L55;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // defpackage.WfVAZebBs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void QVd7WzeM(byte[] bArr, int i, int i2, Graphics_dVNAZ1rfE dvnaz1rfe) {
        String str;
        int i3;
        int i4;
        float f;
        Graphics_my myVar;
        xi0 xi0Var = this.QVd7WzeM;
        xi0Var.nccOKIk2y(i + i2, bArr);
        xi0Var.JDp16(i);
        Charset VqSO4Lt = xi0Var.VqSO4Lt();
        if (VqSO4Lt == null) {
            VqSO4Lt = StandardCharsets.UTF_8;
        }
        while (true) {
            String LyrUgTu = xi0Var.LyrUgTu(VqSO4Lt);
            if (LyrUgTu == null) {
                return;
            }
            if (!LyrUgTu.isEmpty()) {
                try {
                    Integer.parseInt(LyrUgTu);
                    String LyrUgTu2 = xi0Var.LyrUgTu(VqSO4Lt);
                    if (LyrUgTu2 == null) {
                        EffectDef_ZbzY8.EdgpIq("Unexpected end");
                        return;
                    }
                    Matcher matcher = ETXmI.matcher(LyrUgTu2);
                    if (matcher.matches()) {
                        long f6rOkeW = f6rOkeW(matcher, 1);
                        long f6rOkeW2 = f6rOkeW(matcher, 6);
                        StringBuilder sb = this.ADIKda;
                        int i5 = 0;
                        sb.setLength(0);
                        ArrayList arrayList = this.AAWjF6fH;
                        arrayList.clear();
                        String LyrUgTu3 = xi0Var.LyrUgTu(VqSO4Lt);
                        while (!TextUtils.isEmpty(LyrUgTu3)) {
                            if (sb.length() > 0) {
                                sb.append("<br>");
                            }
                            String trim = LyrUgTu3.trim();
                            StringBuilder sb2 = new StringBuilder(trim);
                            Matcher matcher2 = yzolvGg.matcher(trim);
                            int i6 = i5;
                            while (matcher2.find()) {
                                String group = matcher2.group();
                                arrayList.add(group);
                                int start = matcher2.start() - i6;
                                int length = group.length();
                                sb2.replace(start, start + length, "");
                                i6 += length;
                            }
                            sb.append(sb2.toString());
                            LyrUgTu3 = xi0Var.LyrUgTu(VqSO4Lt);
                            i5 = 0;
                        }
                        Spanned fromHtml = Html.fromHtml(sb.toString());
                        int i7 = 0;
                        while (true) {
                            if (i7 < arrayList.size()) {
                                str = (String) arrayList.get(i7);
                                if (!str.matches("\\{\\\\an[1-9]\\}")) {
                                    i7++;
                                }
                            } else {
                                str = null;
                            }
                        }
                        if (str == null) {
                            myVar = new Graphics_my(fromHtml, null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, TimelineKeyframeEngine.ezDzCv6, 0);
                        } else {
                            switch (str.hashCode()) {
                                case -685620710:
                                    break;
                                case -685620648:
                                    break;
                                case -685620617:
                                    break;
                                case -685620555:
                                    break;
                                case -685620524:
                                    break;
                                case -685620462:
                                    break;
                                default:
                                    i3 = 1;
                                    break;
                            }
                            switch (str.hashCode()) {
                                case -685620710:
                                    break;
                                case -685620679:
                                    break;
                                case -685620648:
                                    break;
                                case -685620524:
                                    break;
                                case -685620493:
                                    break;
                                case -685620462:
                                    break;
                                default:
                                    i4 = 1;
                                    break;
                            }
                            float f2 = 0.08f;
                            if (i3 == 0) {
                                f = 0.08f;
                            } else if (i3 == 1) {
                                f = 0.5f;
                            } else {
                                if (i3 != 2) {
                                    Analytics_hLre3N.whjgU();
                                    return;
                                }
                                f = 0.92f;
                            }
                            if (i4 != 0) {
                                if (i4 == 1) {
                                    f2 = 0.5f;
                                } else {
                                    if (i4 != 2) {
                                        Analytics_hLre3N.whjgU();
                                        return;
                                    }
                                    f2 = 0.92f;
                                }
                            }
                            myVar = new Graphics_my(fromHtml, null, null, null, f2, 0, i4, f, i3, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, TimelineKeyframeEngine.ezDzCv6, 0);
                        }
                        dvnaz1rfe.mo5wZgCypW(new jc66USgmO(f6rOkeW, f6rOkeW2 - f6rOkeW, h41.VqSO4Lt(myVar)));
                    } else {
                        EffectDef_ZbzY8.EdgpIq("Skipping invalid timing: ".concat(LyrUgTu2));
                    }
                } catch (NumberFormatException unused) {
                    EffectDef_ZbzY8.EdgpIq("Skipping invalid index: ".concat(LyrUgTu));
                }
            }
        }
    }
}
