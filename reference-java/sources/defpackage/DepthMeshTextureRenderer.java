package defpackage;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.provider.MediaStore;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.draw.MediaCodec_X5PRUel;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.content.FileProvider;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.Ads_io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class DepthMeshTextureRenderer implements uv2HvE, l3RCqHWn, MQJI7Wx, djjszFd, aPoUV194k {
    public static DepthMeshTextureRenderer AAWjF6fH;
    public static File ABtCvv;
    public static volatile int DeqBrqJkz;
    public static boolean EdgpIq;
    public static volatile boolean HyZdy;
    public static volatile long nxY6Wnl;
    public static volatile DepthMeshTextureRenderer rDKpR1;
    public final /* synthetic */ int ADIKda;
    public static final dJrprtRJ QVd7WzeM = new dJrprtRJ(-1.0f, -1.0f);
    public static final dJrprtRJ ETXmI = new dJrprtRJ(TimelineKeyframeEngine.ezDzCv6, -1.0f);
    public static final dJrprtRJ yzolvGg = new dJrprtRJ(1.0f, -1.0f);
    public static final dJrprtRJ LyrUgTu = new dJrprtRJ(-1.0f, TimelineKeyframeEngine.ezDzCv6);
    public static final dJrprtRJ wZgCypW = new dJrprtRJ(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
    public static final dJrprtRJ K9OlLG = new dJrprtRJ(1.0f, TimelineKeyframeEngine.ezDzCv6);
    public static final dJrprtRJ VqSO4Lt = new dJrprtRJ(-1.0f, 1.0f);
    public static final dJrprtRJ qLct9R1Ik = new dJrprtRJ(TimelineKeyframeEngine.ezDzCv6, 1.0f);
    public static final dJrprtRJ rj2oTU = new dJrprtRJ(1.0f, 1.0f);
    public static final Rn7KVJ rGxYDgGQl = new Rn7KVJ(-1.0f);
    public static final Rn7KVJ O6GpiiET = new Rn7KVJ(TimelineKeyframeEngine.ezDzCv6);
    public static final Rn7KVJ v1apS = new Rn7KVJ(1.0f);
    public static final NcUaWNd LjzdkTaiR = new NcUaWNd(-1.0f);
    public static final NcUaWNd kYyJL6z = new NcUaWNd(TimelineKeyframeEngine.ezDzCv6);
    public static final NcUaWNd u7AVZt5 = new NcUaWNd(1.0f);
    public static final /* synthetic */ DepthMeshTextureRenderer nccOKIk2y = new DepthMeshTextureRenderer(2);
    public static final DepthMeshTextureRenderer efpUr = new DepthMeshTextureRenderer(3);
    public static final DepthMeshTextureRenderer wG8XtF = new DepthMeshTextureRenderer(4);
    public static final DepthMeshTextureRenderer YjE2wtb2 = new DepthMeshTextureRenderer(5);
    public static final /* synthetic */ DepthMeshTextureRenderer wDcZsq = new DepthMeshTextureRenderer(7);
    public static final Object JDp16 = new Object();
    public static final DepthMeshTextureRenderer lfEweIeJ = new DepthMeshTextureRenderer(14);
    public static final DepthMeshTextureRenderer j8bBm6Bc = new DepthMeshTextureRenderer(15);
    public static final /* synthetic */ DepthMeshTextureRenderer Nz1TwXGk = new DepthMeshTextureRenderer(16);
    public static final DepthMeshTextureRenderer IexGxNR = new DepthMeshTextureRenderer(19);
    public static final long[] BeCsUfuE = {30000, 60000, 120000, 300000};
    public static volatile boolean jFnKp = true;
    public static final DepthMeshTextureRenderer vnhhF08tq = new DepthMeshTextureRenderer(20);
    public static final DepthMeshTextureRenderer udFZ2CUi = new DepthMeshTextureRenderer(21);
    public static final vIVJbt2 NypfFTf = new vIVJbt2(null, null, null, null, null);
    public static final DepthMeshTextureRenderer w1oFEcp8 = new DepthMeshTextureRenderer(22);
    public static final DepthMeshTextureRenderer UhKhm3qDn = new DepthMeshTextureRenderer(23);
    public static final DepthMeshTextureRenderer A05T2PMh = new DepthMeshTextureRenderer(24);
    public static final DepthMeshTextureRenderer VIhQS3 = new DepthMeshTextureRenderer(25);
    public static final DepthMeshTextureRenderer Je7HgT = new DepthMeshTextureRenderer(26);
    public static final DepthMeshTextureRenderer nRQYckxJL = new DepthMeshTextureRenderer(27);
    public static final DepthMeshTextureRenderer vm8bbaTX = new DepthMeshTextureRenderer(28);

    public /* synthetic */ DepthMeshTextureRenderer(int i) {
        this.ADIKda = i;
    }

    public static String A05T2PMh(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public static final List AAWjF6fH(ArrayList arrayList, float[] fArr) {
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            float[] fArr2 = (float[]) obj;
            float f = fArr2[0];
            float f2 = fArr2[1];
            float f3 = fArr2[2];
            if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE || Math.abs(f3) > Float.MAX_VALUE) {
                Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                return null;
            }
            float[] fArr3 = new float[4];
            for (int i2 = 0; i2 < 4; i2++) {
                fArr3[i2] = (fArr[i2 + 8] * f3) + (fArr[i2 + 4] * f2) + (fArr[i2] * f) + fArr[i2 + 12];
            }
            arrayList2.add(fArr3);
        }
        if (!arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                float[] fArr4 = (float[]) obj2;
                float f4 = fArr4[3];
                if (f4 <= TimelineKeyframeEngine.ezDzCv6 || fArr4[2] < (-f4)) {
                    return iSrlW8ZYG.ADIKda;
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            float[] fArr5 = (float[]) obj3;
            float f5 = fArr5[0];
            float f6 = fArr5[3];
            arrayList3.add(new float[]{f5 / f6, fArr5[1] / f6});
        }
        return arrayList3;
    }

    public static boolean ABtCvv(ArrayList arrayList, mrI7fr mri7fr) {
        int size = arrayList.size();
        boolean Ads_z = false;
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            float[] fArr = (float[]) obj;
            if (fArr.length == 0) {
                Analytics_hLre3N.yzolvGg();
                return false;
            }
            float abs = Math.abs(fArr[0]);
            int length = fArr.length - 1;
            if (1 <= length) {
                int i2 = 1;
                while (true) {
                    abs = Math.max(abs, Math.abs(fArr[i2]));
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            float max = Math.max(0.05f, 1.0E-5f * abs);
            float f6rOkeW = mri7fr.f6rOkeW(fArr);
            if (f6rOkeW > max) {
                Ads_z = true;
            }
            if (f6rOkeW < (-max)) {
                z2 = true;
            }
        }
        return Ads_z && z2;
    }

    public static float[] BeCsUfuE(float[] fArr, float[] fArr2) {
        fArr.getClass();
        fArr2.getClass();
        if (fArr.length != 16 || fArr2.length != 16) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        float[] fArr3 = new float[16];
        for (int i = 0; i < 16; i++) {
            Iterator it = new yLL1s(0, 3, 1).iterator();
            double d = 0.0d;
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (vga4y9fVar.QVd7WzeM) {
                    int nextInt = vga4y9fVar.nextInt();
                    d += fArr[(i % 4) + (nextInt * 4)] * fArr2[((i / 4) * 4) + nextInt];
                }
            }
            fArr3[i] = (float) d;
        }
        return fArr3;
    }

    public static DataModel_yluye DeqBrqJkz(String str) {
        Object obj;
        str.getClass();
        int rinpGNjq6 = FrFCZD.rinpGNjq6(str, '@', 0, false, 6);
        if (rinpGNjq6 >= 0) {
            String substring = str.substring(rinpGNjq6 + 1);
            if (substring.length() != 0) {
                String substring2 = str.substring(0, rinpGNjq6);
                Iterator<E> it = ixQaRVkBD.f6rOkeW().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (EffectDef_kpF3wsvz.efpUr(((ixQaRVkBD) obj).ul9uLJUM(), substring2)) {
                        break;
                    }
                }
                ixQaRVkBD ixqarvkbd = (ixQaRVkBD) obj;
                if (ixqarvkbd != null) {
                    return new DataModel_yluye(ixqarvkbd, substring);
                }
            }
        }
        return null;
    }

    public static List ETXmI(List list, int i, jpJVk jpjvk) {
        list.getClass();
        jpjvk.getClass();
        List pKfbhz1 = BVWVeKmIb.pKfbhz1(list, new hmdnWs(18));
        if (i < 0 || i > pKfbhz1.size() - 2) {
            return list;
        }
        int i2 = 0;
        if (jpjvk instanceof oXd3UsLWG) {
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(pKfbhz1, 10));
            for (Object obj : pKfbhz1) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                AXn6vn2N aXn6vn2N = (AXn6vn2N) obj;
                if (i2 == i) {
                    oXd3UsLWG oxd3uslwg = (oXd3UsLWG) jpjvk;
                    aXn6vn2N = AXn6vn2N.f6rOkeW(aXn6vn2N, null, 0L, TimelineKeyframeEngine.ezDzCv6, d24Zke.BEZIER, null, oxd3uslwg.whjgU, EffectDef_p54LN8d.Nz1TwXGk(oxd3uslwg.ul9uLJUM, 1, 3), null, null, null, null, 1943);
                } else if (i2 == i + 1) {
                    aXn6vn2N = AXn6vn2N.f6rOkeW(aXn6vn2N, null, 0L, TimelineKeyframeEngine.ezDzCv6, null, ((oXd3UsLWG) jpjvk).ezDzCv6, null, 0, null, null, null, null, 2031);
                }
                arrayList.add(aXn6vn2N);
                i2 = i3;
            }
            return arrayList;
        }
        if (!(jpjvk instanceof IUa3s0Q0v)) {
            Analytics_hLre3N.ADIKda();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(pKfbhz1, 10));
        for (Object obj2 : pKfbhz1) {
            int i4 = i2 + 1;
            if (i2 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            AXn6vn2N aXn6vn2N2 = (AXn6vn2N) obj2;
            if (i2 == i) {
                IUa3s0Q0v iUa3s0Q0v = (IUa3s0Q0v) jpjvk;
                d24Zke d24zke = iUa3s0Q0v.whjgU;
                List list2 = pZuL4W.f6rOkeW;
                aXn6vn2N2 = AXn6vn2N.f6rOkeW(aXn6vn2N2, null, 0L, TimelineKeyframeEngine.ezDzCv6, d24zke, null, null, 0, pZuL4W.l844Z(d24zke, iUa3s0Q0v.ezDzCv6), null, null, null, 1911);
            }
            arrayList2.add(aXn6vn2N2);
            i2 = i4;
        }
        return arrayList2;
    }

    public static List EdgpIq(long j, List list) {
        if (j == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) it.next();
            for (ixQaRVkBD ixqarvkbd : ixQaRVkBD.f6rOkeW()) {
                List<AXn6vn2N> UgSSdblux = xsf5ve8ae.UgSSdblux(ixqarvkbd);
                UgSSdblux.getClass();
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(UgSSdblux, 10));
                for (AXn6vn2N aXn6vn2N : UgSSdblux) {
                    long j2 = aXn6vn2N.AAWjF6fH + j;
                    arrayList2.add(AXn6vn2N.f6rOkeW(aXn6vn2N, null, j2 < 0 ? 0L : j2, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, null, null, 2045));
                }
                xsf5ve8ae = xsf5ve8ae.AAWjF6fH(ixqarvkbd, arrayList2);
            }
            arrayList.add(xsf5ve8ae);
        }
        return arrayList;
    }

    public static final float HyZdy(float f, float f2, float[] fArr) {
        return (fArr[1] * f2) + (fArr[0] * f);
    }

    public static final byte[] IexGxNR(OeH2scV0n oeH2scV0n, rQxAQQ rqxaqq, String str) {
        oeH2scV0n.f6rOkeW();
        File file = new File(str);
        if (!file.isFile()) {
            throw new ryLm9ErVE(ODAl9zR2E.yzolvGg, null, null, 6);
        }
        rQxAQQ.f6rOkeW(file.length(), rqxaqq.l844Z, "file bytes");
        return GQ54eJClC.hnbcH(file);
    }

    public static g1HAniyh JDp16(AuZolZg1 auZolZg1, PoseTrack_A9wpCYS a9wpCYS) {
        boolean Ads_z;
        g1HAniyh g1haniyh = auZolZg1.M2b6zB;
        if (g1haniyh == null) {
            a9wpCYS.rinpGNjq6(390452338);
            a9wpCYS.VqSO4Lt(false);
            g1haniyh = null;
            Ads_z = false;
        } else {
            a9wpCYS.rinpGNjq6(390452339);
            R9hGpsRM r9hGpsRM = (R9hGpsRM) a9wpCYS.QVd7WzeM(pThg53.f6rOkeW);
            if (EffectDef_kpF3wsvz.efpUr(g1haniyh.QVd7WzeM, r9hGpsRM)) {
                Ads_z = false;
            } else {
                g1haniyh = g1haniyh.f6rOkeW(g1haniyh.f6rOkeW, g1haniyh.whjgU, g1haniyh.ezDzCv6, g1haniyh.ul9uLJUM, g1haniyh.l844Z, g1haniyh.UgSSdblux, g1haniyh.HFMOOd6dn, g1haniyh.pCMOplmOO, g1haniyh.ADIKda, g1haniyh.AAWjF6fH, r9hGpsRM, g1haniyh.ETXmI, g1haniyh.yzolvGg, g1haniyh.LyrUgTu, g1haniyh.wZgCypW, g1haniyh.K9OlLG, g1haniyh.VqSO4Lt, g1haniyh.qLct9R1Ik, g1haniyh.rj2oTU, g1haniyh.rGxYDgGQl, g1haniyh.O6GpiiET, g1haniyh.v1apS, g1haniyh.LjzdkTaiR, g1haniyh.kYyJL6z, g1haniyh.u7AVZt5, g1haniyh.nccOKIk2y, g1haniyh.efpUr, g1haniyh.wG8XtF, g1haniyh.YjE2wtb2, g1haniyh.wDcZsq, g1haniyh.JDp16, g1haniyh.rDKpR1, g1haniyh.lfEweIeJ, g1haniyh.j8bBm6Bc, g1haniyh.Nz1TwXGk, g1haniyh.IexGxNR, g1haniyh.BeCsUfuE, g1haniyh.jFnKp, g1haniyh.HyZdy, g1haniyh.DeqBrqJkz, g1haniyh.nxY6Wnl, g1haniyh.vnhhF08tq, g1haniyh.udFZ2CUi);
                auZolZg1.M2b6zB = g1haniyh;
                Ads_z = false;
            }
            a9wpCYS.VqSO4Lt(Ads_z);
        }
        if (g1haniyh != null) {
            a9wpCYS.rinpGNjq6(-1788515437);
            a9wpCYS.VqSO4Lt(Ads_z);
            return g1haniyh;
        }
        a9wpCYS.rinpGNjq6(-1788321191);
        long ezDzCv6 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.rj2oTU);
        long ezDzCv62 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.u7AVZt5);
        h7SNN h7snn = Timeline_lEaEuxc.UgSSdblux;
        long ezDzCv63 = FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, h7snn), 0.38f);
        long ezDzCv64 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.yzolvGg);
        long j = FLGa5.ETXmI;
        long ezDzCv65 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.ul9uLJUM);
        long ezDzCv66 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.ETXmI);
        R9hGpsRM r9hGpsRM2 = (R9hGpsRM) a9wpCYS.QVd7WzeM(pThg53.f6rOkeW);
        long ezDzCv67 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.v1apS);
        long ezDzCv68 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.JDp16);
        long ezDzCv69 = FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.ADIKda), 0.12f);
        long ezDzCv610 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.K9OlLG);
        long ezDzCv611 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.O6GpiiET);
        long ezDzCv612 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.wDcZsq);
        long ezDzCv613 = FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.pCMOplmOO), 0.38f);
        long ezDzCv614 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.wZgCypW);
        long ezDzCv615 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.kYyJL6z);
        long ezDzCv616 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.lfEweIeJ);
        long ezDzCv617 = FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.QVd7WzeM), 0.38f);
        long ezDzCv618 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.qLct9R1Ik);
        long ezDzCv619 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.rGxYDgGQl);
        long ezDzCv620 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.YjE2wtb2);
        long ezDzCv621 = FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.HFMOOd6dn), 0.38f);
        long ezDzCv622 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.LyrUgTu);
        h7SNN h7snn2 = Timeline_lEaEuxc.nccOKIk2y;
        long ezDzCv623 = frhJOs.ezDzCv6(auZolZg1, h7snn2);
        long ezDzCv624 = frhJOs.ezDzCv6(auZolZg1, h7snn2);
        long ezDzCv625 = FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, h7snn), 0.38f);
        long ezDzCv626 = frhJOs.ezDzCv6(auZolZg1, h7snn2);
        long ezDzCv627 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.LjzdkTaiR);
        long ezDzCv628 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.rDKpR1);
        long ezDzCv629 = FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.AAWjF6fH), 0.38f);
        long ezDzCv630 = frhJOs.ezDzCv6(auZolZg1, Timeline_lEaEuxc.VqSO4Lt);
        h7SNN h7snn3 = Timeline_lEaEuxc.efpUr;
        long ezDzCv631 = frhJOs.ezDzCv6(auZolZg1, h7snn3);
        long ezDzCv632 = frhJOs.ezDzCv6(auZolZg1, h7snn3);
        long ezDzCv633 = FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, h7snn3), 0.38f);
        long ezDzCv634 = frhJOs.ezDzCv6(auZolZg1, h7snn3);
        h7SNN h7snn4 = Timeline_lEaEuxc.wG8XtF;
        g1HAniyh g1haniyh2 = new g1HAniyh(ezDzCv6, ezDzCv62, ezDzCv63, ezDzCv64, j, j, j, j, ezDzCv65, ezDzCv66, r9hGpsRM2, ezDzCv67, ezDzCv68, ezDzCv69, ezDzCv610, ezDzCv611, ezDzCv612, ezDzCv613, ezDzCv614, ezDzCv615, ezDzCv616, ezDzCv617, ezDzCv618, ezDzCv619, ezDzCv620, ezDzCv621, ezDzCv622, ezDzCv623, ezDzCv624, ezDzCv625, ezDzCv626, ezDzCv627, ezDzCv628, ezDzCv629, ezDzCv630, ezDzCv631, ezDzCv632, ezDzCv633, ezDzCv634, frhJOs.ezDzCv6(auZolZg1, h7snn4), frhJOs.ezDzCv6(auZolZg1, h7snn4), FLGa5.ezDzCv6(frhJOs.ezDzCv6(auZolZg1, h7snn4), 0.38f), frhJOs.ezDzCv6(auZolZg1, h7snn4));
        auZolZg1.M2b6zB = g1haniyh2;
        a9wpCYS.VqSO4Lt(Ads_z);
        return g1haniyh2;
    }

    public static wGMl1V Je7HgT(ArrayList arrayList, int i, long j, wGMl1V wgml1v) {
        int i2;
        float f;
        long j2;
        long j3;
        Float valueOf;
        QardIN whjgU;
        String str;
        wgml1v.getClass();
        long j4 = wgml1v.isEmpty() ? Long.MAX_VALUE : wgml1v.ADIKda;
        long j5 = wgml1v.isEmpty() ? Long.MIN_VALUE : wgml1v.AAWjF6fH;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            int i4 = i3 + 1;
            Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) obj;
            if (xsf5ve8ae.ul9uLJUM) {
                boolean l844Z = xsf5ve8ae.l844Z();
                OfhZnUJa ofhZnUJa = xsf5ve8ae.HFMOOd6dn;
                boolean Ads_z = true;
                if (l844Z) {
                    ArrayList ezDzCv6 = ofhZnUJa.ezDzCv6();
                    if (ezDzCv6.isEmpty()) {
                        j2 = Long.MIN_VALUE;
                        j3 = Long.MAX_VALUE;
                        f = TimelineKeyframeEngine.ezDzCv6;
                    } else {
                        f = TimelineKeyframeEngine.ezDzCv6;
                        int size2 = ezDzCv6.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj2 = ezDzCv6.get(i5);
                            i5++;
                            String str2 = (String) obj2;
                            if (!T2AXuk0.w1oFEcp8(str2, "W") && !str2.startsWith("E") && ((whjgU = ofhZnUJa.whjgU(str2)) == null || (str = whjgU.pCMOplmOO) == null || !(!FrFCZD.M2b6zB(str)))) {
                            }
                            return new wGMl1V(Long.MIN_VALUE, Long.MAX_VALUE);
                        }
                        j2 = Long.MIN_VALUE;
                        j3 = Long.MAX_VALUE;
                    }
                } else {
                    f = TimelineKeyframeEngine.ezDzCv6;
                    List<ixQaRVkBD> w1oFEcp82 = oq9Xze3p.w1oFEcp8(ixQaRVkBD.WIGGLE_POS_X, ixQaRVkBD.WIGGLE_POS_Y, ixQaRVkBD.WIGGLE_SCALE, ixQaRVkBD.WIGGLE_ROTATION);
                    if (!w1oFEcp82.isEmpty()) {
                        for (ixQaRVkBD ixqarvkbd : w1oFEcp82) {
                            if (xsf5ve8ae.whjgU(ixqarvkbd) == TimelineKeyframeEngine.ezDzCv6 && xsf5ve8ae.UgSSdblux(ixqarvkbd).isEmpty()) {
                            }
                            return new wGMl1V(Long.MIN_VALUE, Long.MAX_VALUE);
                        }
                    }
                    j2 = Long.MIN_VALUE;
                    j3 = Long.MAX_VALUE;
                }
                long j6 = j3;
                for (All7tMVsF all7tMVsF : xsf5ve8ae.ABtCvv) {
                    j6 = Math.min(j6, j + all7tMVsF.whjgU);
                    j2 = Math.max(j2, j + all7tMVsF.whjgU);
                    i4 = i4;
                    Ads_z = Ads_z;
                }
                int i6 = i4;
                Iterator it = ixQaRVkBD.f6rOkeW().iterator();
                while (it.hasNext()) {
                    for (AXn6vn2N aXn6vn2N : xsf5ve8ae.UgSSdblux((ixQaRVkBD) it.next())) {
                        j6 = Math.min(j6, aXn6vn2N.AAWjF6fH);
                        j2 = Math.max(j2, aXn6vn2N.AAWjF6fH);
                        i6 = i6;
                        it = it;
                    }
                }
                i2 = i6;
                if (j6 <= j2) {
                    float f2 = xsf5ve8ae.QVd7WzeM;
                    Iterator it2 = xsf5ve8ae.yzolvGg.iterator();
                    if (it2.hasNext()) {
                        float f3 = ((AXn6vn2N) it2.next()).QVd7WzeM;
                        while (it2.hasNext()) {
                            f3 = Math.max(f3, ((AXn6vn2N) it2.next()).QVd7WzeM);
                        }
                        valueOf = Float.valueOf(f3);
                    } else {
                        valueOf = null;
                    }
                    float max = Math.max(f2, valueOf != null ? valueOf.floatValue() : f);
                    if (max >= f) {
                        f = max;
                    }
                    int i7 = i - 1;
                    if (i7 < 0) {
                        i7 = 0;
                    }
                    j4 = Math.min(j4, j6);
                    j5 = Math.max(j5, j2 + ((long) (i7 * f)));
                }
            } else {
                i2 = i4;
            }
            i3 = i2;
        }
        return j4 > j5 ? wGMl1V.ETXmI : new wGMl1V(j4, j5);
    }

    public static final float K9OlLG(float[] fArr, float[] fArr2) {
        Iterator it = new yLL1s(0, 2, 1).iterator();
        double d = 0.0d;
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return (float) d;
            }
            int nextInt = vga4y9fVar.nextInt();
            d += fArr2[nextInt] * fArr[nextInt];
        }
    }

    public static lSDO98 LjzdkTaiR(byte[] bArr, int i, HZG6iE9 hZG6iE9, int i2, OeH2scV0n oeH2scV0n, rQxAQQ rqxaqq) {
        long j = rqxaqq.UgSSdblux;
        if (i >= 0 && i < 49) {
            int i3 = 1;
            if (1 <= i2 && i2 < 2049) {
                int min = Math.min(i2, (int) Math.sqrt(j / ((Math.max(1, i) * 4) * 1.3333333333333333d)));
                while (true) {
                    int i4 = i3 * 2;
                    if (i4 > min) {
                        oeH2scV0n.f6rOkeW();
                        try {
                            lSDO98 lsdo98 = (lSDO98) hZG6iE9.invoke(bArr, Integer.valueOf(i3));
                            oeH2scV0n.f6rOkeW();
                            rQxAQQ.f6rOkeW(Math.max(lsdo98.f6rOkeW, lsdo98.whjgU), i3, "texture side");
                            return lsdo98;
                        } catch (CancellationException e) {
                            throw e;
                        } catch (ryLm9ErVE e2) {
                            throw e2;
                        } catch (Exception e3) {
                            throw new ryLm9ErVE(ODAl9zR2E.K9OlLG, e3, null, 4);
                        }
                    }
                    i3 = i4;
                }
            }
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public static float[] LyrUgTu(float f, float f2, ixiNe ixine, DataModel_yluye yluyeVar) {
        ixine.getClass();
        if (f <= TimelineKeyframeEngine.ezDzCv6 || f2 <= TimelineKeyframeEngine.ezDzCv6) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        float hRCPsn = Graphics_yhKfRoIU.hRCPsn(f2);
        float floatValue = yluyeVar != null ? ((Number) yluyeVar.ADIKda).floatValue() : 0.01f * hRCPsn;
        float floatValue2 = yluyeVar != null ? ((Number) yluyeVar.AAWjF6fH).floatValue() : 100.0f * hRCPsn;
        float tan = (float) (1.0d / Math.tan((Graphics_yhKfRoIU.w1oFEcp8(ixine.HFMOOd6dn) * 3.141592653589793d) / 360.0d));
        float[] OOSfM96gc = Graphics_yhKfRoIU.OOSfM96gc(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        float[] OOSfM96gc2 = Graphics_yhKfRoIU.OOSfM96gc(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6);
        float[] OOSfM96gc3 = Graphics_yhKfRoIU.OOSfM96gc(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        float[] fArr = {ixine.f6rOkeW, ixine.whjgU, hRCPsn - ixine.ezDzCv6};
        float f3 = floatValue - floatValue2;
        float[] BeCsUfuE2 = BeCsUfuE(new float[]{(tan * f2) / f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -tan, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (floatValue2 + floatValue) / f3, -1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ((floatValue2 * 2.0f) * floatValue) / f3, TimelineKeyframeEngine.ezDzCv6}, new float[]{OOSfM96gc[0], OOSfM96gc2[0], OOSfM96gc3[0], TimelineKeyframeEngine.ezDzCv6, OOSfM96gc[1], OOSfM96gc2[1], OOSfM96gc3[1], TimelineKeyframeEngine.ezDzCv6, OOSfM96gc[2], OOSfM96gc2[2], OOSfM96gc3[2], TimelineKeyframeEngine.ezDzCv6, -K9OlLG(fArr, OOSfM96gc), -K9OlLG(fArr, OOSfM96gc2), -K9OlLG(fArr, OOSfM96gc3), 1.0f});
        Graphics_yhKfRoIU.wZgCypW(BeCsUfuE2, ixine.pCMOplmOO, f, f2);
        return BeCsUfuE2;
    }

    public static boolean M2b6zB(int i, ZsGXTw2sM zsGXTw2sM, Object obj) {
        tm1 tm1Var = (tm1) zsGXTw2sM.yzolvGg;
        int i2 = zsGXTw2sM.AAWjF6fH;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            zsGXTw2sM.K54fJgGL(0);
            ((no1) obj).ul9uLJUM(i3 << 3, Long.valueOf(tm1Var.wZgCypW()));
            return true;
        }
        if (i4 == 1) {
            zsGXTw2sM.K54fJgGL(1);
            ((no1) obj).ul9uLJUM((i3 << 3) | 1, Long.valueOf(tm1Var.VqSO4Lt()));
            return true;
        }
        if (i4 == 2) {
            ((no1) obj).ul9uLJUM((i3 << 3) | 2, zsGXTw2sM.vw9q9qHLp());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i != 0) {
                    return false;
                }
                Analytics_BvM6dqV.yzolvGg("Protocol message end-group tag did not match expected tag.");
                return false;
            }
            if (i4 != 5) {
                Analytics_BvM6dqV.AAWjF6fH();
                return false;
            }
            zsGXTw2sM.K54fJgGL(5);
            ((no1) obj).ul9uLJUM(5 | (i3 << 3), Integer.valueOf(tm1Var.qLct9R1Ik()));
            return true;
        }
        no1 f6rOkeW = no1.f6rOkeW();
        int i5 = i3 << 3;
        int i6 = i + 1;
        if (i6 >= 100) {
            Analytics_BvM6dqV.yzolvGg("Protocol message had too many levels Ads_of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return false;
        }
        while (zsGXTw2sM.DVehOvVpO() != Integer.MAX_VALUE && M2b6zB(i6, zsGXTw2sM, f6rOkeW)) {
        }
        if ((i5 | 4) != zsGXTw2sM.AAWjF6fH) {
            Analytics_BvM6dqV.yzolvGg("Protocol message end-group tag did not match expected tag.");
            return false;
        }
        if (f6rOkeW.l844Z) {
            f6rOkeW.l844Z = false;
        }
        ((no1) obj).ul9uLJUM(i5 | 3, f6rOkeW);
        return true;
    }

    public static final float[] NypfFTf(int i, ArrayList arrayList, boolean Ads_z) {
        if (Ads_z) {
            i = (i * 3) + 1;
        }
        return (float[]) arrayList.get(i);
    }

    public static oc864eBag Nz1TwXGk(PoseTrack_gUo9vfan guo9vfan, OeH2scV0n oeH2scV0n, rQxAQQ rqxaqq, File file, byte[] bArr, iE1Yf3yp ie1yf3yp, int i) {
        if ((i & 8) != 0) {
            file = null;
        }
        if ((i & 16) != 0) {
            bArr = null;
        }
        if ((i & 32) != 0) {
            ie1yf3yp = null;
        }
        return j8bBm6Bc(guo9vfan, oeH2scV0n, rqxaqq, file, bArr, ie1yf3yp, new kqX6QuKU(13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object, java.util.Map] */
    public static ArrayList O6GpiiET(ib3rYY ib3ryy) {
        LQieKsISC lQieKsISC;
        LQieKsISC lQieKsISC2;
        List list = ib3ryy.pCMOplmOO;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            u6rhnCywH u6rhncywh = (u6rhnCywH) obj;
            if (u6rhncywh.pCMOplmOO && u6rhncywh.ezDzCv6 != Djsh1Uwy.FRONT) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            u6rhnCywH u6rhncywh2 = (u6rhnCywH) obj2;
            String str = u6rhncywh2.f6rOkeW;
            float f = u6rhncywh2.ul9uLJUM;
            float f2 = u6rhncywh2.l844Z;
            Djsh1Uwy djsh1Uwy = u6rhncywh2.ezDzCv6;
            Map map = u6rhncywh2.ADIKda;
            int i2 = amsg4t.f6rOkeW[djsh1Uwy.ordinal()];
            LQieKsISC lQieKsISC3 = LQieKsISC.ADIKda;
            if (i2 == 1) {
                Float f3 = (Float) map.get("radius");
                if (f3 != null) {
                    ?? singletonMap = Collections.singletonMap("radius", Float.valueOf(f3.floatValue()));
                    singletonMap.getClass();
                    lQieKsISC2 = singletonMap;
                } else {
                    lQieKsISC2 = null;
                }
                if (lQieKsISC2 != null) {
                    lQieKsISC = lQieKsISC2;
                    arrayList2.add(new pZqXG(str, f, f2, djsh1Uwy, lQieKsISC));
                }
            }
            lQieKsISC = lQieKsISC3;
            arrayList2.add(new pZqXG(str, f, f2, djsh1Uwy, lQieKsISC));
        }
        return arrayList2;
    }

    public static List QVd7WzeM(List list, long j, float f, d24Zke d24zke, long j2) {
        Object obj;
        list.getClass();
        d24zke.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (Math.abs(((AXn6vn2N) obj2).AAWjF6fH - j) <= j2) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long abs = Math.abs(((AXn6vn2N) next).AAWjF6fH - j);
                do {
                    Object next2 = it.next();
                    long abs2 = Math.abs(((AXn6vn2N) next2).AAWjF6fH - j);
                    if (abs > abs2) {
                        next = next2;
                        abs = abs2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        AXn6vn2N aXn6vn2N = (AXn6vn2N) obj;
        if (aXn6vn2N == null) {
            return BVWVeKmIb.pKfbhz1(BVWVeKmIb.Iae6nVod2(list, new AXn6vn2N(null, j, f, d24zke, null, null, 0, null, null, null, null, 2033)), new hmdnWs(17));
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AXn6vn2N aXn6vn2N2 = (AXn6vn2N) it2.next();
            if (EffectDef_kpF3wsvz.efpUr(aXn6vn2N2.ADIKda, aXn6vn2N.ADIKda)) {
                aXn6vn2N2 = AXn6vn2N.f6rOkeW(aXn6vn2N2, null, 0L, f, null, null, null, 0, null, null, null, null, 2043);
            }
            arrayList2.add(aXn6vn2N2);
        }
        return arrayList2;
    }

    public static Float UhKhm3qDn(List list, int i, long j) {
        AXn6vn2N aXn6vn2N;
        List pKfbhz1 = BVWVeKmIb.pKfbhz1(list, new hmdnWs(21));
        AXn6vn2N aXn6vn2N2 = (AXn6vn2N) BVWVeKmIb.rhcemTaC(pKfbhz1, i);
        if (aXn6vn2N2 == null || (aXn6vn2N = (AXn6vn2N) BVWVeKmIb.rhcemTaC(pKfbhz1, i + 1)) == null) {
            return null;
        }
        long j2 = aXn6vn2N.AAWjF6fH - aXn6vn2N2.AAWjF6fH;
        if (j2 < 1) {
            j2 = 1;
        }
        return Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc((j - r0) / j2, TimelineKeyframeEngine.ezDzCv6, 1.0f));
    }

    public static void VIhQS3(ib3rYY ib3ryy, cOQBi coqbi, double[] dArr) {
        double d;
        double d2;
        float f;
        float f2;
        Djsh1Uwy djsh1Uwy;
        coqbi.getClass();
        ArrayList arrayList = coqbi.whjgU;
        dArr.getClass();
        List<u6rhnCywH> list = ib3ryy.pCMOplmOO;
        HashMap hashMap = new HashMap(list.size() * 2);
        for (u6rhnCywH u6rhncywh : list) {
            hashMap.put(u6rhncywh.f6rOkeW, u6rhncywh);
        }
        int size = arrayList.size();
        boolean Ads_z = dArr.length >= size * 4;
        int size2 = arrayList.size();
        for (int i = 0; i < size2; i++) {
            u6rhnCywH u6rhncywh2 = (u6rhnCywH) hashMap.get(arrayList.get(i));
            int i2 = i * 2;
            dArr[i2] = u6rhncywh2 != null ? u6rhncywh2.UgSSdblux : Double.NaN;
            dArr[i2 + 1] = u6rhncywh2 != null ? u6rhncywh2.HFMOOd6dn : Double.NaN;
            if (Ads_z) {
                boolean z2 = u6rhncywh2 != null && ((djsh1Uwy = u6rhncywh2.ezDzCv6) == Djsh1Uwy.BEND || djsh1Uwy == Djsh1Uwy.FREE);
                int i3 = (size * 2) + i2;
                if (z2) {
                    u6rhncywh2.getClass();
                    Map map = u6rhncywh2.ADIKda;
                    map.getClass();
                    Float f3 = (Float) map.get("rot");
                    if (f3 != null) {
                        if (Math.abs(f3.floatValue()) > Float.MAX_VALUE) {
                            f3 = null;
                        }
                        if (f3 != null) {
                            f2 = f3.floatValue();
                            d = EffectDef_p54LN8d.j8bBm6Bc(f2, -720.0f, 720.0f);
                        }
                    }
                    f2 = TimelineKeyframeEngine.ezDzCv6;
                    d = EffectDef_p54LN8d.j8bBm6Bc(f2, -720.0f, 720.0f);
                } else {
                    d = 0.0d;
                }
                dArr[i3] = d;
                int i4 = i3 + 1;
                if (z2) {
                    u6rhncywh2.getClass();
                    Map map2 = u6rhncywh2.ADIKda;
                    map2.getClass();
                    Float f4 = (Float) map2.get("scale");
                    if (f4 != null) {
                        Float f5 = Math.abs(f4.floatValue()) <= Float.MAX_VALUE ? f4 : null;
                        if (f5 != null) {
                            f = f5.floatValue();
                            d2 = EffectDef_p54LN8d.j8bBm6Bc(f, 5.0f, 2000.0f) / 100.0d;
                        }
                    }
                    f = 100.0f;
                    d2 = EffectDef_p54LN8d.j8bBm6Bc(f, 5.0f, 2000.0f) / 100.0d;
                } else {
                    d2 = 1.0d;
                }
                dArr[i4] = d2;
            }
        }
    }

    public static ArrayList VqSO4Lt(List list, R0EH4gGPy r0EH4gGPy) {
        boolean Ads_z;
        int nextInt;
        list.getClass();
        boolean z2 = r0EH4gGPy.whjgU;
        mrI7fr mri7fr = r0EH4gGPy.f6rOkeW;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            int i = 3;
            float f = TimelineKeyframeEngine.ezDzCv6;
            if (!hasNext) {
                break;
            }
            List<float[]> list2 = (List) it.next();
            ArrayList arrayList3 = new ArrayList();
            float[] fArr = (float[]) BVWVeKmIb.Kw4VCW3(list2);
            float f6rOkeW = mri7fr.f6rOkeW(fArr) * (z2 ? 1.0f : -1.0f);
            for (float[] fArr2 : list2) {
                float f6rOkeW2 = mri7fr.f6rOkeW(fArr2) * (z2 ? 1.0f : -1.0f);
                if ((f6rOkeW2 >= f) != (f6rOkeW >= f)) {
                    float f2 = f6rOkeW / (f6rOkeW - f6rOkeW2);
                    float[] fArr3 = new float[i];
                    int i2 = 0;
                    while (i2 < i) {
                        float f3 = fArr[i2];
                        fArr3[i2] = v9PYFr2V.whjgU(fArr2[i2], f3, f2, f3);
                        i2++;
                        i = 3;
                    }
                    arrayList3.add(fArr3);
                    if (!arrayList2.isEmpty()) {
                        int size = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayList2.get(i3);
                            i3++;
                            float[] fArr4 = (float[]) obj;
                            Ads_z = z2;
                            Iterable yll1s = new yLL1s(0, 2, 1);
                            if ((yll1s instanceof Collection) && ((Collection) yll1s).isEmpty()) {
                                break;
                            }
                            Iterator it2 = yll1s.iterator();
                            do {
                                vga4y9f vga4y9fVar = (vga4y9f) it2;
                                if (!vga4y9fVar.QVd7WzeM) {
                                    break;
                                }
                                nextInt = vga4y9fVar.nextInt();
                            } while (Math.abs(fArr4[nextInt] - fArr3[nextInt]) < 1.0E-4f);
                            z2 = Ads_z;
                        }
                    }
                    Ads_z = z2;
                    arrayList2.add(fArr3);
                } else {
                    Ads_z = z2;
                }
                if (f6rOkeW2 >= f) {
                    arrayList3.add(fArr2);
                }
                fArr = fArr2;
                f6rOkeW = f6rOkeW2;
                z2 = Ads_z;
                i = 3;
                f = TimelineKeyframeEngine.ezDzCv6;
            }
            boolean z3 = z2;
            if (arrayList3.size() >= 3) {
                arrayList.add(arrayList3);
            }
            z2 = z3;
        }
        if (arrayList2.size() < 3) {
            return arrayList;
        }
        float[] fArr5 = new float[3];
        for (int i4 = 0; i4 < 3; i4++) {
            int size2 = arrayList2.size();
            double d = 0.0d;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                d += ((float[]) obj2)[i4];
            }
            fArr5[i4] = ((float) d) / arrayList2.size();
        }
        float f4 = mri7fr.f6rOkeW;
        float f5 = mri7fr.whjgU;
        float f6 = mri7fr.ezDzCv6;
        if (Math.abs(f4) > Float.MAX_VALUE || Math.abs(f5) > Float.MAX_VALUE || Math.abs(f6) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        H2ruV h2ruV = Math.abs(f4) < 0.8f ? new H2ruV(1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6) : new H2ruV(TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6);
        float UI_f7 = h2ruV.ezDzCv6;
        float f8 = h2ruV.whjgU;
        float Ads_f9 = (f5 * UI_f7) - (f6 * f8);
        float f10 = h2ruV.f6rOkeW;
        float f11 = (f6 * f10) - (UI_f7 * f4);
        float f12 = (f8 * f4) - (f10 * f5);
        if (Math.abs(Ads_f9) > Float.MAX_VALUE || Math.abs(f11) > Float.MAX_VALUE || Math.abs(f12) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float sqrt = (float) Math.sqrt((f12 * f12) + (f11 * f11) + (Ads_f9 * Ads_f9));
        if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt <= 1.0E-12f) {
            Analytics_hLre3N.wZgCypW("Degenerate model normal");
            return null;
        }
        float f13 = 1.0f / sqrt;
        H2ruV h2ruV2 = new H2ruV(Ads_f9 * f13, f11 * f13, f12 * f13);
        float f14 = h2ruV2.ezDzCv6;
        float f15 = h2ruV2.whjgU;
        float f16 = h2ruV2.f6rOkeW;
        arrayList.add(BVWVeKmIb.pKfbhz1(arrayList2, new hWeyLxsQ(fArr5, new H2ruV((f5 * f14) - (f6 * f15), (f6 * f16) - (f14 * f4), (f4 * f15) - (f5 * f16)), h2ruV2)));
        return arrayList;
    }

    public static final no1 WfEYtijf(Object obj) {
        en1 en1Var = (en1) obj;
        no1 no1Var = en1Var.zzt;
        if (no1Var != no1.UgSSdblux) {
            return no1Var;
        }
        no1 f6rOkeW = no1.f6rOkeW();
        en1Var.zzt = f6rOkeW;
        return f6rOkeW;
    }

    public static ArrayList YjE2wtb2(ib3rYY ib3ryy) {
        float f;
        List list = ib3ryy.pCMOplmOO;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            u6rhnCywH u6rhncywh = (u6rhnCywH) obj;
            if (u6rhncywh.pCMOplmOO && u6rhncywh.ezDzCv6 == Djsh1Uwy.FRONT) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            u6rhnCywH u6rhncywh2 = (u6rhnCywH) obj2;
            String str = u6rhncywh2.f6rOkeW;
            float f2 = u6rhncywh2.ul9uLJUM;
            float f3 = u6rhncywh2.l844Z;
            Map map = u6rhncywh2.ADIKda;
            map.getClass();
            Float f4 = (Float) map.get("extent");
            if (f4 != null) {
                if (Math.abs(f4.floatValue()) > Float.MAX_VALUE) {
                    f4 = null;
                }
                if (f4 != null) {
                    f = f4.floatValue();
                    arrayList2.add(new va9WMP(str, f2, f3, EffectDef_p54LN8d.j8bBm6Bc(f, 4.0f, 800.0f)));
                }
            }
            f = 60.0f;
            arrayList2.add(new va9WMP(str, f2, f3, EffectDef_p54LN8d.j8bBm6Bc(f, 4.0f, 800.0f)));
        }
        return arrayList2;
    }

    public static oc864eBag j8bBm6Bc(PoseTrack_gUo9vfan guo9vfan, OeH2scV0n oeH2scV0n, rQxAQQ rqxaqq, File file, byte[] bArr, iE1Yf3yp ie1yf3yp, HZG6iE9 hZG6iE9) {
        long j;
        PoseTrack_gUo9vfan guo9vfan2;
        PoseTrack_pMMw90wy wDcZsq2;
        PoseTrack_gUo9vfan guo9vfan3;
        Graphics_EP5YqZ eP5YqZ;
        OeH2scV0n oeH2scV0n2;
        PoseTrack_p9iBoa4Xc p9iboa4xc;
        String str;
        qkDvyY qkdvyy;
        guo9vfan.getClass();
        vIMA6 vima6 = guo9vfan.v1apS;
        oeH2scV0n.getClass();
        rqxaqq.getClass();
        if (guo9vfan.rj2oTU != null) {
            return EffectDef_ahYTF0COw.udFZ2CUi(guo9vfan, oeH2scV0n);
        }
        int i = 10;
        int i2 = 0;
        if (EffectDef_kpF3wsvz.efpUr((vima6 == null || (qkdvyy = vima6.wZgCypW) == null) ? null : qkdvyy.whjgU, "relief")) {
            oc864eBag JDp162 = EffectDef_lr.JDp16(guo9vfan, rqxaqq, oeH2scV0n);
            ArrayList arrayList = JDp162.f6rOkeW;
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                bLo1z0 blo1z0 = (bLo1z0) obj;
                float f = vima6.wZgCypW.ul9uLJUM;
                blo1z0.getClass();
                if (blo1z0.ETXmI == 1.0f) {
                    H2ruV h2ruV = blo1z0.whjgU;
                    float f2 = h2ruV.f6rOkeW * f;
                    float f3 = h2ruV.whjgU * f;
                    float f4 = h2ruV.ezDzCv6;
                    if (Math.abs(f2) > Float.MAX_VALUE || Math.abs(f3) > Float.MAX_VALUE || Math.abs(f4) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                        return null;
                    }
                    float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3) + (f2 * f2));
                    if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt <= 1.0E-12f) {
                        Analytics_hLre3N.wZgCypW("Degenerate model normal");
                        return null;
                    }
                    float f5 = 1.0f / sqrt;
                    float f6 = f2 * f5;
                    float UI_f7 = f3 * f5;
                    float f8 = f5 * f4;
                    H2ruV h2ruV2 = new H2ruV(f6, UI_f7, f8);
                    H2ruV h2ruV3 = blo1z0.f6rOkeW;
                    H2ruV f6rOkeW = H2ruV.f6rOkeW(h2ruV3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (blo1z0.QVd7WzeM * f) + h2ruV3.ezDzCv6, 3);
                    float Ads_f9 = -f6;
                    if (Math.abs(f8) > Float.MAX_VALUE || Math.abs(TimelineKeyframeEngine.ezDzCv6) > Float.MAX_VALUE || Math.abs(Ads_f9) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                        return null;
                    }
                    float sqrt2 = (float) Math.sqrt((Ads_f9 * Ads_f9) + (f8 * f8) + TimelineKeyframeEngine.ezDzCv6);
                    if (Math.abs(sqrt2) > Float.MAX_VALUE || sqrt2 <= 1.0E-12f) {
                        Analytics_hLre3N.wZgCypW("Degenerate model normal");
                        return null;
                    }
                    float f10 = 1.0f / sqrt2;
                    blo1z0 = bLo1z0.f6rOkeW(blo1z0, f6rOkeW, h2ruV2, new H2ruV(f8 * f10, TimelineKeyframeEngine.ezDzCv6 * f10, Ads_f9 * f10), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 13304);
                }
                arrayList2.add(blo1z0);
            }
            return new oc864eBag(arrayList2, JDp162.whjgU, JDp162.ezDzCv6);
        }
        if (vima6 != null) {
            return EffectDef_wUzRf.vnhhF08tq(guo9vfan, oeH2scV0n);
        }
        byte[] IexGxNR2 = bArr == null ? IexGxNR(oeH2scV0n, rqxaqq, guo9vfan.whjgU) : bArr;
        rQxAQQ.f6rOkeW(IexGxNR2.length, rqxaqq.l844Z, "file bytes");
        long nanoTime = System.nanoTime();
        if (!EffectDef_kpF3wsvz.efpUr(guo9vfan.ezDzCv6, "glb")) {
            j = nanoTime;
            guo9vfan2 = guo9vfan;
            wDcZsq2 = EffectDef_b22.wDcZsq(T2AXuk0.Nz1TwXGk(0, 0, 3, IexGxNR2), guo9vfan2.QVd7WzeM, guo9vfan2.AAWjF6fH.isEmpty() ? null : new RvWCw2Mv(guo9vfan2, oeH2scV0n, rqxaqq, 1), oeH2scV0n, rqxaqq);
        } else if (file == null || !guo9vfan.wZgCypW) {
            j = nanoTime;
            guo9vfan2 = guo9vfan;
            wDcZsq2 = Model3D_VosXimm.whjgU(Model3D_VosXimm.f6rOkeW, IexGxNR2, oeH2scV0n, rqxaqq, guo9vfan2.LyrUgTu, null, false, false, null, false, null, null, 4080);
        } else {
            try {
                Object obj2 = PoseTrack_jBxdh5dqn.f6rOkeW;
                PoseTrack_p9iBoa4Xc p9iboa4xc2 = guo9vfan.LyrUgTu;
                GLRender_wD1oe4 wd1oe4 = new GLRender_wD1oe4(IexGxNR2, oeH2scV0n, rqxaqq, guo9vfan, 4);
                guo9vfan3 = guo9vfan;
                try {
                    Graphics_EP5YqZ eP5YqZ2 = new Graphics_EP5YqZ(oeH2scV0n, i, rqxaqq);
                    if (ie1yf3yp != null) {
                        eP5YqZ = eP5YqZ2;
                        oeH2scV0n2 = oeH2scV0n;
                        p9iboa4xc = p9iboa4xc2;
                        str = hT5x66.f6rOkeW.f6rOkeW(ie1yf3yp, IexGxNR2, oeH2scV0n);
                    } else {
                        eP5YqZ = eP5YqZ2;
                        oeH2scV0n2 = oeH2scV0n;
                        p9iboa4xc = p9iboa4xc2;
                        str = null;
                    }
                    wDcZsq2 = (PoseTrack_pMMw90wy) PoseTrack_jBxdh5dqn.ezDzCv6(file, IexGxNR2, p9iboa4xc, rqxaqq, oeH2scV0n2, wd1oe4, eP5YqZ, str);
                    j = nanoTime;
                    guo9vfan2 = guo9vfan3;
                } catch (IOException unused) {
                    j = nanoTime;
                    guo9vfan2 = guo9vfan3;
                    Object obj3 = PoseTrack_jBxdh5dqn.f6rOkeW;
                    wDcZsq2 = Model3D_VosXimm.whjgU(Model3D_VosXimm.f6rOkeW, IexGxNR2, oeH2scV0n, rqxaqq, guo9vfan2.LyrUgTu, null, false, false, null, false, null, null, 4080);
                    long nanoTime2 = System.nanoTime();
                    hZG6iE9.invoke("parse", Long.valueOf((nanoTime2 - j) / 1000000));
                    oc864eBag qLct9R1Ik2 = EffectDef_vg0.qLct9R1Ik(wDcZsq2.f6rOkeW, guo9vfan2.l844Z, guo9vfan2.UgSSdblux, guo9vfan2.HFMOOd6dn, guo9vfan2.pCMOplmOO);
                    hZG6iE9.invoke("basis", Long.valueOf((System.nanoTime() - nanoTime2) / 1000000));
                    return qLct9R1Ik2;
                } catch (ryLm9ErVE e) {
                    e = e;
                    if (e.ADIKda != ODAl9zR2E.AAWjF6fH) {
                        throw e;
                    }
                    j = nanoTime;
                    guo9vfan2 = guo9vfan;
                    wDcZsq2 = Model3D_VosXimm.whjgU(Model3D_VosXimm.f6rOkeW, IexGxNR2, oeH2scV0n, rqxaqq, guo9vfan3.LyrUgTu, null, false, false, null, false, null, null, 4080);
                    long nanoTime22 = System.nanoTime();
                    hZG6iE9.invoke("parse", Long.valueOf((nanoTime22 - j) / 1000000));
                    oc864eBag qLct9R1Ik22 = EffectDef_vg0.qLct9R1Ik(wDcZsq2.f6rOkeW, guo9vfan2.l844Z, guo9vfan2.UgSSdblux, guo9vfan2.HFMOOd6dn, guo9vfan2.pCMOplmOO);
                    hZG6iE9.invoke("basis", Long.valueOf((System.nanoTime() - nanoTime22) / 1000000));
                    return qLct9R1Ik22;
                }
            } catch (IOException unused2) {
                j = nanoTime;
                guo9vfan2 = guo9vfan;
            } catch (ryLm9ErVE e2) {
                e = e2;
                guo9vfan3 = guo9vfan;
            }
        }
        long nanoTime222 = System.nanoTime();
        hZG6iE9.invoke("parse", Long.valueOf((nanoTime222 - j) / 1000000));
        oc864eBag qLct9R1Ik222 = EffectDef_vg0.qLct9R1Ik(wDcZsq2.f6rOkeW, guo9vfan2.l844Z, guo9vfan2.UgSSdblux, guo9vfan2.HFMOOd6dn, guo9vfan2.pCMOplmOO);
        hZG6iE9.invoke("basis", Long.valueOf((System.nanoTime() - nanoTime222) / 1000000));
        return qLct9R1Ik222;
    }

    public static AXn6vn2N jFnKp(long j, long j2, List list) {
        Object next;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long abs = Math.abs(((AXn6vn2N) next).AAWjF6fH - j);
                    do {
                        Object next2 = it.next();
                        long abs2 = Math.abs(((AXn6vn2N) next2).AAWjF6fH - j);
                        if (abs > abs2) {
                            next = next2;
                            abs = abs2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            AXn6vn2N aXn6vn2N = (AXn6vn2N) next;
            if (aXn6vn2N != null && Math.abs(aXn6vn2N.AAWjF6fH - j) <= j2) {
                return aXn6vn2N;
            }
        }
        return null;
    }

    public static final Map kYyJL6z(DataModel_EyVXRY eyVXRY, byte[] bArr, PoseTrack_gUo9vfan guo9vfan, OeH2scV0n oeH2scV0n, rQxAQQ rqxaqq) {
        Map map = (Map) eyVXRY.ADIKda;
        if (map != null) {
            return map;
        }
        Model3D_VosXimm vosXimm = Model3D_VosXimm.f6rOkeW;
        oeH2scV0n.getClass();
        rqxaqq.getClass();
        B3OKbdNxs pCMOplmOO = Model3D_VosXimm.pCMOplmOO(bArr, oeH2scV0n, rqxaqq);
        Gs0LuPN gs0LuPN = pCMOplmOO.f6rOkeW;
        LinkedHashMap ADIKda = Model3D_VosXimm.ADIKda(gs0LuPN, new Graphics_YAHK1u(gs0LuPN, pCMOplmOO.whjgU, pCMOplmOO.ezDzCv6, oeH2scV0n, rQxAQQ.pCMOplmOO));
        eyVXRY.ADIKda = ADIKda;
        return ADIKda;
    }

    public static float lfEweIeJ(List list, long j, float f) {
        list.getClass();
        if (!list.isEmpty()) {
            if (list.size() == 1) {
                return ((AXn6vn2N) BVWVeKmIb.K54fJgGL(list)).QVd7WzeM;
            }
            AXn6vn2N aXn6vn2N = (AXn6vn2N) BVWVeKmIb.K54fJgGL(list);
            if (j <= aXn6vn2N.AAWjF6fH) {
                return aXn6vn2N.QVd7WzeM;
            }
            AXn6vn2N aXn6vn2N2 = (AXn6vn2N) BVWVeKmIb.Kw4VCW3(list);
            if (j >= aXn6vn2N2.AAWjF6fH) {
                return aXn6vn2N2.QVd7WzeM;
            }
            int size = list.size() - 1;
            int i = 0;
            while (i < size) {
                AXn6vn2N aXn6vn2N3 = (AXn6vn2N) list.get(i);
                i++;
                AXn6vn2N aXn6vn2N4 = (AXn6vn2N) list.get(i);
                long j2 = aXn6vn2N3.AAWjF6fH;
                d24Zke d24zke = aXn6vn2N3.ETXmI;
                float f2 = aXn6vn2N3.QVd7WzeM;
                if (j >= j2) {
                    long j3 = aXn6vn2N4.AAWjF6fH;
                    Float f3 = aXn6vn2N4.qLct9R1Ik;
                    float f4 = aXn6vn2N4.QVd7WzeM;
                    if (j <= j3) {
                        float f5 = j3 - j2;
                        if (f5 != TimelineKeyframeEngine.ezDzCv6) {
                            float f6 = (j - j2) / f5;
                            Float UI_f7 = aXn6vn2N3.rj2oTU;
                            if (UI_f7 == null && f3 == null) {
                                switch (vjodtL6PH.f6rOkeW[d24zke.ordinal()]) {
                                    case 1:
                                        break;
                                    case 2:
                                        return v9PYFr2V.whjgU(f4, f2, f6, f2);
                                    case 3:
                                        return v9PYFr2V.whjgU(f4, f2, f6 * f6 * f6, f2);
                                    case 4:
                                        float f8 = 1.0f - f6;
                                        return v9PYFr2V.whjgU(f4, f2, 1.0f - ((f8 * f8) * f8), f2);
                                    case 5:
                                        eN7m3vlA en7m3vla = aXn6vn2N3.LyrUgTu;
                                        float Ads_f9 = en7m3vla.f6rOkeW;
                                        float f10 = en7m3vla.whjgU;
                                        eN7m3vlA en7m3vla2 = aXn6vn2N4.yzolvGg;
                                        float f11 = en7m3vla2.f6rOkeW;
                                        float f12 = en7m3vla2.whjgU;
                                        int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(aXn6vn2N3.wZgCypW, 1, 3);
                                        for (int i2 = 0; i2 < Nz1TwXGk2; i2++) {
                                            f6 = v1apS(Ads_f9, f10, f11, f12, f6);
                                        }
                                        return v9PYFr2V.whjgU(f4, f2, f6, f2);
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                        if (f6 < 1.0f) {
                                            List list2 = pZuL4W.f6rOkeW;
                                            return v9PYFr2V.whjgU(f4, f2, pZuL4W.whjgU(d24zke, aXn6vn2N3.K9OlLG, f6), f2);
                                        }
                                        return f4;
                                    default:
                                        Analytics_hLre3N.ADIKda();
                                        return TimelineKeyframeEngine.ezDzCv6;
                                }
                            } else if (d24zke != d24Zke.HOLD) {
                                if (f6 < 1.0f) {
                                    float floatValue = (UI_f7 != null ? UI_f7.floatValue() : 0.0f) + f2;
                                    float floatValue2 = (f3 != null ? f3.floatValue() : 0.0f) + f4;
                                    float nccOKIk2y2 = nccOKIk2y(aXn6vn2N3, aXn6vn2N4, f6);
                                    if (nccOKIk2y2 != TimelineKeyframeEngine.ezDzCv6) {
                                        if (nccOKIk2y2 != 1.0f) {
                                            float f13 = 1.0f - nccOKIk2y2;
                                            float f14 = 3.0f * f13;
                                            return (nccOKIk2y2 * nccOKIk2y2 * nccOKIk2y2 * f4) + (f14 * nccOKIk2y2 * nccOKIk2y2 * floatValue2) + (f13 * f14 * nccOKIk2y2 * floatValue) + (f13 * f13 * f13 * f2);
                                        }
                                    }
                                }
                                return f4;
                            }
                        }
                        return f2;
                    }
                }
            }
        }
        return f;
    }

    public static List nRQYckxJL(List list, long j, float f, long j2) {
        AXn6vn2N jFnKp2 = jFnKp(j, j2, list);
        if (jFnKp2 == null) {
            return QVd7WzeM(list, j, f, d24Zke.LINEAR, j2);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!EffectDef_kpF3wsvz.efpUr(((AXn6vn2N) obj).ADIKda, jFnKp2.ADIKda)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static float nccOKIk2y(AXn6vn2N aXn6vn2N, AXn6vn2N aXn6vn2N2, float f) {
        aXn6vn2N.getClass();
        aXn6vn2N2.getClass();
        d24Zke d24zke = aXn6vn2N.ETXmI;
        switch (vjodtL6PH.f6rOkeW[d24zke.ordinal()]) {
            case 1:
                return TimelineKeyframeEngine.ezDzCv6;
            case 2:
                return f;
            case 3:
                return f * f * f;
            case 4:
                float f2 = 1.0f - f;
                return 1.0f - ((f2 * f2) * f2);
            case 5:
                eN7m3vlA en7m3vla = aXn6vn2N.LyrUgTu;
                float f3 = en7m3vla.f6rOkeW;
                float f4 = en7m3vla.whjgU;
                eN7m3vlA en7m3vla2 = aXn6vn2N2.yzolvGg;
                float f5 = en7m3vla2.f6rOkeW;
                float f6 = en7m3vla2.whjgU;
                int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(aXn6vn2N.wZgCypW, 1, 3);
                for (int i = 0; i < Nz1TwXGk2; i++) {
                    f = v1apS(f3, f4, f5, f6, f);
                }
                return f;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                List list = pZuL4W.f6rOkeW;
                return pZuL4W.whjgU(d24zke, aXn6vn2N.K9OlLG, f);
            default:
                Analytics_hLre3N.ADIKda();
                return TimelineKeyframeEngine.ezDzCv6;
        }
    }

    public static String nxY6Wnl(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (!Character.isLetterOrDigit(charAt) && charAt != '.' && charAt != '_') {
                charAt = '_';
            }
            sb.append(charAt);
        }
        return ((Object) sb) + "-" + Integer.toHexString(str.hashCode()) + "-";
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f7, code lost:
    
        UI_r6 = r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean oi1me3gJ(PackageInfo packageInfo) {
        ApplicationInfo applicationInfo;
        EpZui6E epZui6E;
        SigningInfo signingInfo;
        EpZui6E epZui6E2;
        boolean hasMultipleSigners;
        Signature[] signingCertificateHistory;
        Signature[] signingCertificateHistory2;
        int i;
        if (packageInfo != null) {
            boolean Ads_z = (("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) && ((applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & Token.FINALLY) == 0)) ? false : true;
            try {
                epZui6E = Ads_z ? zx1.ezDzCv6 : zx1.whjgU;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 28) {
                    Signature[] signatureArr = packageInfo.signatures;
                    byte[] bArr = null;
                    if (signatureArr != null && signatureArr.length == 1) {
                        bArr = signatureArr[0].toByteArray();
                    }
                    if (bArr != null) {
                        PwXafHYw pwXafHYw = WuNk8.yzolvGg;
                        Object[] objArr = {bArr};
                        EffectDef_b7ZaW2Sr.wZgCypW(1, objArr);
                        epZui6E2 = new EpZui6E(objArr, 1);
                    } else {
                        PwXafHYw pwXafHYw2 = WuNk8.yzolvGg;
                        epZui6E2 = EpZui6E.K9OlLG;
                    }
                } else {
                    if (i2 < 28) {
                        throw new IllegalStateException();
                    }
                    signingInfo = packageInfo.signingInfo;
                    if (signingInfo != null) {
                        hasMultipleSigners = signingInfo.hasMultipleSigners();
                        if (!hasMultipleSigners) {
                            signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                            if (signingCertificateHistory != null) {
                                PwXafHYw pwXafHYw3 = WuNk8.yzolvGg;
                                Object[] objArr2 = new Object[4];
                                signingCertificateHistory2 = signingInfo.getSigningCertificateHistory();
                                int length = signingCertificateHistory2.length;
                                int i3 = 0;
                                int i4 = 0;
                                while (i3 < length) {
                                    byte[] byteArray = signingCertificateHistory2[i3].toByteArray();
                                    byteArray.getClass();
                                    int length2 = objArr2.length;
                                    int i5 = i4 + 1;
                                    if (i5 < 0) {
                                        throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
                                    }
                                    if (i5 <= length2) {
                                        i = length2;
                                    } else {
                                        i = (length2 >> 1) + length2 + 1;
                                        if (i < i5) {
                                            int highestOneBit = Integer.highestOneBit(i4);
                                            i = highestOneBit + highestOneBit;
                                        }
                                        if (i < 0) {
                                            i = Integer.MAX_VALUE;
                                        }
                                    }
                                    if (i > length2) {
                                        objArr2 = Arrays.copyOf(objArr2, i);
                                    }
                                    objArr2[i4] = byteArray;
                                    i3++;
                                    i4 = i5;
                                }
                                epZui6E2 = i4 == 0 ? EpZui6E.K9OlLG : new EpZui6E(objArr2, i4);
                            }
                        }
                    }
                    PwXafHYw pwXafHYw4 = WuNk8.yzolvGg;
                    epZui6E2 = EpZui6E.K9OlLG;
                }
            } catch (IllegalArgumentException unused) {
                if ((Ads_z ? tGbU5au(packageInfo, zx1.f6rOkeW) : tGbU5au(packageInfo, zx1.f6rOkeW[0])) != null) {
                }
            }
            if (epZui6E2.isEmpty()) {
                throw new IllegalArgumentException("Unable to obtain package certificate history.");
            }
            WuNk8 rGxYDgGQl2 = epZui6E2.rGxYDgGQl();
            int size = rGxYDgGQl2.size();
            int i6 = 0;
            while (i6 < size) {
                byte[] bArr2 = (byte[]) rGxYDgGQl2.get(i6);
                PwXafHYw listIterator = epZui6E.listIterator(0);
                do {
                    int i7 = i6 + 1;
                    if (listIterator.hasNext()) {
                    }
                } while (!Arrays.equals(bArr2, (byte[]) listIterator.next()));
                return true;
            }
        }
        return false;
    }

    public static g1HAniyh qLct9R1Ik(int i, PoseTrack_A9wpCYS a9wpCYS) {
        return JDp16((AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW), a9wpCYS);
    }

    public static SuirMGP rinpGNjq6(SuirMGP suirMGP, PoseTrack_gUo9vfan guo9vfan, rQxAQQ rqxaqq, int i, Uu1AN uu1AN) {
        aSpTn2 asptn2 = aSpTn2.VqSO4Lt;
        suirMGP.getClass();
        rqxaqq.getClass();
        List<NgIcUzJPz> list = suirMGP.f6rOkeW;
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((NgIcUzJPz) it.next()).ezDzCv6);
        }
        List list2 = guo9vfan.ADIKda;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (hashSet.contains(((kwxop) obj).f6rOkeW)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            kwxop kwxopVar = (kwxop) obj2;
            List list3 = Model3D_skFP3.f6rOkeW;
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                tvAmOQAiJ tvamoqaij = (tvAmOQAiJ) kwxopVar.l844Z.get(((l9QR6) it2.next()).f6rOkeW);
                if (tvamoqaij != null) {
                    arrayList3.add(tvamoqaij);
                }
            }
            kD6XDyk.rinpGNjq6(arrayList3, arrayList2);
        }
        List ChGta = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList2));
        if (ChGta.isEmpty()) {
            return suirMGP;
        }
        long j = 0;
        for (NgIcUzJPz ngIcUzJPz : list) {
            j = H6OWkXZ5h.HFMOOd6dn(ngIcUzJPz.whjgU.capacity(), 2L, ngIcUzJPz.f6rOkeW.capacity() * 4, j);
        }
        long j2 = (((rqxaqq.HFMOOd6dn * 3) / 4) - 65536) - j;
        long j3 = rqxaqq.UgSSdblux;
        if (j2 < 0) {
            j2 = 0;
        }
        long min = Math.min(j3, j2);
        int sqrt = (int) Math.sqrt(min / ((ChGta.size() * 4) * 1.3333333333333333d));
        if (sqrt < 1) {
            sqrt = 1;
        }
        int min2 = Math.min(2048, Math.min(i, sqrt));
        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(ChGta, 10));
        Iterator it3 = ChGta.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((tvAmOQAiJ) it3.next()).f6rOkeW);
        }
        List ChGta2 = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList4));
        int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(ChGta2, 10));
        if (ABtCvv2 < 16) {
            ABtCvv2 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv2);
        for (Object obj3 : ChGta2) {
            uu1AN.f6rOkeW();
            File file = new File((String) obj3);
            if (!file.isFile()) {
                throw new ryLm9ErVE(ODAl9zR2E.yzolvGg, null, null, 6);
            }
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            rQxAQQ.f6rOkeW(file.length(), rqxaqq.l844Z, "image bytes");
            lSDO98 lsdo98 = (lSDO98) asptn2.invoke(GQ54eJClC.hnbcH(file), Integer.valueOf(min2));
            rQxAQQ.f6rOkeW(Math.max(lsdo98.f6rOkeW, lsdo98.whjgU), min2, "texture side");
            uu1AN.f6rOkeW();
            linkedHashMap2.put(obj3, lsdo98);
            linkedHashMap = linkedHashMap2;
        }
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        int ABtCvv3 = P70L5.ABtCvv(vughN.nRQYckxJL(ChGta, 10));
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(ABtCvv3 < 16 ? 16 : ABtCvv3);
        for (Object obj4 : ChGta) {
            tvAmOQAiJ tvamoqaij2 = (tvAmOQAiJ) obj4;
            uu1AN.f6rOkeW();
            linkedHashMap4.put(obj4, Timeline_lEaEuxc.LjzdkTaiR((lSDO98) P70L5.EdgpIq(tvamoqaij2.f6rOkeW, linkedHashMap3), tvamoqaij2));
        }
        long j4 = 0;
        while (linkedHashMap4.values().iterator().hasNext()) {
            j4 += ((lSDO98) r2.next()).ezDzCv6.length;
        }
        rQxAQQ.f6rOkeW(j4, min, "texture bytes");
        String str = suirMGP.ezDzCv6 + " textures=" + ChGta.size() + "@" + min2;
        F6ohoFf f6ohoFf = suirMGP.ul9uLJUM;
        faUi95Od faui95od = suirMGP.l844Z;
        VJErO4 vJErO4 = suirMGP.UgSSdblux;
        vJErO4.getClass();
        return new SuirMGP(list, linkedHashMap4, str, f6ohoFf, faui95od, vJErO4);
    }

    public static g1HAniyh rj2oTU(long j, long j2, long j3, long j4, long j5, long j6, long j7, PoseTrack_A9wpCYS a9wpCYS, int i) {
        long j8 = (i & 1) != 0 ? FLGa5.yzolvGg : j;
        long j9 = (i & 2) != 0 ? FLGa5.yzolvGg : j2;
        long j10 = FLGa5.yzolvGg;
        return JDp16((AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW), a9wpCYS).f6rOkeW(j8, j9, j10, j10, j10, j10, j10, j10, j3, j10, null, j4, j5, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, (i & 8388608) != 0 ? j10 : j6, (i & 16777216) != 0 ? j10 : j7, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10);
    }

    public static os1 tGbU5au(PackageInfo packageInfo, os1... os1VarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        au1 au1Var = new au1(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < os1VarArr.length; i++) {
            if (os1VarArr[i].equals(au1Var)) {
                return os1VarArr[i];
            }
        }
        return null;
    }

    public static final byte[] u7AVZt5(OeH2scV0n oeH2scV0n, rQxAQQ rqxaqq, String str) {
        oeH2scV0n.f6rOkeW();
        File file = new File(str);
        if (!file.isFile()) {
            throw new ryLm9ErVE(ODAl9zR2E.yzolvGg, null, null, 6);
        }
        rQxAQQ.f6rOkeW(file.length(), rqxaqq.l844Z, "file bytes");
        return GQ54eJClC.hnbcH(file);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float[] udFZ2CUi(float[] fArr, ArrayList arrayList, String str, float f, boolean Ads_z) {
        float[] fArr2;
        float[] fArr3;
        fArr.getClass();
        boolean equals = str.equals("CUBICSPLINE");
        if (fArr.length == 0) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        char c = 3;
        if (arrayList.size() != fArr.length * (equals ? 3 : 1)) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        if (arrayList.isEmpty()) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((float[]) obj).length != ((float[]) arrayList.get(0)).length) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
            }
        }
        double d = 0.0d;
        if (f <= fArr[0]) {
            float[] NypfFTf2 = NypfFTf(0, arrayList, equals);
            fArr3 = Arrays.copyOf(NypfFTf2, NypfFTf2.length);
        } else {
            if (f < vgE25n5N.hnbcH(fArr)) {
                int length = fArr.length - 1;
                int i2 = 1;
                while (i2 < length) {
                    int i3 = (i2 + length) >>> 1;
                    if (fArr[i3] > f) {
                        length = i3;
                    } else {
                        i2 = i3 + 1;
                    }
                }
                int i4 = i2 - 1;
                float f2 = fArr[i2];
                float f3 = fArr[i4];
                float f4 = f2 - f3;
                float f5 = (f - f3) / f4;
                float[] NypfFTf3 = NypfFTf(i4, arrayList, equals);
                float[] NypfFTf4 = NypfFTf(i2, arrayList, equals);
                int hashCode = str.hashCode();
                fArr2 = null;
                float f6 = 1.0f;
                if (hashCode == -2049342683) {
                    if (str.equals("LINEAR")) {
                        if (Ads_z) {
                            Iterator it = vgE25n5N.ICM9sxe(NypfFTf3).iterator();
                            double d2 = 0.0d;
                            while (true) {
                                vga4y9f vga4y9fVar = (vga4y9f) it;
                                if (!vga4y9fVar.QVd7WzeM) {
                                    break;
                                }
                                int nextInt = vga4y9fVar.nextInt();
                                d2 += NypfFTf3[nextInt] * NypfFTf4[nextInt];
                            }
                            float UI_f7 = (float) d2;
                            float f8 = UI_f7 < TimelineKeyframeEngine.ezDzCv6 ? -1.0f : 1.0f;
                            float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(Math.abs(UI_f7), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                            if (j8bBm6Bc2 > 0.9995f) {
                                float[] fArr4 = new float[4];
                                for (int i5 = 0; i5 < 4; i5++) {
                                    fArr4[i5] = v9PYFr2V.wG8XtF(NypfFTf4[i5], f8, f5, (1.0f - f5) * NypfFTf3[i5]);
                                }
                                fArr3 = fArr4;
                            } else {
                                float sin = (float) Math.sin((float) Math.acos(j8bBm6Bc2));
                                float[] fArr5 = new float[4];
                                int i6 = 0;
                                for (int i7 = 4; i6 < i7; i7 = 4) {
                                    float[] fArr6 = fArr5;
                                    int Ads_i8 = i6;
                                    fArr6[Ads_i8] = x81uH1X.efpUr(NypfFTf4[i6] * f8, (float) Math.sin(f5 * r1), NypfFTf3[i6] * ((float) Math.sin((f6 - f5) * r1)), sin);
                                    i6 = Ads_i8 + 1;
                                    f6 = f6;
                                    fArr5 = fArr6;
                                }
                                fArr3 = fArr5;
                            }
                        } else {
                            int length2 = NypfFTf3.length;
                            float[] fArr7 = new float[length2];
                            for (int UI_i9 = 0; UI_i9 < length2; UI_i9++) {
                                fArr7[UI_i9] = (NypfFTf4[UI_i9] * f5) + ((1.0f - f5) * NypfFTf3[UI_i9]);
                            }
                            fArr3 = fArr7;
                        }
                        if (Ads_z) {
                        }
                        while (r8 < r1) {
                        }
                        return fArr3;
                    }
                    EffectDef_mkhcLAB.Je7HgT("interpolation ".concat(str));
                    throw null;
                }
                if (hashCode == 2555596) {
                    if (str.equals("STEP")) {
                        fArr3 = Arrays.copyOf(NypfFTf3, NypfFTf3.length);
                        if (Ads_z) {
                        }
                        while (r8 < r1) {
                        }
                        return fArr3;
                    }
                    EffectDef_mkhcLAB.Je7HgT("interpolation ".concat(str));
                    throw null;
                }
                if (hashCode == 1468432251 && str.equals("CUBICSPLINE")) {
                    int length3 = NypfFTf3.length;
                    float[] fArr8 = new float[length3];
                    int i10 = 0;
                    while (i10 < length3) {
                        float Ads_f9 = f5 * f5;
                        float f10 = Ads_f9 * f5;
                        float f11 = 3.0f * Ads_f9;
                        fArr8[i10] = ((f10 - Ads_f9) * f4 * ((float[]) arrayList.get(i2 * 3))[i10]) + ((((-2.0f) * f10) + f11) * NypfFTf4[i10]) + (((f10 - (2.0f * Ads_f9)) + f5) * f4 * ((float[]) arrayList.get((i4 * 3) + 2))[i10]) + ((((2.0f * f10) - f11) + 1.0f) * NypfFTf3[i10]);
                        i10++;
                        c = c;
                    }
                    fArr3 = fArr8;
                    if (Ads_z) {
                        for (double d3 : fArr3) {
                            d += d3 * d3;
                        }
                        float sqrt = (float) Math.sqrt((float) d);
                        if (sqrt <= 1.0E-12f) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return fArr2;
                        }
                        int length4 = fArr3.length;
                        for (int i11 = 0; i11 < length4; i11++) {
                            fArr3[i11] = fArr3[i11] / sqrt;
                        }
                    }
                    for (float f12 : fArr3) {
                        if (Math.abs(f12) > Float.MAX_VALUE) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return fArr2;
                        }
                    }
                    return fArr3;
                }
                EffectDef_mkhcLAB.Je7HgT("interpolation ".concat(str));
                throw null;
            }
            float[] NypfFTf5 = NypfFTf(fArr.length - 1, arrayList, equals);
            fArr3 = Arrays.copyOf(NypfFTf5, NypfFTf5.length);
        }
        fArr2 = null;
        if (Ads_z) {
        }
        while (r8 < r1) {
        }
        return fArr3;
    }

    public static float v1apS(float f, float f2, float f3, float f4, float f5) {
        float f6 = TimelineKeyframeEngine.ezDzCv6;
        if (f5 <= TimelineKeyframeEngine.ezDzCv6) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        float UI_f7 = 1.0f;
        if (f5 >= 1.0f) {
            return 1.0f;
        }
        float f8 = f * 3.0f;
        float Ads_f9 = ((f3 - f) * 3.0f) - f8;
        float f10 = (1.0f - f8) - Ads_f9;
        float f11 = f2 * 3.0f;
        float f12 = ((f4 - f2) * 3.0f) - f11;
        float f13 = (1.0f - f11) - f12;
        float f14 = f5;
        for (int i = 0; i < 8; i++) {
            float f15 = (((((f10 * f14) + Ads_f9) * f14) + f8) * f14) - f5;
            if (Math.abs(f15) < 1.0E-4f) {
                return ((((f13 * f14) + f12) * f14) + f11) * f14;
            }
            float f16 = (((2.0f * Ads_f9) + (f10 * 3.0f * f14)) * f14) + f8;
            if (Math.abs(f16) >= 1.0E-6f) {
                f14 -= f15 / f16;
            }
        }
        float f17 = f5;
        for (int i2 = 0; i2 < 20; i2++) {
            float f18 = ((((f10 * f17) + Ads_f9) * f17) + f8) * f17;
            if (Math.abs(f18 - f5) < 1.0E-4f) {
                return ((((f13 * f17) + f12) * f17) + f11) * f17;
            }
            if (f5 > f18) {
                f6 = f17;
            } else {
                UI_f7 = f17;
            }
            f17 = (f6 + UI_f7) / 2.0f;
        }
        return ((((f13 * f17) + f12) * f17) + f11) * f17;
    }

    public static Uri vm8bbaTX(Context context, File file) {
        context.getClass();
        dy9yG ezDzCv6 = FileProvider.ezDzCv6(0, context, "com.angkin.keyflow".concat(".fileprovider"));
        try {
            String canonicalPath = file.getCanonicalPath();
            Map.Entry entry = null;
            for (Map.Entry entry2 : ezDzCv6.whjgU.entrySet()) {
                String path = ((File) entry2.getValue()).getPath();
                String f6rOkeW = FileProvider.f6rOkeW(canonicalPath);
                String f6rOkeW2 = FileProvider.f6rOkeW(path);
                if (f6rOkeW.equals(f6rOkeW2) || f6rOkeW.startsWith(f6rOkeW2.concat("/"))) {
                    if (entry == null || path.length() > ((File) entry.getValue()).getPath().length()) {
                        entry = entry2;
                    }
                }
            }
            if (entry == null) {
                Analytics_hLre3N.wZgCypW(lwH0w.ETXmI("Failed to find configured root that contains ", canonicalPath));
                return null;
            }
            String path2 = ((File) entry.getValue()).getPath();
            Uri build = new Uri.Builder().scheme("content").authority(ezDzCv6.f6rOkeW).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build();
            build.getClass();
            return build;
        } catch (IOException unused) {
            MLInfer_w0AmcI.VqSO4Lt(file, "Failed to resolve canonical path for ");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static oxz33 vnhhF08tq(Context context, File file, String str, String str2) {
        FileInputStream fileInputStream;
        Uri uri;
        ContentResolver contentResolver;
        ContentValues contentValues;
        Uri contentUri;
        context.getClass();
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                contentResolver = context.getContentResolver();
                contentValues = new ContentValues();
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", str2);
                contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/Keyflow");
                contentValues.put("is_pending", (Integer) 1);
                contentUri = MediaStore.Downloads.getContentUri("external_primary");
                contentUri.getClass();
                uri = contentResolver.insert(contentUri, contentValues);
            } catch (Exception unused) {
            }
            if (uri != null) {
                OutputStream openOutputStream = contentResolver.openOutputStream(uri);
                if (openOutputStream == null) {
                    throw new IllegalStateException("Ads_no output stream for " + uri);
                }
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        EffectDef_wMIEmhTEE.IlzY9q(fileInputStream, openOutputStream);
                        fileInputStream.close();
                        openOutputStream.close();
                        contentValues.clear();
                        contentValues.put("is_pending", (Integer) 0);
                        contentResolver.update(uri, contentValues, null, null);
                        if (uri != null) {
                            file.delete();
                            return new oxz33(uri, v9PYFr2V.AAWjF6fH(Environment.DIRECTORY_DOWNLOADS, "/Keyflow"));
                        }
                    } finally {
                    }
                } finally {
                }
            }
            uri = null;
            if (uri != null) {
            }
        }
        try {
            File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS);
            if (externalFilesDir == null) {
                externalFilesDir = context.getFilesDir();
            }
            File file2 = new File(externalFilesDir, "Keyflow");
            file2.mkdirs();
            File file3 = new File(file2, str);
            fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                try {
                    EffectDef_wMIEmhTEE.IlzY9q(fileInputStream, fileOutputStream);
                    fileOutputStream.close();
                    fileInputStream.close();
                    file.delete();
                    return new oxz33(vm8bbaTX(context, file3), "Android/data/com.angkin.keyflow/…/Keyflow");
                } finally {
                }
            } finally {
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    public static int w1oFEcp8(long j, List list) {
        list.getClass();
        int i = -1;
        if (list.size() < 2) {
            return -1;
        }
        List pKfbhz1 = BVWVeKmIb.pKfbhz1(list, new hmdnWs(20));
        ListIterator listIterator = pKfbhz1.listIterator(pKfbhz1.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            if (((AXn6vn2N) listIterator.previous()).AAWjF6fH <= j) {
                i = listIterator.nextIndex();
                break;
            }
        }
        return EffectDef_p54LN8d.Nz1TwXGk(i, 0, pKfbhz1.size() - 2);
    }

    public static DepthMeshTextureRenderer wDcZsq() {
        DepthMeshTextureRenderer mxOrvpb7;
        synchronized (JDp16) {
            try {
                if (rDKpR1 == null) {
                    rDKpR1 = new DepthMeshTextureRenderer(9);
                }
                mxOrvpb7 = rDKpR1;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mxOrvpb7;
    }

    public static void wG8XtF(ib3rYY ib3ryy, Tx97RK8 tx97RK8, double[] dArr) {
        Object obj;
        double d;
        float f;
        tx97RK8.getClass();
        ArrayList arrayList = tx97RK8.whjgU;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Iterator it = ib3ryy.pCMOplmOO.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    if (((u6rhnCywH) obj).f6rOkeW.equals(arrayList.get(i))) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            u6rhnCywH u6rhncywh = (u6rhnCywH) obj;
            if (u6rhncywh == null || u6rhncywh.ezDzCv6 != Djsh1Uwy.FRONT) {
                d = 0.0d;
            } else {
                Map map = u6rhncywh.ADIKda;
                map.getClass();
                Float f2 = (Float) map.get("front");
                if (f2 != null) {
                    Float f3 = Math.abs(f2.floatValue()) <= Float.MAX_VALUE ? f2 : null;
                    if (f3 != null) {
                        f = f3.floatValue();
                        d = EffectDef_p54LN8d.j8bBm6Bc(f, -100.0f, 100.0f);
                    }
                }
                f = 50.0f;
                d = EffectDef_p54LN8d.j8bBm6Bc(f, -100.0f, 100.0f);
            }
            dArr[i] = d;
        }
    }

    public static float[] wZgCypW(float f, float f2, ixiNe ixine, int i) {
        if ((i & 4) != 0) {
            ixine = ixiNe.ADIKda;
        }
        return LyrUgTu(f, f2, ixine, null);
    }

    public static List yzolvGg(List list, jpJVk jpjvk) {
        list.getClass();
        jpjvk.getClass();
        List pKfbhz1 = BVWVeKmIb.pKfbhz1(list, new hmdnWs(19));
        int size = pKfbhz1.size() - 1;
        for (int i = 0; i < size; i++) {
            pKfbhz1 = ETXmI(pKfbhz1, i, jpjvk);
        }
        return pKfbhz1;
    }

    public void ADIKda(final Icon icon, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        d1j8kzvbl v1apS2;
        HZG6iE9 hZG6iE9;
        a9wpCYS.tGbU5au(2116504409);
        int i2 = (a9wpCYS.ADIKda(icon) ? 4 : 2) | i;
        final int i3 = 0;
        final int i4 = 1;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(icon) | a9wpCYS.HFMOOd6dn(context);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf2 == FIgRr.f6rOkeW) {
                NypfFTf2 = icon.loadDrawable(context);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            Drawable drawable = (Drawable) NypfFTf2;
            if (drawable == null) {
                v1apS2 = a9wpCYS.v1apS();
                if (v1apS2 != null) {
                    hZG6iE9 = new HZG6iE9(this, icon, i, i3) { // from class: qCkOhLd
                        public final /* synthetic */ DepthMeshTextureRenderer AAWjF6fH;
                        public final /* synthetic */ int ADIKda;
                        public final /* synthetic */ Icon QVd7WzeM;

                        {
                            this.ADIKda = i3;
                            this.AAWjF6fH = this;
                        }

                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = this.ADIKda;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            Icon icon2 = this.QVd7WzeM;
                            DepthMeshTextureRenderer mxOrvpb7 = this.AAWjF6fH;
                            PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case 0:
                                    mxOrvpb7.ADIKda(icon2, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(49));
                                    break;
                                default:
                                    mxOrvpb7.ADIKda(icon2, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(49));
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    v1apS2.ul9uLJUM = hZG6iE9;
                }
                return;
            }
            pCMOplmOO(drawable, a9wpCYS, 48);
        } else {
            a9wpCYS.VIhQS3();
        }
        v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            hZG6iE9 = new HZG6iE9(this, icon, i, i4) { // from class: qCkOhLd
                public final /* synthetic */ DepthMeshTextureRenderer AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ Icon QVd7WzeM;

                {
                    this.ADIKda = i4;
                    this.AAWjF6fH = this;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    int i5 = this.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    Icon icon2 = this.QVd7WzeM;
                    DepthMeshTextureRenderer mxOrvpb7 = this.AAWjF6fH;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                    ((Integer) obj2).getClass();
                    switch (i5) {
                        case 0:
                            mxOrvpb7.ADIKda(icon2, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(49));
                            break;
                        default:
                            mxOrvpb7.ADIKda(icon2, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(49));
                            break;
                    }
                    return rHta768t;
                }
            };
            v1apS2.ul9uLJUM = hZG6iE9;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|7|(1:(2:10|11)(2:29|30))(3:31|32|(1:34))|12|13|(6:15|(1:17)|18|(1:20)|21|(2:23|24))(1:27)|26))|38|6|7|(0)(0)|12|13|(0)(0)|26|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0085, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
    
        throw r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0043, code lost:
    
        r11 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Enum CaRhJh1(Activity activity, ZoQjxgQI zoQjxgQI) {
        aL8qZO6w al8qzo6w;
        int i;
        P6ztgKCP p6ztgKCP;
        P6ztgKCP p6ztgKCP2 = P6ztgKCP.QVd7WzeM;
        if (zoQjxgQI instanceof aL8qZO6w) {
            al8qzo6w = (aL8qZO6w) zoQjxgQI;
            int i2 = al8qzo6w.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                al8qzo6w.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = al8qzo6w.AAWjF6fH;
                cHVQD chvqd = cHVQD.ADIKda;
                i = al8qzo6w.ETXmI;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    al8qzo6w.ADIKda = activity;
                    al8qzo6w.ETXmI = 1;
                    obj = rGxYDgGQl(activity, al8qzo6w);
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    activity = al8qzo6w.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                p6ztgKCP = (P6ztgKCP) obj;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (p6ztgKCP != p6ztgKCP2) {
                    if (elapsedRealtime - nxY6Wnl > 1800000) {
                        DeqBrqJkz = 0;
                    }
                    long[] jArr = BeCsUfuE;
                    int i3 = DeqBrqJkz;
                    if (i3 > 3) {
                        i3 = 3;
                    }
                    nxY6Wnl = elapsedRealtime + jArr[i3];
                    DeqBrqJkz++;
                    if (DeqBrqJkz >= 2) {
                        n5w0Vs4q n5w0vs4q = n5w0Vs4q.f6rOkeW;
                        Context applicationContext = activity.getApplicationContext();
                        applicationContext.getClass();
                        n5w0vs4q.whjgU(applicationContext);
                        return P6ztgKCP.ETXmI;
                    }
                } else {
                    DeqBrqJkz = 0;
                    nxY6Wnl = 0L;
                }
                return p6ztgKCP;
            }
        }
        al8qzo6w = new aL8qZO6w(this, zoQjxgQI);
        Object obj2 = al8qzo6w.AAWjF6fH;
        cHVQD chvqd2 = cHVQD.ADIKda;
        i = al8qzo6w.ETXmI;
        if (i != 0) {
        }
        p6ztgKCP = (P6ztgKCP) obj2;
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (p6ztgKCP != p6ztgKCP2) {
        }
        return p6ztgKCP;
    }

    public void HFMOOd6dn(final String str, final HZG6iE9 hZG6iE9, final boolean Ads_z, final boolean z2, final sQ1y4Win sq1y4win, final fz3a4 fz3a4Var, final boolean z3, final HZG6iE9 hZG6iE92, final HZG6iE9 hZG6iE93, final HZG6iE9 hZG6iE94, final g1HAniyh g1haniyh, zFzmRRpJ zfzmrrpj, final PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        boolean Ads_z4;
        boolean z5;
        fz3a4 fz3a4Var2;
        final zFzmRRpJ zfzmrrpj2;
        zFzmRRpJ avma1e;
        int i3;
        String str2;
        PoseTrack_I5TUgJER ABtCvv2;
        a9wpCYS.tGbU5au(-1732281618);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(hZG6iE9) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            Ads_z4 = Ads_z;
            i2 |= a9wpCYS.pCMOplmOO(Ads_z4) ? 256 : Token.CATCH;
        } else {
            Ads_z4 = Ads_z;
        }
        if ((i & 3072) == 0) {
            z5 = z2;
            i2 |= a9wpCYS.pCMOplmOO(z5) ? 2048 : 1024;
        } else {
            z5 = z2;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(sq1y4win) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            fz3a4Var2 = fz3a4Var;
            i2 |= a9wpCYS.HFMOOd6dn(fz3a4Var2) ? 131072 : 65536;
        } else {
            fz3a4Var2 = fz3a4Var;
        }
        if ((i & 1572864) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(z3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= a9wpCYS.ADIKda(hZG6iE92) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= a9wpCYS.ADIKda(hZG6iE93) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= a9wpCYS.ADIKda(null) ? 536870912 : 268435456;
        }
        int i4 = 14155776 | (a9wpCYS.ADIKda(null) ? 4 : 2) | (a9wpCYS.ADIKda(null) ? 32 : 16) | (a9wpCYS.ADIKda(null) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(hZG6iE94) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(g1haniyh) ? 16384 : 8192) | Parser.ARGC_LIMIT;
        if (a9wpCYS.EdgpIq(i2 & 1, ((i2 & 306783379) == 306783378 && (i4 & 4793491) == 4793490) ? false : true)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                avma1e = new Avma1e(16.0f, 16.0f, 16.0f, 16.0f);
                i3 = i4 & (-458753);
            } else {
                a9wpCYS.VIhQS3();
                i3 = i4 & (-458753);
                avma1e = zfzmrrpj;
            }
            a9wpCYS.qLct9R1Ik();
            boolean z6 = ((i2 & 14) == 4) | ((i2 & 57344) == 16384);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (z6 || NypfFTf2 == FIgRr.f6rOkeW) {
                NypfFTf2 = sq1y4win.f6rOkeW(new Zmx3Uz2p(str));
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            String str3 = ((sLCBS) NypfFTf2).f6rOkeW.AAWjF6fH;
            Yri8mjhjx yri8mjhjx = new Yri8mjhjx();
            if (hZG6iE92 == null) {
                a9wpCYS.rinpGNjq6(1927058812);
                a9wpCYS.VqSO4Lt(false);
                str2 = str3;
                ABtCvv2 = null;
            } else {
                a9wpCYS.rinpGNjq6(1927058813);
                str2 = str3;
                ABtCvv2 = EffectDef_ahYTF0COw.ABtCvv(-1459717586, new PoseTrack_ADRHX(2, hZG6iE92), a9wpCYS);
                a9wpCYS.VqSO4Lt(false);
            }
            int i5 = i2 >> 9;
            int i6 = i3 << 21;
            zFzmRRpJ zfzmrrpj3 = avma1e;
            UI_s6jImW7A.whjgU(str2, hZG6iE9, yri8mjhjx, ABtCvv2, hZG6iE93, hZG6iE94, z5, Ads_z4, z3, fz3a4Var2, zfzmrrpj3, g1haniyh, i5TUgJER, a9wpCYS, ((i2 << 3) & 896) | 6 | (i5 & 458752) | (i5 & 3670016) | (i6 & 29360128) | (i6 & 234881024) | (i6 & 1879048192), (i5 & 7168) | (i2 & 896) | ((i3 >> 9) & 14) | ((i2 >> 6) & Token.DOT) | ((i2 >> 3) & 57344) | ((i3 << 6) & 3670016) | 12582912);
            zfzmrrpj2 = zfzmrrpj3;
        } else {
            a9wpCYS.VIhQS3();
            zfzmrrpj2 = zfzmrrpj;
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new HZG6iE9() { // from class: fIbdHDjem
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                    DepthMeshTextureRenderer.this.HFMOOd6dn(str, hZG6iE9, Ads_z, z2, sq1y4win, fz3a4Var, z3, hZG6iE92, hZG6iE93, hZG6iE94, g1haniyh, zfzmrrpj2, i5TUgJER, (PoseTrack_A9wpCYS) obj, YjE2wtb22);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public Enum QsFrG(Activity activity, ZWc4x5xRO zWc4x5xRO) {
        if (DeqBrqJkz < 2 || SystemClock.elapsedRealtime() - nxY6Wnl > 1800000) {
            return CaRhJh1(activity, zWc4x5xRO);
        }
        nxY6Wnl = SystemClock.elapsedRealtime();
        n5w0Vs4q n5w0vs4q = n5w0Vs4q.f6rOkeW;
        Context applicationContext = activity.getApplicationContext();
        applicationContext.getClass();
        n5w0vs4q.whjgU(applicationContext);
        return P6ztgKCP.ETXmI;
    }

    @Override // defpackage.MQJI7Wx
    public boolean UgSSdblux(Object obj, Object obj2) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public File efpUr(int i, Context context, String str) {
        DataModel_QTFpCLH qTFpCLH;
        File file;
        synchronized (this) {
            if (EdgpIq) {
                file = ABtCvv;
            } else {
                EdgpIq = true;
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    String str2 = "v1-" + (Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode) + "-" + packageInfo.lastUpdateTime + "-256";
                    File file2 = new File(context.getCacheDir(), "fx-thumbs");
                    File[] listFiles = file2.listFiles();
                    if (listFiles != null) {
                        for (File file3 : listFiles) {
                            if (!EffectDef_kpF3wsvz.efpUr(file3.getName(), str2)) {
                                GQ54eJClC.Jtx7w0m(file3);
                            }
                        }
                    }
                    File file4 = new File(file2, str2);
                    file4.mkdirs();
                    qTFpCLH = file4;
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                boolean Ads_z = qTFpCLH instanceof DataModel_QTFpCLH;
                Object obj = qTFpCLH;
                if (Ads_z) {
                    obj = null;
                }
                file = (File) obj;
                ABtCvv = file;
            }
        }
        if (file == null) {
            return null;
        }
        return new File(file, v9PYFr2V.ETXmI(nxY6Wnl(str), Integer.toHexString(i), ".kft"));
    }

    @Override // defpackage.l3RCqHWn
    public Object ezDzCv6(t1 t1Var) {
        Object ADIKda = t1Var.ADIKda(new oOwmwT(pw0CC5f.class, Executor.class));
        ADIKda.getClass();
        return new ypHWXh((Executor) ADIKda);
    }

    @Override // defpackage.djjszFd
    public /* bridge */ /* synthetic */ Object f6rOkeW() {
        return NypfFTf;
    }

    @Override // defpackage.djjszFd
    public Object l844Z(FileInputStream fileInputStream) {
        try {
            BIDjF bIDjF = BIDjF.ul9uLJUM;
            String str = new String(EffectDef_wMIEmhTEE.hRCPsn(fileInputStream), ePEtAg9.f6rOkeW);
            bIDjF.getClass();
            return (vIVJbt2) bIDjF.f6rOkeW(vIVJbt2.Companion.serializer(), str);
        } catch (Exception e) {
            throw new PNYoZZd("Cannot parse session configs", e);
        }
    }

    public void pCMOplmOO(Drawable drawable, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(257732500);
        int i2 = (a9wpCYS.ADIKda(drawable) ? 4 : 2) | i;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            xxxBs8 wZgCypW2 = K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, BD4Lg7.l844Z);
            boolean ADIKda = a9wpCYS.ADIKda(drawable);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf2 == FIgRr.f6rOkeW) {
                NypfFTf2 = new PoseTrack_XWtVkYo(29, drawable);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.f6rOkeW(wZgCypW2, (dLG4I) NypfFTf2), a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_aKkBB3WU(this, drawable, i, 19);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object rDKpR1(Context context, ZoQjxgQI zoQjxgQI) {
        woQdFyHZX woqdfyhzx;
        int i;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        if (zoQjxgQI instanceof woQdFyHZX) {
            woqdfyhzx = (woQdFyHZX) zoQjxgQI;
            int i2 = woqdfyhzx.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                woqdfyhzx.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = woqdfyhzx.ADIKda;
                cHVQD chvqd = cHVQD.ADIKda;
                i = woqdfyhzx.QVd7WzeM;
                Skjdi skjdi = null;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (HyZdy) {
                        return rHta768t;
                    }
                    xjVcQuiZZ xjvcquizz = new xjVcQuiZZ(context, skjdi, 5);
                    woqdfyhzx.QVd7WzeM = 1;
                    if (UI_s6jImW7A.O6GpiiET(10000L, xjvcquizz, woqdfyhzx) == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                HyZdy = true;
                return rHta768t;
            }
        }
        woqdfyhzx = new woQdFyHZX(this, zoQjxgQI);
        Object obj2 = woqdfyhzx.ADIKda;
        cHVQD chvqd2 = cHVQD.ADIKda;
        i = woqdfyhzx.QVd7WzeM;
        Skjdi skjdi2 = null;
        if (i != 0) {
        }
        HyZdy = true;
        return rHta768t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (r11 != r8) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0058, code lost:
    
        if (r11 == r8) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object rGxYDgGQl(Activity activity, ZoQjxgQI zoQjxgQI) {
        lDupWm0el ldupwm0el;
        Object obj;
        int i;
        Activity activity2;
        if (zoQjxgQI instanceof lDupWm0el) {
            ldupwm0el = (lDupWm0el) zoQjxgQI;
            int i2 = ldupwm0el.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ldupwm0el.ETXmI = i2 - Integer.MIN_VALUE;
                obj = ldupwm0el.AAWjF6fH;
                i = ldupwm0el.ETXmI;
                P6ztgKCP p6ztgKCP = P6ztgKCP.QVd7WzeM;
                Skjdi skjdi = null;
                Object obj2 = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Graphics_yhKfRoIU yhkfroiu = Graphics_yhKfRoIU.AAWjF6fH;
                    ldupwm0el.ADIKda = activity;
                    ldupwm0el.ETXmI = 1;
                    obj = yhkfroiu.EdgpIq(activity, ldupwm0el);
                } else if (i == 1) {
                    activity = ldupwm0el.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                return obj;
                            }
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        activity2 = ldupwm0el.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        so soVar = (so) obj;
                        if (soVar == null) {
                            return p6ztgKCP;
                        }
                        ldupwm0el.ADIKda = null;
                        ldupwm0el.ETXmI = 4;
                        NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                        Object K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(K7AczM5.f6rOkeW, new Graphics_cGuGna(soVar, activity2, skjdi, 11), ldupwm0el);
                        return K54fJgGL == obj2 ? obj2 : K54fJgGL;
                    }
                    activity2 = ldupwm0el.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    WorkMgr_EZX81a eZX81a = new WorkMgr_EZX81a(activity2, skjdi, 17);
                    ldupwm0el.ADIKda = activity2;
                    ldupwm0el.ETXmI = 3;
                    obj = UI_s6jImW7A.O6GpiiET(20000L, eZX81a, ldupwm0el);
                }
                if (((Boolean) obj).booleanValue()) {
                    return p6ztgKCP;
                }
                Context applicationContext = activity.getApplicationContext();
                applicationContext.getClass();
                ldupwm0el.ADIKda = activity;
                ldupwm0el.ETXmI = 2;
                if (rDKpR1(applicationContext, ldupwm0el) != obj2) {
                    activity2 = activity;
                    WorkMgr_EZX81a eZX81a2 = new WorkMgr_EZX81a(activity2, skjdi, 17);
                    ldupwm0el.ADIKda = activity2;
                    ldupwm0el.ETXmI = 3;
                    obj = UI_s6jImW7A.O6GpiiET(20000L, eZX81a2, ldupwm0el);
                }
            }
        }
        ldupwm0el = new lDupWm0el(this, zoQjxgQI);
        obj = ldupwm0el.AAWjF6fH;
        i = ldupwm0el.ETXmI;
        P6ztgKCP p6ztgKCP2 = P6ztgKCP.QVd7WzeM;
        Skjdi skjdi2 = null;
        Object obj22 = cHVQD.ADIKda;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    public String toString() {
        switch (this.ADIKda) {
            case 14:
                return "NeverEqualPolicy";
            case 25:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ul9uLJUM(final boolean Ads_z, final boolean z2, final fz3a4 fz3a4Var, xxxBs8 xxxbs8, final g1HAniyh g1haniyh, final QSmcwHoKz qSmcwHoKz, float f, float f2, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        xxxBs8 xxxbs82;
        int i3;
        float f3;
        float f4;
        final xxxBs8 xxxbs83;
        final float f5;
        final float f6;
        d1j8kzvbl v1apS2;
        float UI_f7;
        int i4;
        float f8;
        float Ads_f9;
        L3RpaCgi l3RpaCgi;
        de0C1i nxY6Wnl2;
        de0C1i nxY6Wnl3;
        int i5;
        int i6;
        a9wpCYS.tGbU5au(1035477640);
        int i7 = (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | i | (a9wpCYS.pCMOplmOO(z2) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(fz3a4Var) ? 256 : Token.CATCH);
        int Ads_i8 = i2 & 8;
        if (Ads_i8 != 0) {
            i7 |= 3072;
        } else if ((i & 3072) == 0) {
            xxxbs82 = xxxbs8;
            i7 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 2048 : 1024;
            i3 = i7 | (!a9wpCYS.HFMOOd6dn(g1haniyh) ? 16384 : 8192) | (!a9wpCYS.HFMOOd6dn(qSmcwHoKz) ? 131072 : Parser.ARGC_LIMIT);
            if ((1572864 & i) != 0) {
                if ((i2 & 64) == 0) {
                    f3 = f;
                    if (a9wpCYS.ul9uLJUM(f3)) {
                        i6 = 1048576;
                        i3 |= i6;
                    }
                } else {
                    f3 = f;
                }
                i6 = 524288;
                i3 |= i6;
            } else {
                f3 = f;
            }
            if ((12582912 & i) != 0) {
                if ((i2 & Token.CATCH) == 0) {
                    f4 = f2;
                    if (a9wpCYS.ul9uLJUM(f4)) {
                        i5 = 8388608;
                        i3 |= i5;
                    }
                } else {
                    f4 = f2;
                }
                i5 = 4194304;
                i3 |= i5;
            } else {
                f4 = f2;
            }
            if (a9wpCYS.EdgpIq(i3 & 1, (38347923 & i3) == 38347922)) {
                a9wpCYS.VIhQS3();
                xxxbs83 = xxxbs82;
                f5 = f3;
                f6 = f4;
            } else {
                a9wpCYS.nRQYckxJL();
                if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                    xxxBs8 xxxbs84 = Ads_i8 != 0 ? Ag92vGOx1.f6rOkeW : xxxbs82;
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                        UI_f7 = 2.0f;
                    } else {
                        UI_f7 = f3;
                    }
                    if ((i2 & Token.CATCH) != 0) {
                        xxxBs8 xxxbs85 = xxxbs84;
                        i4 = i3 & (-29360129);
                        xxxbs83 = xxxbs85;
                        f8 = UI_f7;
                        f4 = 1.0f;
                    } else {
                        xxxBs8 xxxbs86 = xxxbs84;
                        i4 = i3;
                        xxxbs83 = xxxbs86;
                        f8 = UI_f7;
                    }
                } else {
                    a9wpCYS.VIhQS3();
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                    }
                    if ((i2 & Token.CATCH) != 0) {
                        i3 &= -29360129;
                    }
                    i4 = i3;
                    xxxbs83 = xxxbs82;
                    f8 = f3;
                }
                a9wpCYS.qLct9R1Ik();
                boolean booleanValue = ((Boolean) EffectDef_merbN6e.LjzdkTaiR(fz3a4Var, a9wpCYS, (i4 >> 6) & 14).getValue()).booleanValue();
                long j = !Ads_z ? g1haniyh.LyrUgTu : z2 ? g1haniyh.wZgCypW : booleanValue ? g1haniyh.ETXmI : g1haniyh.yzolvGg;
                L3RpaCgi l3RpaCgi2 = L3RpaCgi.ETXmI;
                xrwK4I BeCsUfuE2 = EffectDef_t4.BeCsUfuE(l3RpaCgi2, a9wpCYS);
                if (Ads_z) {
                    a9wpCYS.rinpGNjq6(-1674507999);
                    l3RpaCgi = l3RpaCgi2;
                    Ads_f9 = f4;
                    nxY6Wnl2 = fEI4tqi.f6rOkeW(j, BeCsUfuE2, null, a9wpCYS, 0, 12);
                    a9wpCYS.VqSO4Lt(false);
                } else {
                    Ads_f9 = f4;
                    l3RpaCgi = l3RpaCgi2;
                    a9wpCYS.rinpGNjq6(-1674427244);
                    nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(new FLGa5(j), a9wpCYS);
                    a9wpCYS.VqSO4Lt(false);
                }
                xrwK4I BeCsUfuE3 = EffectDef_t4.BeCsUfuE(L3RpaCgi.AAWjF6fH, a9wpCYS);
                if (Ads_z) {
                    a9wpCYS.rinpGNjq6(-1674245832);
                    nxY6Wnl3 = eg233.f6rOkeW(booleanValue ? f8 : Ads_f9, BeCsUfuE3, null, a9wpCYS, 12);
                    a9wpCYS.VqSO4Lt(false);
                } else {
                    a9wpCYS.rinpGNjq6(-1674063769);
                    nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(new zoc2E(Ads_f9), a9wpCYS);
                    a9wpCYS.VqSO4Lt(false);
                }
                bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(EffectDef_mkhcLAB.f6rOkeW(((FLGa5) nxY6Wnl2.getValue()).f6rOkeW, ((zoc2E) nxY6Wnl3.getValue()).ADIKda), a9wpCYS);
                de0C1i f6rOkeW = fEI4tqi.f6rOkeW(!Ads_z ? g1haniyh.HFMOOd6dn : z2 ? g1haniyh.pCMOplmOO : booleanValue ? g1haniyh.l844Z : g1haniyh.UgSSdblux, EffectDef_t4.BeCsUfuE(l3RpaCgi, a9wpCYS), null, a9wpCYS, 0, 12);
                PNx7Pcb6 pNx7Pcb6 = (PNx7Pcb6) nxY6Wnl4.getValue();
                wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.whjgU(xxxbs83.l844Z(new BorderModifierNodeElement(pNx7Pcb6.f6rOkeW, pNx7Pcb6.whjgU, qSmcwHoKz)), new Graphics_HFC7p(qSmcwHoKz, 17, new F4tsXcutf(new J6GPqv(0, 4, de0C1i.class, f6rOkeW, ES6Iterator.VALUE_PROPERTY, "getValue()Ljava/lang/Object;")))), a9wpCYS, 0);
                f6 = Ads_f9;
                f5 = f8;
            }
            v1apS2 = a9wpCYS.v1apS();
            if (v1apS2 == null) {
                v1apS2.ul9uLJUM = new HZG6iE9() { // from class: kVlZFvH
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        DepthMeshTextureRenderer.this.ul9uLJUM(Ads_z, z2, fz3a4Var, xxxbs83, g1haniyh, qSmcwHoKz, f5, f6, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), i2);
                        return RHta768t.f6rOkeW;
                    }
                };
                return;
            }
            return;
        }
        xxxbs82 = xxxbs8;
        i3 = i7 | (!a9wpCYS.HFMOOd6dn(g1haniyh) ? 16384 : 8192) | (!a9wpCYS.HFMOOd6dn(qSmcwHoKz) ? 131072 : Parser.ARGC_LIMIT);
        if ((1572864 & i) != 0) {
        }
        if ((12582912 & i) != 0) {
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (38347923 & i3) == 38347922)) {
        }
        v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 == null) {
        }
    }

    @Override // defpackage.djjszFd
    public void whjgU(Object obj, thljBJY thljbjy) {
        thljbjy.ADIKda.write(T2AXuk0.IexGxNR(BIDjF.ul9uLJUM.whjgU(vIVJbt2.Companion.serializer(), (vIVJbt2) obj)));
    }
}
