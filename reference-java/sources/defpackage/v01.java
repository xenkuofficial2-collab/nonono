package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.File;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final /* synthetic */ class v01 implements Ko0TMs, aeJj2uU, ioOCTPw, F9alLhgA, WfVAZebBs, ZqhwpIqb, dPByL, m32, t90, zt, y71, rd1 {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object QVd7WzeM;

    public v01(xPgZWIjS xpgzwijs) {
        this.ADIKda = 13;
        UI_uv0 uv0Var = new UI_uv0(20, xpgzwijs);
        int i = 1;
        VEpzW f6rOkeW = VEpzW.f6rOkeW(new i3EDf2(uv0Var, i));
        VEpzW f6rOkeW2 = VEpzW.f6rOkeW(new MediaCodec_y40(uv0Var, 12, f6rOkeW));
        VEpzW f6rOkeW3 = VEpzW.f6rOkeW(Timeline_xc1.UgSSdblux);
        int i2 = 14;
        VEpzW f6rOkeW4 = VEpzW.f6rOkeW(new Analytics_xm(f6rOkeW2, i2, f6rOkeW));
        VEpzW f6rOkeW5 = VEpzW.f6rOkeW(new z52(uv0Var, f6rOkeW3, f6rOkeW4));
        VEpzW f6rOkeW6 = VEpzW.f6rOkeW(new UI_UCRH6ME(18, uv0Var));
        N8df0 n8df0 = new N8df0();
        VEpzW f6rOkeW7 = VEpzW.f6rOkeW(Timeline_an1.HFMOOd6dn);
        VEpzW f6rOkeW8 = VEpzW.f6rOkeW(new UI_un0(f6rOkeW2, n8df0, f6rOkeW3, f6rOkeW7));
        VEpzW f6rOkeW9 = VEpzW.f6rOkeW(Timeline_lw0.ul9uLJUM);
        VEpzW f6rOkeW10 = VEpzW.f6rOkeW(new MLInfer_uJAF4F(f6rOkeW8, n8df0, VEpzW.f6rOkeW(new oQfpX(f6rOkeW2, n8df0, f6rOkeW9, f6rOkeW3, f6rOkeW4, 0)), VEpzW.f6rOkeW(new N8df0(f6rOkeW2)), VEpzW.f6rOkeW(new UI_ld9AgrP2i(17, f6rOkeW2)), VEpzW.f6rOkeW(new t1(f6rOkeW2, n8df0, f6rOkeW8, f6rOkeW7, f6rOkeW3, f6rOkeW4)), VEpzW.f6rOkeW(new MediaCodec_y40(f6rOkeW2, 13, n8df0)), VEpzW.f6rOkeW(new oQfpX(f6rOkeW2, n8df0, f6rOkeW8, f6rOkeW7, f6rOkeW3, 1)), VEpzW.f6rOkeW(new FWsdCganb(f6rOkeW8, f6rOkeW2, VEpzW.f6rOkeW(new GLRender_qv0(n8df0)), i)), 8));
        VEpzW f6rOkeW11 = VEpzW.f6rOkeW(EffectDef_a21.ul9uLJUM);
        VEpzW f6rOkeW12 = VEpzW.f6rOkeW(new MLInfer_uJAF4F(uv0Var, f6rOkeW8, f6rOkeW10, n8df0, f6rOkeW3, f6rOkeW11, f6rOkeW7, VEpzW.f6rOkeW(EffectDef_b22.VqSO4Lt), f6rOkeW4, 7));
        VEpzW f6rOkeW13 = VEpzW.f6rOkeW(new UI_un0(29, uv0Var, f6rOkeW5, VEpzW.f6rOkeW(new Graphics_vIPEtc6(f6rOkeW6, f6rOkeW12, f6rOkeW3, uv0Var, f6rOkeW, f6rOkeW7, f6rOkeW4))));
        if (n8df0.AAWjF6fH != null) {
            Analytics_xd5R7wH.ADIKda();
            throw null;
        }
        n8df0.AAWjF6fH = f6rOkeW13;
        int i3 = 0;
        this.AAWjF6fH = VEpzW.f6rOkeW(new WorkMgr_kKz4q(VEpzW.f6rOkeW(new wCoRN(f6rOkeW2, n8df0, f6rOkeW12, f6rOkeW9, VEpzW.f6rOkeW(new i3EDf2(uv0Var, i3)), f6rOkeW8, f6rOkeW3, f6rOkeW11, f6rOkeW7, f6rOkeW4)), 15, uv0Var));
        this.QVd7WzeM = VEpzW.f6rOkeW(new FWsdCganb(f6rOkeW8, f6rOkeW10, VEpzW.f6rOkeW(new gUgBW1mY(i2, uv0Var)), i3));
    }

    public static boolean ezDzCv6(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static final at1 wZgCypW(at1 at1Var, List list) {
        HashMap hashMap = new HashMap(at1Var.f6rOkeW);
        HashSet hashSet = new HashSet(list);
        for (String str : at1Var.f6rOkeW.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new at1(hashMap);
    }

    @Override // defpackage.Ko0TMs
    public w42 AAWjF6fH(Object obj) {
        Boolean bool = (Boolean) obj;
        Analytics_TUrrQLH tUrrQLH = (Analytics_TUrrQLH) this.QVd7WzeM;
        if (bool.booleanValue()) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            boolean booleanValue = bool.booleanValue();
            Graphics_VfGLH9F vfGLH9F = tUrrQLH.whjgU;
            if (booleanValue) {
                ((pvwaZB) vfGLH9F.yzolvGg).ezDzCv6(null);
                return ((w42) this.AAWjF6fH).QVd7WzeM((oTeQW) tUrrQLH.l844Z.AAWjF6fH, new GLRender_qv0(this));
            }
            vfGLH9F.getClass();
            Analytics_xd5R7wH.UgSSdblux("An invalid data collection token was used.");
            return null;
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        Ads_VXsn68o vXsn68o = tUrrQLH.HFMOOd6dn;
        Iterator it = Ads_VXsn68o.HFMOOd6dn(((File) vXsn68o.QVd7WzeM).listFiles(Analytics_TUrrQLH.qLct9R1Ik)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        Ads_VXsn68o vXsn68o2 = ((AekjZoDu) tUrrQLH.yzolvGg.AAWjF6fH).whjgU;
        AekjZoDu.whjgU(Ads_VXsn68o.HFMOOd6dn(((File) vXsn68o2.yzolvGg).listFiles()));
        AekjZoDu.whjgU(Ads_VXsn68o.HFMOOd6dn(((File) vXsn68o2.LyrUgTu).listFiles()));
        AekjZoDu.whjgU(Ads_VXsn68o.HFMOOd6dn(((File) vXsn68o2.wZgCypW).listFiles()));
        tUrrQLH.VqSO4Lt.ezDzCv6(null);
        return PoseTrack_RG1xsfDXV.wZgCypW(null);
    }

    @Override // defpackage.F9alLhgA
    public void ADIKda(w42 w42Var) {
        PH81W6B ph81w6b = (PH81W6B) this.AAWjF6fH;
        pvwaZB pvwazb = (pvwaZB) this.QVd7WzeM;
        synchronized (ph81w6b.UgSSdblux) {
            ph81w6b.l844Z.remove(pvwazb);
        }
    }

    @Override // defpackage.rd1
    public Object ETXmI(b91 b91Var) {
        return ((qd1) this.AAWjF6fH).f6rOkeW(b91Var.f6rOkeW, ((sd1) this.QVd7WzeM).ul9uLJUM());
    }

    public void HFMOOd6dn(Bundle bundle) {
        UI_FuAjQFs3g fuAjQFs3g = (UI_FuAjQFs3g) this.AAWjF6fH;
        Bundle YjE2wtb2 = ModelVideoImportPipeline.YjE2wtb2((DataModel_yluye[]) Arrays.copyOf(new DataModel_yluye[0], 0));
        Bundle bundle2 = (Bundle) fuAjQFs3g.pCMOplmOO;
        if (bundle2 != null) {
            YjE2wtb2.putAll(bundle2);
        }
        synchronized (((QU1NFV) fuAjQFs3g.UgSSdblux)) {
            for (Map.Entry entry : ((LinkedHashMap) fuAjQFs3g.HFMOOd6dn).entrySet()) {
                String str = (String) entry.getKey();
                Bundle f6rOkeW = ((oQdCu) entry.getValue()).f6rOkeW();
                str.getClass();
                YjE2wtb2.putBundle(str, f6rOkeW);
            }
        }
        if (YjE2wtb2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", YjE2wtb2);
    }

    public void K9OlLG() {
        WebView webView = (WebView) this.AAWjF6fH;
        String l844Z = ((ns0) this.QVd7WzeM).l844Z();
        int i = cC10bBuk2.f6rOkeW;
        if (!so0X0XY.ezDzCv6.whjgU()) {
            throw so0X0XY.f6rOkeW();
        }
        ((WebViewProviderBoundaryInterface) cC10bBuk2.f6rOkeW(webView).AAWjF6fH).removeWebMessageListener(l844Z);
    }

    public /* synthetic */ void LyrUgTu(at1 at1Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.AAWjF6fH).entrySet()) {
            if (entry.getKey() != null) {
                Analytics_hLre3N.K9OlLG();
                return;
            } else {
                List list = (List) entry.getValue();
                if (!wZgCypW(at1Var, list).equals(wZgCypW((at1) this.QVd7WzeM, list))) {
                    throw null;
                }
            }
        }
        this.QVd7WzeM = at1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:198:0x03a9, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0126, code lost:
    
        if (")".equals(defpackage.Yk7ffMD.whjgU(UI_r6, r8)) == false) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03f5  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r4v33, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [int] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // defpackage.WfVAZebBs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void QVd7WzeM(byte[] bArr, int i, int i2, Graphics_dVNAZ1rfE dvnaz1rfe) {
        ?? r10;
        SWEN7o1h sWEN7o1h;
        String str;
        ?? r7;
        String sb;
        int i3;
        v01 v01Var = this;
        xi0 xi0Var = (xi0) v01Var.AAWjF6fH;
        xi0Var.nccOKIk2y(i + i2, bArr);
        xi0Var.JDp16(i);
        ArrayList arrayList = new ArrayList();
        try {
            int i4 = xi0Var.whjgU;
            Charset charset = StandardCharsets.UTF_8;
            String LyrUgTu = xi0Var.LyrUgTu(charset);
            String str2 = null;
            if (LyrUgTu == null || !LyrUgTu.startsWith("WEBVTT")) {
                xi0Var.JDp16(i4);
                throw y.f6rOkeW(null, "Expected WEBVTT. Got ".concat(String.valueOf(xi0Var.LyrUgTu(charset))));
            }
            while (!TextUtils.isEmpty(xi0Var.LyrUgTu(StandardCharsets.UTF_8))) {
                v01Var = this;
            }
            ArrayList arrayList2 = new ArrayList();
            loop1: while (true) {
                int i5 = -1;
                boolean Ads_z = false;
                char c = 65535;
                int i6 = 0;
                while (true) {
                    r10 = 1;
                    if (c != 65535) {
                        break;
                    }
                    i6 = xi0Var.whjgU;
                    String LyrUgTu2 = xi0Var.LyrUgTu(StandardCharsets.UTF_8);
                    c = LyrUgTu2 == null ? (char) 0 : "STYLE".equals(LyrUgTu2) ? (char) 2 : LyrUgTu2.startsWith("NOTE") ? (char) 1 : (char) 3;
                }
                xi0Var.JDp16(i6);
                if (c == 0) {
                    EffectDef_naDfNLY.jFnKp(new Net_M1A8Hm7(arrayList2), dvnaz1rfe);
                    return;
                }
                if (c == 1) {
                    while (!TextUtils.isEmpty(xi0Var.LyrUgTu(StandardCharsets.UTF_8))) {
                    }
                } else {
                    if (c == 2) {
                        if (!arrayList2.isEmpty()) {
                            Analytics_hLre3N.wZgCypW("A style block was found after the first cue.");
                            return;
                        }
                        xi0Var.LyrUgTu(StandardCharsets.UTF_8);
                        Yk7ffMD yk7ffMD = (Yk7ffMD) v01Var.QVd7WzeM;
                        StringBuilder sb2 = yk7ffMD.whjgU;
                        sb2.setLength(0);
                        int i7 = xi0Var.whjgU;
                        while (!TextUtils.isEmpty(xi0Var.LyrUgTu(StandardCharsets.UTF_8))) {
                        }
                        xi0 xi0Var2 = yk7ffMD.f6rOkeW;
                        xi0Var2.nccOKIk2y(xi0Var.whjgU, xi0Var.f6rOkeW);
                        xi0Var2.JDp16(i7);
                        ArrayList arrayList3 = new ArrayList();
                        while (true) {
                            Yk7ffMD.f6rOkeW(xi0Var2);
                            if (xi0Var2.wG8XtF() >= 5 && "::cue".equals(xi0Var2.QVd7WzeM(5, StandardCharsets.UTF_8))) {
                                int Ads_i8 = xi0Var2.whjgU;
                                String whjgU = Yk7ffMD.whjgU(xi0Var2, sb2);
                                if (whjgU != null) {
                                    if ("{".equals(whjgU)) {
                                        xi0Var2.JDp16(Ads_i8);
                                        str = "";
                                    } else if ("(".equals(whjgU)) {
                                        int UI_i9 = xi0Var2.whjgU;
                                        int i10 = xi0Var2.ezDzCv6;
                                        boolean z2 = Ads_z ? 1 : 0;
                                        while (UI_i9 < i10 && z2 == 0) {
                                            int i11 = UI_i9 + 1;
                                            z2 = ((char) xi0Var2.f6rOkeW[UI_i9]) == ')' ? r10 : Ads_z ? 1 : 0;
                                            UI_i9 = i11;
                                        }
                                        str = xi0Var2.QVd7WzeM((UI_i9 - 1) - xi0Var2.whjgU, StandardCharsets.UTF_8).trim();
                                    } else {
                                        str = str2;
                                    }
                                    if (str == null || !"{".equals(Yk7ffMD.whjgU(xi0Var2, sb2))) {
                                        break;
                                    }
                                    BnDZP1 bnDZP1 = new BnDZP1();
                                    bnDZP1.f6rOkeW = "";
                                    bnDZP1.whjgU = "";
                                    bnDZP1.ezDzCv6 = Collections.EMPTY_SET;
                                    bnDZP1.ul9uLJUM = "";
                                    bnDZP1.l844Z = str2;
                                    bnDZP1.HFMOOd6dn = Ads_z;
                                    bnDZP1.ADIKda = Ads_z;
                                    bnDZP1.AAWjF6fH = i5;
                                    bnDZP1.QVd7WzeM = i5;
                                    bnDZP1.ETXmI = i5;
                                    bnDZP1.yzolvGg = i5;
                                    bnDZP1.wZgCypW = i5;
                                    bnDZP1.K9OlLG = Ads_z;
                                    if (!str.isEmpty()) {
                                        int indexOf = str.indexOf(91);
                                        if (indexOf != i5) {
                                            ?? matcher = Yk7ffMD.ezDzCv6.matcher(str.substring(indexOf));
                                            if (matcher.matches()) {
                                                String group = matcher.group(r10);
                                                group.getClass();
                                                bnDZP1.ul9uLJUM = group;
                                            }
                                            str = str.substring(Ads_z ? 1 : 0, indexOf);
                                        }
                                        String str3 = to0.f6rOkeW;
                                        String[] split = str.split("\\.", i5);
                                        String str4 = split[Ads_z ? 1 : 0];
                                        int indexOf2 = str4.indexOf(35);
                                        if (indexOf2 != i5) {
                                            bnDZP1.whjgU = str4.substring(Ads_z ? 1 : 0, indexOf2);
                                            bnDZP1.f6rOkeW = str4.substring(indexOf2 + 1);
                                        } else {
                                            bnDZP1.whjgU = str4;
                                        }
                                        int length = split.length;
                                        if (length > r10) {
                                            bnDZP1.ezDzCv6 = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r10, length)));
                                        }
                                    }
                                    boolean z3 = Ads_z ? 1 : 0;
                                    String str5 = str2;
                                    boolean Ads_z4 = r10;
                                    while (z3 == 0) {
                                        int i12 = xi0Var2.whjgU;
                                        str5 = Yk7ffMD.whjgU(xi0Var2, sb2);
                                        boolean z5 = (str5 == null || "}".equals(str5)) ? Ads_z4 : Ads_z;
                                        if (z5 == 0) {
                                            xi0Var2.JDp16(i12);
                                            Yk7ffMD.f6rOkeW(xi0Var2);
                                            String ezDzCv6 = Yk7ffMD.ezDzCv6(xi0Var2, sb2);
                                            if (!ezDzCv6.isEmpty() && ":".equals(Yk7ffMD.whjgU(xi0Var2, sb2))) {
                                                Yk7ffMD.f6rOkeW(xi0Var2);
                                                StringBuilder sb3 = new StringBuilder();
                                                boolean z6 = false;
                                                while (true) {
                                                    if (z6) {
                                                        sb = sb3.toString();
                                                        break;
                                                    }
                                                    int i13 = xi0Var2.whjgU;
                                                    String whjgU2 = Yk7ffMD.whjgU(xi0Var2, sb2);
                                                    if (whjgU2 == null) {
                                                        sb = null;
                                                        break;
                                                    } else if ("}".equals(whjgU2) || ";".equals(whjgU2)) {
                                                        xi0Var2.JDp16(i13);
                                                        z6 = true;
                                                    } else {
                                                        sb3.append(whjgU2);
                                                    }
                                                }
                                                if (sb != null && !sb.isEmpty()) {
                                                    int i14 = xi0Var2.whjgU;
                                                    String whjgU3 = Yk7ffMD.whjgU(xi0Var2, sb2);
                                                    if (!";".equals(whjgU3)) {
                                                        if ("}".equals(whjgU3)) {
                                                            xi0Var2.JDp16(i14);
                                                        }
                                                    }
                                                    if ("color".equals(ezDzCv6)) {
                                                        i3 = 1;
                                                        bnDZP1.UgSSdblux = c60.f6rOkeW(sb, true);
                                                        bnDZP1.HFMOOd6dn = true;
                                                    } else {
                                                        i3 = 1;
                                                        if ("background-color".equals(ezDzCv6)) {
                                                            bnDZP1.pCMOplmOO = c60.f6rOkeW(sb, true);
                                                            bnDZP1.ADIKda = true;
                                                        } else {
                                                            if ("ruby-position".equals(ezDzCv6)) {
                                                                if ("over".equals(sb)) {
                                                                    bnDZP1.wZgCypW = 1;
                                                                } else if ("under".equals(sb)) {
                                                                    bnDZP1.wZgCypW = 2;
                                                                    r7 = 1;
                                                                }
                                                            } else if ("text-combine-upright".equals(ezDzCv6)) {
                                                                bnDZP1.K9OlLG = "all".equals(sb) || sb.startsWith("digits");
                                                            } else if ("text-decoration".equals(ezDzCv6)) {
                                                                if ("underline".equals(sb)) {
                                                                    i3 = 1;
                                                                    bnDZP1.AAWjF6fH = 1;
                                                                }
                                                            } else if ("font-family".equals(ezDzCv6)) {
                                                                bnDZP1.l844Z = EffectDef_p54LN8d.tGbU5au(sb);
                                                            } else if (!"font-weight".equals(ezDzCv6)) {
                                                                i3 = 1;
                                                                if ("font-style".equals(ezDzCv6)) {
                                                                    if ("italic".equals(sb)) {
                                                                        bnDZP1.ETXmI = 1;
                                                                    }
                                                                } else if ("font-size".equals(ezDzCv6)) {
                                                                    ?? matcher2 = Yk7ffMD.ul9uLJUM.matcher(EffectDef_p54LN8d.tGbU5au(sb));
                                                                    if (matcher2.matches()) {
                                                                        String group2 = matcher2.group(2);
                                                                        group2.getClass();
                                                                        int hashCode = group2.hashCode();
                                                                        if (hashCode == 37) {
                                                                            if (!group2.equals("%")) {
                                                                                break loop1;
                                                                            }
                                                                            bnDZP1.yzolvGg = 3;
                                                                            r7 = 1;
                                                                        } else if (hashCode == 3240) {
                                                                            if (!group2.equals("em")) {
                                                                                break loop1;
                                                                            }
                                                                            bnDZP1.yzolvGg = 2;
                                                                            r7 = 1;
                                                                        } else {
                                                                            if (hashCode != 3592 || !group2.equals("px")) {
                                                                                break loop1;
                                                                            }
                                                                            bnDZP1.yzolvGg = 1;
                                                                            r7 = 1;
                                                                        }
                                                                        String group3 = matcher2.group(r7);
                                                                        group3.getClass();
                                                                        bnDZP1.LyrUgTu = Float.parseFloat(group3);
                                                                    } else {
                                                                        StringBuilder sb4 = new StringBuilder(sb.length() + 22);
                                                                        sb4.append("Invalid font-size: '");
                                                                        sb4.append(sb);
                                                                        sb4.append("'.");
                                                                        EffectDef_ZbzY8.EdgpIq(sb4.toString());
                                                                    }
                                                                }
                                                            } else if ("bold".equals(sb)) {
                                                                i3 = 1;
                                                                bnDZP1.QVd7WzeM = 1;
                                                            }
                                                            Ads_z4 = r7;
                                                            z3 = z5;
                                                            Ads_z = false;
                                                        }
                                                    }
                                                    r7 = i3;
                                                    Ads_z4 = r7;
                                                    z3 = z5;
                                                    Ads_z = false;
                                                }
                                                r7 = 1;
                                                Ads_z4 = r7;
                                                z3 = z5;
                                                Ads_z = false;
                                            }
                                        }
                                        r7 = Ads_z4;
                                        Ads_z4 = r7;
                                        z3 = z5;
                                        Ads_z = false;
                                    }
                                    boolean z7 = Ads_z4;
                                    if ("}".equals(str5)) {
                                        arrayList3.add(bnDZP1);
                                    }
                                    r10 = z7;
                                    i5 = -1;
                                    Ads_z = false;
                                    str2 = null;
                                }
                            }
                            str = str2;
                            if (str == null) {
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                    Pattern pattern = EO2tkl3KA.f6rOkeW;
                    Charset charset2 = StandardCharsets.UTF_8;
                    String LyrUgTu3 = xi0Var.LyrUgTu(charset2);
                    if (LyrUgTu3 != null) {
                        Pattern pattern2 = EO2tkl3KA.f6rOkeW;
                        Matcher matcher3 = pattern2.matcher(LyrUgTu3);
                        if (matcher3.matches()) {
                            sWEN7o1h = EO2tkl3KA.whjgU(null, matcher3, xi0Var, arrayList);
                        } else {
                            String LyrUgTu4 = xi0Var.LyrUgTu(charset2);
                            if (LyrUgTu4 != null) {
                                Matcher matcher4 = pattern2.matcher(LyrUgTu4);
                                if (matcher4.matches()) {
                                    sWEN7o1h = EO2tkl3KA.whjgU(LyrUgTu3.trim(), matcher4, xi0Var, arrayList);
                                }
                            }
                        }
                        if (sWEN7o1h != null) {
                            arrayList2.add(sWEN7o1h);
                        }
                    }
                    sWEN7o1h = null;
                    if (sWEN7o1h != null) {
                    }
                    v01Var = this;
                    str2 = null;
                }
            }
            Analytics_xd5R7wH.ADIKda();
        } catch (y e) {
            throw new IllegalArgumentException(e);
        }
    }

    public void UgSSdblux(Bundle bundle) {
        UI_FuAjQFs3g fuAjQFs3g = (UI_FuAjQFs3g) this.AAWjF6fH;
        bjqj4mf bjqj4mfVar = (bjqj4mf) fuAjQFs3g.ul9uLJUM;
        if (!fuAjQFs3g.f6rOkeW) {
            fuAjQFs3g.ezDzCv6();
        }
        if (bjqj4mfVar.HFMOOd6dn().ul9uLJUM.compareTo(mKzeS6D9.ETXmI) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner Net_is " + bjqj4mfVar.HFMOOd6dn().ul9uLJUM).toString());
        }
        if (fuAjQFs3g.whjgU) {
            Analytics_xd5R7wH.UgSSdblux("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundle2 = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundle2 = EffectDef_L2rF0s4.JDp16("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
        }
        fuAjQFs3g.pCMOplmOO = bundle2;
        fuAjQFs3g.whjgU = true;
    }

    public void VqSO4Lt(ArrayList arrayList) {
        f51 f51Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((f41) arrayList.get(i)).f6rOkeW == 1) {
                try {
                    f51Var = new f51((f41) arrayList.get(i));
                } catch (q31 unused) {
                    f51Var = null;
                }
                this.QVd7WzeM = f51Var;
            }
        }
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        switch (this.ADIKda) {
            case 23:
                nn nnVar = (nn) this.QVd7WzeM;
                if (nnVar != null) {
                    try {
                        Ads_q90 wDcZsq = PoseTrack_qaKvrPKX.wDcZsq(th);
                        b5 b5Var = new b5(PoseTrack_m6rBuRHqC.Nz1TwXGk(th.getMessage()) ? wDcZsq.AAWjF6fH : th.getMessage(), wDcZsq.ADIKda);
                        Parcel ZcicS = nnVar.ZcicS();
                        o8.ezDzCv6(ZcicS, b5Var);
                        nnVar.WAs82OgJ(ZcicS, 2);
                        return;
                    } catch (RemoteException unused) {
                        s90.whjgU();
                        return;
                    }
                }
                return;
            case 24:
                PoseTrack_d2cKHXQx d2ckhxqx = (PoseTrack_d2cKHXQx) this.QVd7WzeM;
                synchronized (d2ckhxqx) {
                    try {
                        tf0 tf0Var = (tf0) d2ckhxqx.QVd7WzeM;
                        zm0 zm0Var = (zm0) this.AAWjF6fH;
                        tf0Var.ezDzCv6(zm0Var);
                        zm0 f6rOkeW = ((tf0) d2ckhxqx.QVd7WzeM).f6rOkeW();
                        if (zm0Var.Jtx7w0m) {
                            while (f6rOkeW != null) {
                                d2ckhxqx.QVd7WzeM(f6rOkeW);
                                f6rOkeW = ((tf0) d2ckhxqx.QVd7WzeM).f6rOkeW();
                            }
                        } else if (f6rOkeW != null) {
                            d2ckhxqx.QVd7WzeM(f6rOkeW);
                        }
                    } finally {
                    }
                }
                return;
            default:
                Graphics_o35Jb o35jb = (Graphics_o35Jb) this.QVd7WzeM;
                synchronized (o35jb) {
                    o35jb.LyrUgTu = null;
                }
                return;
        }
    }

    public Object f6rOkeW(zf7veNueC zf7venuec) {
        String str;
        String str2;
        Context context = (Context) this.AAWjF6fH;
        zv0 zv0Var = (zv0) this.QVd7WzeM;
        if (Build.VERSION.SDK_INT < 31) {
            zf7venuec.f6rOkeW("");
            return "";
        }
        try {
            String packageName = context.getPackageName();
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            int i = 2;
            int i2 = 0;
            String[] strArr = {zv0Var.oi1me3gJ(), "308204433082032ba003020102020900c2e08746644a308d300d06092a864886f70d01010405003074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964301e170d3038303832313233313333345a170d3336303130373233313333345a3074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f696430820120300d06092a864886f70d01010105000382010d00308201080282010100ab562e00d83ba208ae0a966f124e29da11f2ab56d08f58e2cca91303e9b754d372f640a71b1dcb130967624e4656a7776a92193db2e5bfb724a91e77188b0e6a47a43b33d9609b77183145ccdf7b2e586674c9e1565b1f4c6a5955bff251a63dabf9c55c27222252e875e4f8154a645f897168c0b1bfc612eabf785769bb34aa7984dc7e2ea2764cae8307d8c17154d7ee5f64a51a44a602c249054157dc02cd5f5c0e55fbef8519fbe327f0b1511692c5a06f19d18385f5c4dbc2d6b93f68cc2979c70e18ab93866b3bd5db8999552a0e3b4c99df58fb918bedc182ba35e003c1b4b10dd244a8ee24fffd333872ab5221985edab0fc0d0b145b6aa192858e79020103a381d93081d6301d0603551d0e04160414c77d8cc2211756259a7fd382df6be398e4d786a53081a60603551d2304819e30819b8014c77d8cc2211756259a7fd382df6be398e4d786a5a178a4763074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964820900c2e08746644a308d300c0603551d13040530030101ff300d06092a864886f70d010104050003820101006dd252ceef85302c360aaace939bcff2cca904bb5d7a1661f8ae46b2994204d0ff4a68c7ed1a531ec4595a623ce60763b167297a7ae35712c407f208f0cb109429124d7b106219c084ca3eb3f9ad5fb871ef92269a8be28bf16d44c8d9a08e6cb2f005bb3fe2cb96447e868e731076ad45b33f6009ea19c161e62641aa99271dfd5228c5c587875ddb7f452758d661f6cc0cccb7352e424cc4365c523532f7325137593c4ae341f4db41edda0d0b1071a7c440f0fe9ea01cb627ca674369d084bd2fd911ff06cdbf2cfa10dc0f893ae35762919048c7efc64c7144178342f70581c9de573af55b390dd7fdb9418631895d5f759f30112687ff621410c069308a"};
            int i3 = 0;
            while (true) {
                if (i3 >= 2) {
                    str = "";
                    break;
                }
                str = strArr[i3];
                if (!TextUtils.isEmpty(str)) {
                    break;
                }
                i3++;
            }
            a61 a61Var = d61.UgSSdblux;
            byte[] pCMOplmOO = a61Var.UgSSdblux().pCMOplmOO(str);
            ArrayList arrayList = new ArrayList();
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(pCMOplmOO)));
            if (!Build.TYPE.equals("user")) {
                String[] strArr2 = {zv0Var.tGbU5au(), "308204a830820390a003020102020900d585b86c7dd34ef5300d06092a864886f70d0101040500308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d301e170d3038303431353233333635365a170d3335303930313233333635365a308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d30820120300d06092a864886f70d01010105000382010d00308201080282010100d6ce2e080abfe2314dd18db3cfd3185cb43d33fa0c74e1bdb6d1db8913f62c5c39df56f846813d65bec0f3ca426b07c5a8ed5a3990c167e76bc999b927894b8f0b22001994a92915e572c56d2a301ba36fc5fc113ad6cb9e7435a16d23ab7dfaeee165e4df1f0a8dbda70a869d516c4e9d051196ca7c0c557f175bc375f948c56aae86089ba44f8aa6a4dd9a7dbf2c0a352282ad06b8cc185eb15579eef86d080b1d6189c0f9af98b1c2ebd107ea45abdb68a3c7838a5e5488c76c53d40b121de7bbd30e620c188ae1aa61dbbc87dd3c645f2f55f3d4c375ec4070a93f7151d83670c16a971abe5ef2d11890e1b8aef3298cf066bf9e6ce144ac9ae86d1c1b0f020103a381fc3081f9301d0603551d0e041604148d1cc5be954c433c61863a15b04cbc03f24fe0b23081c90603551d230481c13081be80148d1cc5be954c433c61863a15b04cbc03f24fe0b2a1819aa48197308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d820900d585b86c7dd34ef5300c0603551d13040530030101ff300d06092a864886f70d0101040500038201010019d30cf105fb78923f4c0d7dd223233d40967acfce00081d5bd7c6e9d6ed206b0e11209506416ca244939913d26b4aa0e0f524cad2bb5c6e4ca1016a15916ea1ec5dc95a5e3a010036f49248d5109bbf2e1e618186673a3be56daf0b77b1c229e3c255e3e84c905d2387efba09cbf13b202b4e5a22c93263484a23d2fc29fa9f1939759733afd8aa160f4296c2d0163e8182859c6643e9c1962fa0c18333335bc090ff9a6b22ded1ad444229a539a94eefadabd065ced24b3e51e5dd7b66787bef12fe97fba484c423fb4ff8cc494c02f0f5051612ff6529393e8e46eac5bb21f277c151aa5f2aa627d1e89da70ab6033569de3b9897bfff7ca9da3e1243f60b"};
                while (true) {
                    if (i2 >= 2) {
                        str2 = "";
                        break;
                    }
                    str2 = strArr2[i2];
                    if (!TextUtils.isEmpty(str2)) {
                        break;
                    }
                    i2++;
                }
                arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(a61Var.UgSSdblux().pCMOplmOO(str2))));
            }
            context.getPackageManager().requestChecksums(packageName, false, 8, arrayList, new m5(i, zf7venuec));
            return "";
        } catch (PackageManager.NameNotFoundException | NoClassDefFoundError | CertificateException unused) {
            zf7venuec.f6rOkeW("");
            return "";
        }
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        return new ryEePtx((Context) ((WorkMgr_ODfsaj) this.AAWjF6fH).AAWjF6fH, (GLRender_lv1) ((UI_uv0) this.QVd7WzeM).get());
    }

    @Override // defpackage.ioOCTPw
    public void l844Z(to toVar) {
        ((DataModel_TXEfk3) this.AAWjF6fH).ADIKda = true;
        n5w0Vs4q n5w0vs4q = n5w0Vs4q.f6rOkeW;
        Context applicationContext = ((Activity) this.QVd7WzeM).getApplicationContext();
        applicationContext.getClass();
        n5w0vs4q.whjgU(applicationContext);
    }

    @Override // defpackage.zt
    public /* synthetic */ void pCMOplmOO(int i, String str, String str2, boolean Ads_z) {
        UI_k60 k60Var = (UI_k60) this.AAWjF6fH;
        Map map = (Map) this.QVd7WzeM;
        HashMap hashMap = new HashMap();
        hashMap.put("messageType", "htmlLoaded");
        hashMap.put("id", (String) map.get("id"));
        k60Var.whjgU.ul9uLJUM(hashMap);
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public void mo311rGxYDgGQl(Object obj) {
        switch (this.ADIKda) {
            case 23:
                nn nnVar = (nn) this.QVd7WzeM;
                String str = (String) obj;
                if (nnVar != null) {
                    try {
                        hn hnVar = (hn) this.AAWjF6fH;
                        Parcel ZcicS = nnVar.ZcicS();
                        ZcicS.writeString(str);
                        o8.ezDzCv6(ZcicS, hnVar);
                        nnVar.WAs82OgJ(ZcicS, 1);
                        return;
                    } catch (RemoteException unused) {
                        s90.whjgU();
                        return;
                    }
                }
                return;
            case 24:
                PoseTrack_d2cKHXQx d2ckhxqx = (PoseTrack_d2cKHXQx) this.QVd7WzeM;
                bg0 bg0Var = (bg0) obj;
                synchronized (d2ckhxqx) {
                    try {
                        ((tf0) d2ckhxqx.QVd7WzeM).whjgU(bg0Var, (zm0) this.AAWjF6fH);
                        zm0 f6rOkeW = ((tf0) d2ckhxqx.QVd7WzeM).f6rOkeW();
                        if (f6rOkeW != null) {
                            d2ckhxqx.QVd7WzeM(f6rOkeW);
                        }
                    } finally {
                    }
                }
                return;
            default:
                Graphics_o35Jb o35jb = (Graphics_o35Jb) this.QVd7WzeM;
                synchronized (o35jb) {
                    try {
                        o35jb.LyrUgTu = null;
                        ((ArrayDeque) o35jb.yzolvGg).addFirst((wl0) this.AAWjF6fH);
                        if (o35jb.AAWjF6fH == 1) {
                            o35jb.jFnKp();
                        }
                    } finally {
                    }
                }
                return;
        }
    }

    @Override // defpackage.t90
    public /* synthetic */ d32 rj2oTU(String str) {
        new em((pj0) this.QVd7WzeM, (Context) this.AAWjF6fH, str).start();
        return d32.ADIKda;
    }

    public String toString() {
        switch (this.ADIKda) {
            case 4:
                StringBuilder sb = new StringBuilder(Token.CATCH);
                sb.append("FragmentManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.o32
    public Object ul9uLJUM() {
        gl glVar = (gl) ((l32) this.AAWjF6fH).ul9uLJUM();
        Handler handler = yy.f6rOkeW;
        PoseTrack_WFQv2VwP.wG8XtF(handler);
        return new ck(glVar, handler, ((t1) this.QVd7WzeM).ul9uLJUM());
    }

    @Override // defpackage.ZqhwpIqb
    public void vnhhF08tq(NmSZyOoG nmSZyOoG) {
        synchronized (((JFQRMx) this.QVd7WzeM).ETXmI) {
            ((fa) this.AAWjF6fH).whjgU(new RuntimeException("Connection failed."));
        }
    }

    @Override // defpackage.dPByL
    public void wDcZsq(kYvkGUN kyvkgun) {
        try {
            String canonicalName = ((Ads_Aku6H) this.QVd7WzeM).getClass().getCanonicalName();
            int i = kyvkgun.AAWjF6fH;
            String str = (String) kyvkgun.QVd7WzeM;
            String str2 = (String) kyvkgun.ETXmI;
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 41 + String.valueOf(i).length() + 17 + String.valueOf(str).length() + 16 + String.valueOf(str2).length());
            sb.append(canonicalName);
            sb.append("failed to load mediation ad: ErrorCode = ");
            sb.append(i);
            sb.append(". ErrorMessage = ");
            sb.append(str);
            sb.append(". ErrorDomain = ");
            sb.append(str2);
            s90.ezDzCv6(sb.toString());
            uj ujVar = (uj) this.AAWjF6fH;
            ujVar.aAVitH(kyvkgun.UgSSdblux());
            ujVar.LhNpRwR(i, str);
            ujVar.JYycKj(i);
        } catch (RemoteException unused) {
            s90.l844Z();
        }
    }

    public void whjgU() {
        throw new IllegalStateException("FragmentManager has not been attached to a host.");
    }

    public void yzolvGg() {
        ns0 ns0Var = (ns0) this.QVd7WzeM;
        try {
            if (!PoseTrack_m6rBuRHqC.rj2oTU("WEB_MESSAGE_LISTENER")) {
                ns0Var.whjgU();
                return;
            }
            try {
                K9OlLG();
                z30 z30Var = new z30(7, this);
                WebView webView = (WebView) this.AAWjF6fH;
                String l844Z = ns0Var.l844Z();
                HashSet hashSet = new HashSet(Arrays.asList("*"));
                if (!so0X0XY.ezDzCv6.whjgU()) {
                    throw so0X0XY.f6rOkeW();
                }
                g6 f6rOkeW = cC10bBuk2.f6rOkeW(webView);
                ((WebViewProviderBoundaryInterface) f6rOkeW.AAWjF6fH).addWebMessageListener(l844Z, (String[]) hashSet.toArray(new String[0]), new GyPw0(new gUgBW1mY(0, z30Var)));
            } catch (Exception unused) {
                ns0Var.whjgU();
            }
        } catch (NoClassDefFoundError unused2) {
            ns0Var.whjgU();
        }
    }

    public /* synthetic */ v01(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    public /* synthetic */ v01(Object obj, Object obj2, boolean Ads_z, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = obj2;
    }

    public /* synthetic */ v01(int i, boolean Ads_z) {
        this.ADIKda = i;
    }

    public v01(WebView webView, ns0 ns0Var) {
        this.ADIKda = 26;
        if (webView == null) {
            Analytics_hLre3N.wZgCypW("WebView Net_is null");
            throw null;
        }
        this.AAWjF6fH = webView;
        this.QVd7WzeM = ns0Var;
    }

    public v01(Ads_ek ekVar, uj ujVar, Ads_Aku6H aku6H) {
        this.ADIKda = 18;
        this.AAWjF6fH = ujVar;
        this.QVd7WzeM = aku6H;
    }

    public v01(Ads_ld0 ld0Var, nn nnVar, hn hnVar) {
        this.ADIKda = 23;
        this.QVd7WzeM = nnVar;
        this.AAWjF6fH = hnVar;
    }

    public /* synthetic */ v01(MLInfer_gw1 gw1Var) {
        this.ADIKda = 29;
        this.AAWjF6fH = new HashMap();
        this.QVd7WzeM = at1.whjgU;
    }

    public v01(UI_FuAjQFs3g fuAjQFs3g) {
        this.ADIKda = 10;
        this.AAWjF6fH = fuAjQFs3g;
        this.QVd7WzeM = new MediaCodec_y40(fuAjQFs3g);
    }

    public v01(int i) {
        this.ADIKda = i;
        switch (i) {
            case 5:
                this.AAWjF6fH = new gUgBW1mY(7);
                break;
            case 7:
                this.AAWjF6fH = new AtomicInteger();
                this.QVd7WzeM = new AtomicInteger();
                break;
            case 15:
                this.AAWjF6fH = ByteBuffer.allocateDirect(500);
                break;
            case 16:
                this.AAWjF6fH = new xi0();
                this.QVd7WzeM = new Yk7ffMD();
                break;
            default:
                this.AAWjF6fH = new ArrayList();
                new ss1();
                new kYrCyc(this);
                this.QVd7WzeM = new AtomicInteger();
                Collections.synchronizedMap(new HashMap());
                Collections.synchronizedMap(new HashMap());
                Collections.synchronizedMap(new HashMap());
                new as1(this);
                new CopyOnWriteArrayList();
                new ArrayDeque();
                new UI_Q0IZm(5, this);
                break;
        }
    }
}
