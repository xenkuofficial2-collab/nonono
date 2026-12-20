package defpackage;

import android.app.Activity;
import android.os.Build;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.Ads_io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_RG1xsfDXV {
    public static long ezDzCv6 = 30000;
    public static PKZt48 f6rOkeW = null;
    public static volatile boolean l844Z = true;
    public static int ul9uLJUM = 3;
    public static long whjgU = 3000;

    public static void AAWjF6fH(rE0U8N re0u8n, eCWVYlLI ecwvylli) {
        rE0U8N.UgSSdblux(re0u8n, "bindFramebuffer", new int[]{ecwvylli.f6rOkeW}, null, 4);
        rE0U8N.UgSSdblux(re0u8n, "viewport", new int[]{0, 0, ecwvylli.ul9uLJUM, ecwvylli.l844Z}, null, 4);
        rE0U8N.UgSSdblux(re0u8n, "disable", new int[]{3089}, null, 4);
        rE0U8N.UgSSdblux(re0u8n, "colorMask", new int[]{1, 1, 1, 1}, null, 4);
    }

    public static Object ADIKda(w42 w42Var) {
        GLRender_Nah0nt.qLct9R1Ik("Must not be called on the main application thread");
        Looper myLooper = Looper.myLooper();
        if (myLooper != null && Objects.equals(myLooper.getThread().getName(), "GoogleApiHandler")) {
            Analytics_xd5R7wH.UgSSdblux("Must not be called on GoogleApiHandler thread.");
            return null;
        }
        GLRender_Nah0nt.rGxYDgGQl(w42Var, "Task must not be null");
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        GLRender_Nah0nt.rGxYDgGQl(timeUnit, "TimeUnit must not be null");
        if (w42Var.ADIKda()) {
            return u7AVZt5(w42Var);
        }
        UI_ld9AgrP2i ld9agrp2i = new UI_ld9AgrP2i(19);
        Executor executor = nOrPDso.whjgU;
        w42Var.ul9uLJUM(executor, ld9agrp2i);
        w42Var.ezDzCv6(executor, ld9agrp2i);
        w42Var.f6rOkeW(executor, ld9agrp2i);
        if (((CountDownLatch) ld9agrp2i.AAWjF6fH).await(10000L, timeUnit)) {
            return u7AVZt5(w42Var);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static void ETXmI(rE0U8N re0u8n, float[] fArr) {
        rE0U8N.UgSSdblux(re0u8n, "depthMask", new int[]{1}, null, 4);
        rE0U8N.UgSSdblux(re0u8n, "clearColor", null, fArr, 2);
        rE0U8N.UgSSdblux(re0u8n, "clearDepth", null, new float[]{1.0f}, 2);
        rE0U8N.UgSSdblux(re0u8n, "clear", new int[]{16640}, null, 4);
    }

    public static final LinkedHashMap HFMOOd6dn(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        float floatValue = ((Number) bcoboemnl2.getValue()).floatValue() * Math.min(Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (((gGXc3OEx) bcoboemnl.getValue()).f6rOkeW >> 32)), Float.intBitsToFloat(i2) / Float.intBitsToFloat((int) (((gGXc3OEx) bcoboemnl.getValue()).f6rOkeW & 4294967295L)));
        float intBitsToFloat = Float.intBitsToFloat(i) / 2.0f;
        float intBitsToFloat2 = Float.intBitsToFloat(i2) / 2.0f;
        long pCMOplmOO = GXIrryl0.pCMOplmOO((Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), ((GXIrryl0) bcoboemnl3.getValue()).f6rOkeW);
        Map whjgU2 = ((xfWIbhK) bcoboemnl4.getValue()).whjgU(((KOgPpo) bcoboemnl5.getValue()).ETXmI());
        LinkedHashMap linkedHashMap = new LinkedHashMap(P70L5.ABtCvv(whjgU2.size()));
        for (Map.Entry entry : whjgU2.entrySet()) {
            linkedHashMap.put(entry.getKey(), new GXIrryl0(GXIrryl0.pCMOplmOO(GXIrryl0.ADIKda(((GXIrryl0) entry.getValue()).f6rOkeW, floatValue), pCMOplmOO)));
        }
        return linkedHashMap;
    }

    public static long JDp16(String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        } catch (ParseException unused) {
            if ("0".equals(str) || "-1".equals(str)) {
                v0.f6rOkeW("Unable to parse dateStr: %s, falling back to 0", str);
                return 0L;
            }
            v0.whjgU("Unable to parse dateStr: %s, falling back to 0", str);
            return 0L;
        }
    }

    public static final k9aSAXlAz K9OlLG(k9aSAXlAz k9asaxlaz, bf7HG bf7hg) {
        lgwbZ1J lgwbz1j = k9asaxlaz.f6rOkeW;
        IqrNW8 iqrNW8 = czhh4bVho.ul9uLJUM;
        IqrNW8 iqrNW82 = lgwbz1j.f6rOkeW;
        if (iqrNW82.equals(pqoaRkngP.f6rOkeW)) {
            iqrNW82 = czhh4bVho.ul9uLJUM;
        }
        IqrNW8 iqrNW83 = iqrNW82;
        long j = lgwbz1j.whjgU;
        w7oyHK[] w7oyhkArr = zqRE0.whjgU;
        if ((j & 1095216660480L) == 0) {
            j = czhh4bVho.f6rOkeW;
        }
        long j2 = j;
        ZSYDwg6 zSYDwg6 = lgwbz1j.ezDzCv6;
        if (zSYDwg6 == null) {
            zSYDwg6 = ZSYDwg6.yzolvGg;
        }
        ZSYDwg6 zSYDwg62 = zSYDwg6;
        guTeYB guteyb = lgwbz1j.ul9uLJUM;
        guTeYB guteyb2 = new guTeYB(guteyb != null ? guteyb.f6rOkeW : 0);
        WBBd5wyS wBBd5wyS = lgwbz1j.l844Z;
        WBBd5wyS wBBd5wyS2 = new WBBd5wyS(wBBd5wyS != null ? wBBd5wyS.f6rOkeW : 65535);
        lCFmWy0v lcfmwy0v = lgwbz1j.UgSSdblux;
        if (lcfmwy0v == null) {
            lcfmwy0v = lCFmWy0v.ADIKda;
        }
        lCFmWy0v lcfmwy0v2 = lcfmwy0v;
        String str = lgwbz1j.HFMOOd6dn;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j3 = lgwbz1j.pCMOplmOO;
        if ((j3 & 1095216660480L) == 0) {
            j3 = czhh4bVho.whjgU;
        }
        long j4 = j3;
        eCyatNGFH ecyatngfh = lgwbz1j.ADIKda;
        eCyatNGFH ecyatngfh2 = new eCyatNGFH(ecyatngfh != null ? ecyatngfh.f6rOkeW : TimelineKeyframeEngine.ezDzCv6);
        ecOudK ecoudk = lgwbz1j.AAWjF6fH;
        if (ecoudk == null) {
            ecoudk = ecOudK.ezDzCv6;
        }
        ecOudK ecoudk2 = ecoudk;
        A92Mc a92Mc = lgwbz1j.QVd7WzeM;
        if (a92Mc == null) {
            A92Mc a92Mc2 = A92Mc.QVd7WzeM;
            a92Mc = TQCDR.f6rOkeW.qLct9R1Ik();
        }
        A92Mc a92Mc3 = a92Mc;
        long j5 = lgwbz1j.ETXmI;
        if (j5 == 16) {
            j5 = czhh4bVho.ezDzCv6;
        }
        long j6 = j5;
        YTBtfvRE4 yTBtfvRE4 = lgwbz1j.yzolvGg;
        if (yTBtfvRE4 == null) {
            yTBtfvRE4 = YTBtfvRE4.whjgU;
        }
        YTBtfvRE4 yTBtfvRE42 = yTBtfvRE4;
        PjpjxCns pjpjxCns = lgwbz1j.LyrUgTu;
        if (pjpjxCns == null) {
            pjpjxCns = PjpjxCns.ul9uLJUM;
        }
        PjpjxCns pjpjxCns2 = pjpjxCns;
        o66ujbA o66ujba = lgwbz1j.wZgCypW;
        AE05qdu aE05qdu = lgwbz1j.K9OlLG;
        if (aE05qdu == null) {
            aE05qdu = ytMFren3v.f6rOkeW;
        }
        lgwbZ1J lgwbz1j2 = new lgwbZ1J(iqrNW83, j2, zSYDwg62, guteyb2, wBBd5wyS2, lcfmwy0v2, str2, j4, ecyatngfh2, ecoudk2, a92Mc3, j6, yTBtfvRE42, pjpjxCns2, o66ujba, aE05qdu);
        DkCIqBJM dkCIqBJM = k9asaxlaz.whjgU;
        int i = MTsqIWu.whjgU;
        int i2 = dkCIqBJM.f6rOkeW;
        int i3 = 5;
        if (i2 == Integer.MIN_VALUE) {
            i2 = 5;
        }
        int i4 = dkCIqBJM.whjgU;
        if (i4 == 3) {
            int ordinal = bf7hg.ordinal();
            if (ordinal == 0) {
                i3 = 4;
            } else if (ordinal != 1) {
                Analytics_hLre3N.ADIKda();
                return null;
            }
        } else if (i4 == Integer.MIN_VALUE) {
            int ordinal2 = bf7hg.ordinal();
            if (ordinal2 == 0) {
                i3 = 1;
            } else {
                if (ordinal2 != 1) {
                    Analytics_hLre3N.ADIKda();
                    return null;
                }
                i3 = 2;
            }
        } else {
            i3 = i4;
        }
        long j7 = dkCIqBJM.ezDzCv6;
        if ((j7 & 1095216660480L) == 0) {
            j7 = MTsqIWu.f6rOkeW;
        }
        pouJZwH poujzwh = dkCIqBJM.ul9uLJUM;
        if (poujzwh == null) {
            poujzwh = pouJZwH.ezDzCv6;
        }
        BWQl4C bWQl4C = dkCIqBJM.l844Z;
        ldNGI9Q ldngi9q = dkCIqBJM.UgSSdblux;
        int i5 = dkCIqBJM.HFMOOd6dn;
        if (i5 == 0) {
            i5 = I2KkVdF.whjgU;
        }
        int i6 = dkCIqBJM.pCMOplmOO;
        if (i6 == Integer.MIN_VALUE) {
            i6 = 1;
        }
        IKoo6KNxJ iKoo6KNxJ = dkCIqBJM.ADIKda;
        if (iKoo6KNxJ == null) {
            iKoo6KNxJ = IKoo6KNxJ.ezDzCv6;
        }
        return new k9aSAXlAz(lgwbz1j2, new DkCIqBJM(i2, i3, j7, poujzwh, bWQl4C, ldngi9q, i5, i6, iKoo6KNxJ), k9asaxlaz.ezDzCv6);
    }

    public static final boolean LjzdkTaiR(WcEWMG wcEWMG, String str, String str2) {
        z55NQeg whjgU2 = wcEWMG.ezDzCv6.whjgU(str, str2);
        return whjgU2 != null && whjgU2.ezDzCv6();
    }

    public static w42 LyrUgTu(Exception exc) {
        w42 w42Var = new w42();
        w42Var.LyrUgTu(exc);
        return w42Var;
    }

    public static w42 O6GpiiET(List list) {
        if (list == null || list.isEmpty()) {
            return wZgCypW(null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((w42) it.next()) == null) {
                Analytics_hLre3N.HFMOOd6dn("null tasks are not accepted");
                return null;
            }
        }
        w42 w42Var = new w42();
        i2pLB i2plb = new i2pLB(list.size(), w42Var);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            w42 w42Var2 = (w42) it2.next();
            YX9p0MOML yX9p0MOML = nOrPDso.whjgU;
            w42Var2.ul9uLJUM(yX9p0MOML, i2plb);
            w42Var2.ezDzCv6(yX9p0MOML, i2plb);
            w42Var2.f6rOkeW(yX9p0MOML, i2plb);
        }
        return w42Var;
    }

    public static w42 QVd7WzeM(Callable callable, Executor executor) {
        GLRender_Nah0nt.rGxYDgGQl(executor, "Executor must not be null");
        w42 w42Var = new w42();
        executor.execute(new wt1(w42Var, 9, callable));
        return w42Var;
    }

    public static final void UgSSdblux(KOgPpo kOgPpo, yuVIJjIt yuvijjit, long j, xIoW1C xiow1c, float f, long j2, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        yuVIJjIt yuvijjit2;
        d1j8kzvbl d1j8kzvblVar;
        lU6X91Man lu6x91man;
        kOgPpo.getClass();
        Object obj = kOgPpo.whjgU;
        Object obj2 = kOgPpo.f6rOkeW;
        yuvijjit.getClass();
        a9wpCYS.tGbU5au(-1697475578);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(kOgPpo) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            yuvijjit2 = yuvijjit;
            i2 |= a9wpCYS.ADIKda(yuvijjit2) ? 32 : 16;
        } else {
            yuvijjit2 = yuvijjit;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.UgSSdblux(j) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xiow1c) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.ul9uLJUM(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.UgSSdblux(j2) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 1048576 : 524288;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (599187 & i2) != 599186)) {
            float f2 = xiow1c.f6rOkeW;
            long floatToRawIntBits = (Float.floatToRawIntBits(xiow1c.whjgU) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
            if (Float.intBitsToFloat((int) (j >> 32)) <= TimelineKeyframeEngine.ezDzCv6 || Float.intBitsToFloat((int) (j & 4294967295L)) <= TimelineKeyframeEngine.ezDzCv6) {
                d1j8kzvblVar = a9wpCYS.v1apS();
                if (d1j8kzvblVar != null) {
                    lu6x91man = new lU6X91Man(kOgPpo, yuvijjit, j, xiow1c, f, j2, xxxbs8, i, 0);
                    d1j8kzvblVar.ul9uLJUM = lu6x91man;
                }
                return;
            }
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(new xfWIbhK(yuvijjit2, j, floatToRawIntBits), a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(kOgPpo, a9wpCYS);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(new gGXc3OEx(floatToRawIntBits), a9wpCYS);
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(f), a9wpCYS);
            bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(new GXIrryl0(j2), a9wpCYS);
            float UgSSdblux = ((KDFtU) a9wpCYS.QVd7WzeM(RyRPy.rj2oTU)).UgSSdblux();
            String hI510bb = ((clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW)).hI510bb("Transform Anchor and Position handles");
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(obj2) | a9wpCYS.HFMOOd6dn(obj);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj3 = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == obj3) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nxY6Wnl3) | a9wpCYS.HFMOOd6dn(nxY6Wnl4) | a9wpCYS.HFMOOd6dn(nxY6Wnl5) | a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf2 == obj3) {
                NypfFTf2 = new PoseTrack_amMAnk(nxY6Wnl3, nxY6Wnl4, nxY6Wnl5, nxY6Wnl, nxY6Wnl2);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL nxY6Wnl6 = EffectDef_lpDEzQ097.nxY6Wnl((igZqu) NypfFTf2, a9wpCYS);
            xxxBs8 l844Z2 = xxxbs8.l844Z(K1RHrz.ezDzCv6);
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(hI510bb);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf3 == obj3) {
                NypfFTf3 = new dJXlO9avQ(hI510bb, 15);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            xxxBs8 f6rOkeW2 = PoseTrack_JJERC.f6rOkeW(l844Z2, false, (dLG4I) NypfFTf3);
            boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(nxY6Wnl6) | a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.ul9uLJUM(UgSSdblux) | a9wpCYS.HFMOOd6dn(nxY6Wnl3) | a9wpCYS.HFMOOd6dn(nxY6Wnl4) | a9wpCYS.HFMOOd6dn(nxY6Wnl5) | a9wpCYS.HFMOOd6dn(nxY6Wnl);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf4 == obj3) {
                NypfFTf4 = new PoseTrack_PoyngV(UgSSdblux, nxY6Wnl6, bcoboemnl, nxY6Wnl2, nxY6Wnl3, nxY6Wnl4, nxY6Wnl5, nxY6Wnl);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            xxxBs8 whjgU2 = PoseTrack_xSvDYbMr.whjgU(f6rOkeW2, obj2, obj, (PointerInputEventHandler) NypfFTf4);
            boolean HFMOOd6dn5 = a9wpCYS.HFMOOd6dn(nxY6Wnl3) | a9wpCYS.HFMOOd6dn(nxY6Wnl4) | a9wpCYS.HFMOOd6dn(nxY6Wnl5) | a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.HFMOOd6dn(bcoboemnl);
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn5 || NypfFTf5 == obj3) {
                NypfFTf5 = new Graphics_LduklpuEk(nxY6Wnl3, nxY6Wnl4, nxY6Wnl5, nxY6Wnl, nxY6Wnl2, bcoboemnl, 2);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            EffectDef_wUzRf.f6rOkeW(whjgU2, (dLG4I) NypfFTf5, a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvblVar = a9wpCYS.v1apS();
        if (d1j8kzvblVar != null) {
            lu6x91man = new lU6X91Man(kOgPpo, yuvijjit, j, xiow1c, f, j2, xxxbs8, i, 1);
            d1j8kzvblVar.ul9uLJUM = lu6x91man;
        }
    }

    public static void VqSO4Lt(Window window, boolean Ads_z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            UI_uVWYXEyMv.UgSSdblux(window, Ads_z);
        } else {
            if (i >= 30) {
                UI_uVWYXEyMv.l844Z(window, Ads_z);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(Ads_z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    public static void YjE2wtb2(long[] jArr, long[] jArr2, int i) {
        for (int i2 = 0; i2 < 10; i2++) {
            int i3 = (int) jArr[i2];
            jArr[i2] = ((-i) & (((int) jArr2[i2]) ^ i3)) ^ i3;
        }
    }

    public static f0 efpUr(m0 m0Var) {
        long j;
        boolean Ads_z;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long currentTimeMillis = System.currentTimeMillis();
        Map map = m0Var.ezDzCv6;
        if (map == null) {
            return null;
        }
        String str = (String) map.get("Date");
        long JDp16 = str != null ? JDp16(str) : 0L;
        String str2 = (String) map.get("Cache-Control");
        int i = 0;
        if (str2 != null) {
            String[] split = str2.split(",", 0);
            Ads_z = false;
            j2 = 0;
            j3 = 0;
            while (i < split.length) {
                String trim = split[i].trim();
                if (trim.equals("Ads_no-cache") || trim.equals("Ads_no-store")) {
                    return null;
                }
                if (trim.startsWith("max-age=")) {
                    try {
                        j3 = Long.parseLong(trim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (trim.startsWith("stale-while-revalidate=")) {
                    j2 = Long.parseLong(trim.substring(23));
                } else if (trim.equals("must-revalidate") || trim.equals("proxy-revalidate")) {
                    Ads_z = true;
                }
                i++;
            }
            j = 0;
            i = 1;
        } else {
            j = 0;
            Ads_z = false;
            j2 = 0;
            j3 = 0;
        }
        String str3 = (String) map.get("Expires");
        long JDp162 = str3 != null ? JDp16(str3) : j;
        String str4 = (String) map.get("Last-Modified");
        if (str4 != null) {
            j4 = currentTimeMillis;
            j5 = JDp16(str4);
        } else {
            j4 = currentTimeMillis;
            j5 = j;
        }
        String str5 = (String) map.get("ETag");
        if (i != 0) {
            long j8 = (j3 * 1000) + j4;
            j7 = Ads_z ? j8 : (j2 * 1000) + j8;
            j6 = j8;
        } else {
            j6 = (JDp16 <= j || JDp162 < JDp16) ? j : (JDp162 - JDp16) + j4;
            j7 = j6;
        }
        f0 f0Var = new f0();
        f0Var.f6rOkeW = m0Var.whjgU;
        f0Var.whjgU = str5;
        f0Var.UgSSdblux = j6;
        f0Var.l844Z = j7;
        f0Var.ezDzCv6 = JDp16;
        f0Var.ul9uLJUM = j5;
        f0Var.HFMOOd6dn = map;
        f0Var.pCMOplmOO = m0Var.ul9uLJUM;
        return f0Var;
    }

    public static final G47j96X ezDzCv6(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new G47j96X(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2));
    }

    public static final G47j96X f6rOkeW(long j, long j2) {
        return new G47j96X(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public static int kYyJL6z(Activity activity, int i) {
        return (int) ((i * activity.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final void l844Z(PoseTrack_A9wpCYS a9wpCYS, xxxBs8 xxxbs8) {
        PoseTrack_Onhx0 onhx0 = PoseTrack_Onhx0.AAWjF6fH;
        int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, xxxbs8);
        SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
        msyZfDThs.whjgU.getClass();
        KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(kJ6awnFR5);
        } else {
            a9wpCYS.tbvUv();
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, onhx0);
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
        if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
        }
        a9wpCYS.VqSO4Lt(true);
    }

    public static String nccOKIk2y(xz1 xz1Var) {
        StringBuilder sb = new StringBuilder(xz1Var.pCMOplmOO());
        for (int i = 0; i < xz1Var.pCMOplmOO(); i++) {
            byte l844Z2 = xz1Var.l844Z(i);
            if (l844Z2 == 34) {
                sb.append("\\\"");
            } else if (l844Z2 == 39) {
                sb.append("\\'");
            } else if (l844Z2 != 92) {
                switch (l844Z2) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\Ads_b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (l844Z2 < 32 || l844Z2 > 126) {
                            sb.append('\\');
                            sb.append((char) (((l844Z2 >>> 6) & 3) + 48));
                            sb.append((char) (((l844Z2 >>> 3) & 7) + 48));
                            sb.append((char) ((l844Z2 & 7) + 48));
                            break;
                        } else {
                            sb.append((char) l844Z2);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static Object pCMOplmOO(w42 w42Var) {
        GLRender_Nah0nt.qLct9R1Ik("Must not be called on the main application thread");
        Looper myLooper = Looper.myLooper();
        if (myLooper != null && Objects.equals(myLooper.getThread().getName(), "GoogleApiHandler")) {
            Analytics_xd5R7wH.UgSSdblux("Must not be called on GoogleApiHandler thread.");
            return null;
        }
        GLRender_Nah0nt.rGxYDgGQl(w42Var, "Task must not be null");
        if (w42Var.ADIKda()) {
            return u7AVZt5(w42Var);
        }
        UI_ld9AgrP2i ld9agrp2i = new UI_ld9AgrP2i(19);
        Executor executor = nOrPDso.whjgU;
        w42Var.ul9uLJUM(executor, ld9agrp2i);
        w42Var.ezDzCv6(executor, ld9agrp2i);
        w42Var.f6rOkeW(executor, ld9agrp2i);
        ((CountDownLatch) ld9agrp2i.AAWjF6fH).await();
        return u7AVZt5(w42Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0201, code lost:
    
        if (r2.ezDzCv6() == true) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x020c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void qLct9R1Ik(WcEWMG wcEWMG, GkvO8DQb gkvO8DQb, wrznDVW wrzndvw, wrznDVW wrzndvw2, fGWhN fgwhn, clnTCv2M clntcv2m) {
        Map map;
        float f;
        Object obj;
        bcOBOeMNL bcoboemnl;
        lUkJhQ0h lukjhq0h;
        DataModel_ku1nCC8J ku1ncc8j;
        ArrayList arrayList;
        WcEWMG wcEWMG2;
        int i;
        xTCUf4aI xtcuf4ai;
        bcOBOeMNL bcoboemnl2;
        lUkJhQ0h lukjhq0h2;
        QoGMi qoGMi;
        DataModel_ku1nCC8J ku1ncc8j2;
        ArrayList arrayList2;
        WcEWMG wcEWMG3;
        HashMap hashMap;
        String str;
        boolean Ads_z;
        UI_un0 un0Var;
        wrznDVW wrzndvw3;
        String str2;
        lUkJhQ0h lukjhq0h3;
        r6tv99dhV r6tv99dhv;
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean z2;
        boolean z3;
        HashMap hashMap2;
        wrznDVW wrzndvw4;
        WcEWMG wcEWMG4 = wcEWMG;
        NVU1I76T nvu1i76t = wcEWMG4.UgSSdblux;
        bcOBOeMNL bcoboemnl3 = wcEWMG4.ETXmI;
        lUkJhQ0h lukjhq0h4 = wcEWMG4.yzolvGg;
        gkvO8DQb.getClass();
        wrzndvw2.getClass();
        fgwhn.getClass();
        clntcv2m.getClass();
        if (gkvO8DQb.f6rOkeW() != null) {
            return;
        }
        if (nvu1i76t.pCMOplmOO()) {
            nvu1i76t.AAWjF6fH();
        }
        long HFMOOd6dn = nvu1i76t.HFMOOd6dn();
        fHqyRIS fhqyris = EB0R1dRr.f6rOkeW;
        float l844Z2 = EB0R1dRr.l844Z(wcEWMG4.ul9uLJUM(), wrzndvw2, fgwhn, HFMOOd6dn, wcEWMG4.ezDzCv6());
        if (Math.abs(l844Z2 - fgwhn.l844Z) < 1.0E-4f) {
            wcEWMG4.pCMOplmOO(clntcv2m.QQiOq43Tg(), false);
            return;
        }
        QoGMi UgSSdblux = wcEWMG4.UgSSdblux();
        List list = UgSSdblux.f6rOkeW;
        xTCUf4aI xtcuf4ai2 = UgSSdblux.ul9uLJUM;
        ArrayList arrayList5 = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            map = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            wrznDVW wrzndvw5 = (wrznDVW) next;
            String str3 = fgwhn.f6rOkeW;
            wrzndvw5.getClass();
            str3.getClass();
            DataModel_yluye kYyJL6z = EffectDef_sTjtLM2WD.kYyJL6z(UgSSdblux, wrzndvw5, str3);
            if (EffectDef_kpF3wsvz.efpUr((kYyJL6z == null || (wrzndvw4 = (wrznDVW) kYyJL6z.ADIKda) == null) ? null : wrzndvw4.f6rOkeW, wrzndvw2.f6rOkeW)) {
                arrayList5.add(next);
            }
        }
        Object ADIKda = wcEWMG4.ADIKda();
        lukjhq0h4.l844Z(((OeH2scV0n) bcoboemnl3.getValue()).f6rOkeW());
        DataModel_ku1nCC8J ku1ncc8j3 = lukjhq0h4.f6rOkeW;
        Object rhcemTaC = BVWVeKmIb.rhcemTaC(ku1ncc8j3, lukjhq0h4.ezDzCv6());
        if (((Set) xtcuf4ai2.getValue()).isEmpty()) {
            f = l844Z2;
            obj = ADIKda;
            bcoboemnl = bcoboemnl3;
            lukjhq0h = lukjhq0h4;
            ku1ncc8j = ku1ncc8j3;
            arrayList = arrayList5;
            wcEWMG2 = wcEWMG4;
        } else {
            HashMap hashMap3 = new HashMap();
            int size = arrayList5.size();
            int i2 = 0;
            boolean Ads_z4 = false;
            while (i2 < size) {
                int i3 = i2 + 1;
                wrznDVW wrzndvw6 = (wrznDVW) arrayList5.get(i2);
                float f2 = l844Z2;
                Set set = (Set) xtcuf4ai2.getValue();
                Object obj2 = ADIKda;
                String str4 = wrzndvw6.f6rOkeW;
                if (set.contains(str4)) {
                    DataModel_ku1nCC8J ku1ncc8j4 = ku1ncc8j3;
                    r6tv99dhV ul9uLJUM2 = wcEWMG4.ul9uLJUM();
                    Timeline_DK9QFO ezDzCv62 = wcEWMG4.ezDzCv6();
                    ul9uLJUM2.getClass();
                    HashMap hashMap4 = hashMap3;
                    String str5 = wrzndvw6.f6rOkeW;
                    ku1ncc8j2 = ku1ncc8j4;
                    wrznDVW wrzndvw7 = wrzndvw6;
                    Timeline_DK9QFO dk9qfo = ezDzCv62;
                    WorkMgr_kKz4q K9OlLG = EffectDef_z3JbSK.K9OlLG(UgSSdblux, ul9uLJUM2, str5, HFMOOd6dn, dk9qfo);
                    qoGMi = UgSSdblux;
                    if (K9OlLG != null) {
                        Map map2 = (Map) K9OlLG.AAWjF6fH;
                        if (!map2.isEmpty()) {
                            ArrayList arrayList6 = new ArrayList();
                            i = size;
                            HashSet hashSet = new HashSet();
                            xtcuf4ai = xtcuf4ai2;
                            HashMap hashMap5 = new HashMap();
                            for (HyAptSK hyAptSK : ul9uLJUM2.QVd7WzeM(str4)) {
                                bcOBOeMNL bcoboemnl4 = bcoboemnl3;
                                List list2 = EffectDef_X5eGk7w.f6rOkeW;
                                ArrayList arrayList7 = arrayList6;
                                String str6 = hyAptSK.whjgU;
                                String str7 = hyAptSK.f6rOkeW;
                                ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(str6);
                                if (whjgU2 == null || !whjgU2.ul9uLJUM()) {
                                    wrzndvw3 = wrzndvw7;
                                    str2 = str4;
                                    lukjhq0h3 = lukjhq0h4;
                                    r6tv99dhv = ul9uLJUM2;
                                    arrayList3 = arrayList5;
                                    arrayList4 = arrayList7;
                                } else {
                                    r6tv99dhV r6tv99dhv2 = ul9uLJUM2;
                                    long j = HFMOOd6dn;
                                    if (whjgU2.qLct9R1Ik != rNQUL1DZ.CONTROL) {
                                        whjgU2.getClass();
                                        for (uPO8W upo8w : whjgU2.ul9uLJUM) {
                                            String str8 = upo8w.f6rOkeW;
                                            float f3 = upo8w.l844Z;
                                            float f4 = upo8w.ul9uLJUM;
                                            lUkJhQ0h lukjhq0h5 = lukjhq0h4;
                                            String lfEweIeJ = Timeline_t78RT.lfEweIeJ(str7, str8, false);
                                            String str9 = str4;
                                            String lfEweIeJ2 = Timeline_t78RT.lfEweIeJ(str7, str8, true);
                                            Float f5 = (Float) map2.get(lfEweIeJ);
                                            float floatValue = f5 != null ? f5.floatValue() : 0.0f;
                                            Float f6 = (Float) map2.get(lfEweIeJ2);
                                            float floatValue2 = floatValue + (f6 != null ? f6.floatValue() : 0.0f);
                                            if (floatValue2 != TimelineKeyframeEngine.ezDzCv6) {
                                                String rj2oTU = H6OWkXZ5h.rj2oTU("fx:", str7, ":", str8);
                                                r6tv99dhV ul9uLJUM3 = wcEWMG4.ul9uLJUM();
                                                String str10 = wrzndvw7.f6rOkeW;
                                                if (ul9uLJUM3.UgSSdblux(str10, rj2oTU).isEmpty()) {
                                                    z55NQeg whjgU3 = wcEWMG4.ezDzCv6.whjgU(str10, rj2oTU);
                                                    if (whjgU3 != null) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = true;
                                                    }
                                                    z3 = z2;
                                                    if (!z3) {
                                                        Map map3 = map2;
                                                        boolean z5 = z2;
                                                        r6tv99dhV r6tv99dhv3 = r6tv99dhv2;
                                                        wrznDVW wrzndvw8 = wrzndvw7;
                                                        ArrayList arrayList8 = arrayList7;
                                                        long j2 = j;
                                                        HyAptSK hyAptSK2 = hyAptSK;
                                                        ArrayList arrayList9 = arrayList5;
                                                        Timeline_DK9QFO dk9qfo2 = dk9qfo;
                                                        dk9qfo = dk9qfo2;
                                                        float rGxYDgGQl = Timeline_t78RT.rGxYDgGQl(r6tv99dhv3, wrzndvw7.f6rOkeW, hyAptSK.f6rOkeW, upo8w, j2, dk9qfo2) + floatValue2;
                                                        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(rGxYDgGQl, Math.min(f4, f3), Math.max(f4, f3));
                                                        arrayList8.add(new DataModel_ghIqyIBc(str7, str8, Float.valueOf(j8bBm6Bc)));
                                                        hashSet.add(lfEweIeJ);
                                                        hashSet.add(lfEweIeJ2);
                                                        float UI_f7 = rGxYDgGQl - j8bBm6Bc;
                                                        if (Math.abs(UI_f7) >= 0.001f) {
                                                            hashMap5.put(Timeline_t78RT.lfEweIeJ(str7, str8, (upo8w.HFMOOd6dn != wecL2D87.SCALAR || upo8w.QVd7WzeM) ? z5 : false), Float.valueOf(UI_f7));
                                                        }
                                                        wcEWMG4 = wcEWMG;
                                                        lukjhq0h4 = lukjhq0h5;
                                                        map2 = map3;
                                                        hyAptSK = hyAptSK2;
                                                        arrayList5 = arrayList9;
                                                        str4 = str9;
                                                        arrayList7 = arrayList8;
                                                        j = j2;
                                                        wrzndvw7 = wrzndvw8;
                                                        r6tv99dhv2 = r6tv99dhv3;
                                                    }
                                                } else {
                                                    z2 = true;
                                                }
                                                z3 = false;
                                                if (!z3) {
                                                }
                                            }
                                            lukjhq0h4 = lukjhq0h5;
                                            str4 = str9;
                                        }
                                        r6tv99dhV r6tv99dhv4 = r6tv99dhv2;
                                        HFMOOd6dn = j;
                                        wrzndvw3 = wrzndvw7;
                                        arrayList4 = arrayList7;
                                        wcEWMG4 = wcEWMG;
                                        ul9uLJUM2 = r6tv99dhv4;
                                        bcoboemnl3 = bcoboemnl4;
                                        arrayList6 = arrayList4;
                                        wrzndvw7 = wrzndvw3;
                                    } else {
                                        str2 = str4;
                                        lukjhq0h3 = lukjhq0h4;
                                        r6tv99dhv = r6tv99dhv2;
                                        HFMOOd6dn = j;
                                        wrzndvw3 = wrzndvw7;
                                        arrayList3 = arrayList5;
                                        arrayList4 = arrayList7;
                                    }
                                }
                                wcEWMG4 = wcEWMG;
                                ul9uLJUM2 = r6tv99dhv;
                                lukjhq0h4 = lukjhq0h3;
                                map2 = map2;
                                bcoboemnl3 = bcoboemnl4;
                                arrayList5 = arrayList3;
                                str4 = str2;
                                arrayList6 = arrayList4;
                                wrzndvw7 = wrzndvw3;
                            }
                            str = str4;
                            bcoboemnl2 = bcoboemnl3;
                            lukjhq0h2 = lukjhq0h4;
                            ArrayList arrayList10 = arrayList6;
                            arrayList2 = arrayList5;
                            Ads_z = true;
                            un0Var = arrayList10.isEmpty() ? null : new UI_un0(19, arrayList10, hashSet, hashMap5);
                            if (un0Var != null) {
                                wcEWMG3 = wcEWMG;
                                hashMap = hashMap4;
                            } else {
                                HashMap hashMap6 = (HashMap) un0Var.ETXmI;
                                ArrayList arrayList11 = (ArrayList) un0Var.AAWjF6fH;
                                int size2 = arrayList11.size();
                                int i4 = 0;
                                while (i4 < size2) {
                                    Object obj3 = arrayList11.get(i4);
                                    i4++;
                                    DataModel_ghIqyIBc ghiqyibc = (DataModel_ghIqyIBc) obj3;
                                    String str11 = (String) ghiqyibc.ADIKda;
                                    String str12 = (String) ghiqyibc.AAWjF6fH;
                                    float floatValue3 = ((Number) ghiqyibc.QVd7WzeM).floatValue();
                                    str.getClass();
                                    str11.getClass();
                                    str12.getClass();
                                    wcEWMG.rGxYDgGQl.ADIKda(floatValue3, str, str11, str12);
                                }
                                String str13 = str;
                                wcEWMG.AAWjF6fH(str13, new PoseTrack_XWtVkYo(16, un0Var));
                                if (hashMap6.isEmpty()) {
                                    hashMap2 = hashMap4;
                                } else {
                                    hashMap2 = hashMap4;
                                    hashMap2.put(str13, hashMap6);
                                }
                                hashMap3 = hashMap2;
                                wcEWMG4 = wcEWMG;
                                lukjhq0h4 = lukjhq0h2;
                                ADIKda = obj2;
                                i2 = i3;
                                l844Z2 = f2;
                                UgSSdblux = qoGMi;
                                Ads_z4 = Ads_z;
                                ku1ncc8j3 = ku1ncc8j2;
                                size = i;
                                xtcuf4ai2 = xtcuf4ai;
                                bcoboemnl3 = bcoboemnl2;
                                arrayList5 = arrayList2;
                            }
                        }
                    }
                    str = str4;
                    i = size;
                    xtcuf4ai = xtcuf4ai2;
                    bcoboemnl2 = bcoboemnl3;
                    lukjhq0h2 = lukjhq0h4;
                    arrayList2 = arrayList5;
                    un0Var = null;
                    Ads_z = true;
                    if (un0Var != null) {
                    }
                } else {
                    i = size;
                    xtcuf4ai = xtcuf4ai2;
                    bcoboemnl2 = bcoboemnl3;
                    lukjhq0h2 = lukjhq0h4;
                    qoGMi = UgSSdblux;
                    ku1ncc8j2 = ku1ncc8j3;
                    arrayList2 = arrayList5;
                    wcEWMG3 = wcEWMG4;
                    hashMap = hashMap3;
                }
                hashMap3 = hashMap;
                wcEWMG4 = wcEWMG3;
                lukjhq0h4 = lukjhq0h2;
                ADIKda = obj2;
                i2 = i3;
                l844Z2 = f2;
                UgSSdblux = qoGMi;
                ku1ncc8j3 = ku1ncc8j2;
                size = i;
                xtcuf4ai2 = xtcuf4ai;
                bcoboemnl3 = bcoboemnl2;
                arrayList5 = arrayList2;
            }
            f = l844Z2;
            obj = ADIKda;
            bcoboemnl = bcoboemnl3;
            lukjhq0h = lukjhq0h4;
            ku1ncc8j = ku1ncc8j3;
            arrayList = arrayList5;
            wcEWMG2 = wcEWMG4;
            HashMap hashMap7 = hashMap3;
            if (Ads_z4) {
                map = hashMap7;
            }
        }
        if (map != null) {
            lUkJhQ0h lukjhq0h6 = lukjhq0h;
            lukjhq0h6.ul9uLJUM(((OeH2scV0n) bcoboemnl.getValue()).f6rOkeW());
            rhcemTaC = BVWVeKmIb.rhcemTaC(ku1ncc8j, lukjhq0h6.ezDzCv6());
        }
        ArrayList arrayList12 = arrayList;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList12, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        int size3 = arrayList12.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj4 = arrayList12.get(i5);
            i5++;
            wrznDVW wrzndvw9 = (wrznDVW) obj4;
            linkedHashMap.put(wrzndvw9.f6rOkeW, PoseTrack_uoUWWh.ADIKda(wcEWMG2.ul9uLJUM(), wrzndvw9, HFMOOd6dn, wcEWMG2.ezDzCv6()));
        }
        Set keySet = linkedHashMap.keySet();
        int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(keySet, 10));
        if (ABtCvv2 < 16) {
            ABtCvv2 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv2);
        for (Object obj5 : keySet) {
            linkedHashMap2.put(obj5, Float.valueOf(wcEWMG2.f6rOkeW(HFMOOd6dn, (String) obj5)));
        }
        Set keySet2 = linkedHashMap.keySet();
        int ABtCvv3 = P70L5.ABtCvv(vughN.nRQYckxJL(keySet2, 10));
        if (ABtCvv3 < 16) {
            ABtCvv3 = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(ABtCvv3);
        for (Object obj6 : keySet2) {
            List QVd7WzeM = wcEWMG2.ul9uLJUM().QVd7WzeM((String) obj6);
            HashSet hashSet2 = new HashSet();
            Iterator it2 = QVd7WzeM.iterator();
            while (it2.hasNext()) {
                hashSet2.add(((HyAptSK) it2.next()).f6rOkeW);
            }
            linkedHashMap3.put(obj6, hashSet2);
        }
        String str14 = wrzndvw.f6rOkeW;
        String str15 = wrzndvw2.f6rOkeW;
        String str16 = fgwhn.f6rOkeW;
        if (map == null) {
            map = LQieKsISC.ADIKda;
        }
        gkvO8DQb.ul9uLJUM(new vGids(str14, str15, str16, f, HFMOOd6dn, obj, rhcemTaC, linkedHashMap, linkedHashMap2, linkedHashMap3, map));
    }

    public static final long rGxYDgGQl(float f, long j, long j2) {
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat((int) (j2 >> 32)), f, Math.max(f, Float.intBitsToFloat((int) (j >> 32)) - f));
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat((int) (j2 & 4294967295L)), f, Math.max(f, Float.intBitsToFloat((int) (j & 4294967295L)) - f));
        return (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(j8bBm6Bc2) & 4294967295L);
    }

    public static final List rj2oTU(Map map, long j, float f) {
        float f2;
        String str;
        long j2;
        long floatToRawIntBits;
        map.getClass();
        GXIrryl0 gXIrryl0 = (GXIrryl0) map.get("anchor");
        if (gXIrryl0 == null) {
            return iSrlW8ZYG.ADIKda;
        }
        long j3 = gXIrryl0.f6rOkeW;
        float f3 = 0.5f * f;
        long rGxYDgGQl = rGxYDgGQl(f3, j, j3);
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            long j4 = ((GXIrryl0) entry.getValue()).f6rOkeW;
            long HFMOOd6dn = GXIrryl0.HFMOOd6dn(rGxYDgGQl(f3, j, j4), rGxYDgGQl);
            if (!EffectDef_kpF3wsvz.efpUr(str2, "position") || GXIrryl0.l844Z(HFMOOd6dn) >= f) {
                f2 = 0.0f;
                str = str2;
                j2 = j4;
            } else {
                if (GXIrryl0.l844Z(HFMOOd6dn) > 0.001f) {
                    floatToRawIntBits = GXIrryl0.ezDzCv6(HFMOOd6dn, GXIrryl0.l844Z(HFMOOd6dn));
                    f2 = 0.0f;
                    str = str2;
                } else {
                    f2 = 0.0f;
                    str = str2;
                    floatToRawIntBits = (Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L);
                }
                j2 = rGxYDgGQl(f3, j, GXIrryl0.pCMOplmOO(rGxYDgGQl, GXIrryl0.ADIKda(floatToRawIntBits, f)));
            }
            String str3 = str;
            if (EffectDef_kpF3wsvz.efpUr(str3, "position") && GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(rGxYDgGQl(f3, j, j2), rGxYDgGQl)) < f - 0.1f) {
                j2 = GXIrryl0.pCMOplmOO(rGxYDgGQl, (Float.floatToRawIntBits((Float.intBitsToFloat((int) (rGxYDgGQl >> 32)) >= Float.intBitsToFloat((int) (j >> 32)) / 2.0f ? -1.0f : 1.0f) * f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L));
            }
            arrayList.add(new Qatt9Yh(j4, rGxYDgGQl(f3, j, j2), str3));
        }
        return arrayList;
    }

    public static Object u7AVZt5(w42 w42Var) {
        if (w42Var.AAWjF6fH()) {
            return w42Var.pCMOplmOO();
        }
        if (w42Var.ul9uLJUM) {
            throw new CancellationException("Task Net_is already canceled");
        }
        throw new ExecutionException(w42Var.HFMOOd6dn());
    }

    public static final fREUByvd ul9uLJUM(MKA2OqNGg mKA2OqNGg, boolean Ads_z) {
        WPeoRG wPeoRG = (WPeoRG) mKA2OqNGg.HyZdy.wZgCypW;
        Object obj = null;
        if ((wPeoRG.ETXmI & 8) != 0) {
            loop0: while (true) {
                if (wPeoRG == null) {
                    break;
                }
                if ((wPeoRG.QVd7WzeM & 8) != 0) {
                    WPeoRG wPeoRG2 = wPeoRG;
                    vu2EyTO vu2eyto = null;
                    while (wPeoRG2 != null) {
                        if (wPeoRG2 instanceof p2qBjXAnJ) {
                            obj = wPeoRG2;
                            break loop0;
                        }
                        if ((wPeoRG2.QVd7WzeM & 8) != 0 && (wPeoRG2 instanceof QHaOL)) {
                            int i = 0;
                            for (WPeoRG wPeoRG3 = ((QHaOL) wPeoRG2).kYyJL6z; wPeoRG3 != null; wPeoRG3 = wPeoRG3.LyrUgTu) {
                                if ((wPeoRG3.QVd7WzeM & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        wPeoRG2 = wPeoRG3;
                                    } else {
                                        if (vu2eyto == null) {
                                            vu2eyto = new vu2EyTO(new WPeoRG[16]);
                                        }
                                        if (wPeoRG2 != null) {
                                            vu2eyto.ezDzCv6(wPeoRG2);
                                            wPeoRG2 = null;
                                        }
                                        vu2eyto.ezDzCv6(wPeoRG3);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        wPeoRG2 = EffectDef_ts0.j8bBm6Bc(vu2eyto);
                    }
                }
                if ((wPeoRG.ETXmI & 8) == 0) {
                    break;
                }
                wPeoRG = wPeoRG.LyrUgTu;
            }
        }
        obj.getClass();
        WPeoRG wPeoRG4 = ((WPeoRG) ((p2qBjXAnJ) obj)).ADIKda;
        ve0l8Zy8R kYyJL6z = mKA2OqNGg.kYyJL6z();
        if (kYyJL6z == null) {
            kYyJL6z = new ve0l8Zy8R();
        }
        return new fREUByvd(wPeoRG4, Ads_z, mKA2OqNGg, kYyJL6z);
    }

    public static w42 v1apS(w42... w42VarArr) {
        if (w42VarArr.length == 0) {
            return wZgCypW(Collections.EMPTY_LIST);
        }
        List asList = Arrays.asList(w42VarArr);
        return (asList == null || asList.isEmpty()) ? wZgCypW(Collections.EMPTY_LIST) : O6GpiiET(asList).UgSSdblux(nOrPDso.f6rOkeW, new R37qge(asList));
    }

    public static int wDcZsq(Activity activity) {
        return kYyJL6z(activity, activity.getResources().getConfiguration().screenHeightDp);
    }

    public static t21 wG8XtF(t21 t21Var) {
        return ((t21Var instanceof v21) || (t21Var instanceof DataModel_u21)) ? t21Var : t21Var instanceof Serializable ? new DataModel_u21(t21Var) : new v21(t21Var);
    }

    public static w42 wZgCypW(Object obj) {
        w42 w42Var = new w42();
        w42Var.ETXmI(obj);
        return w42Var;
    }

    public static final G47j96X whjgU(long j, float f) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new G47j96X(Float.intBitsToFloat(i) - f, Float.intBitsToFloat(i2) - f, Float.intBitsToFloat(i) + f, Float.intBitsToFloat(i2) + f);
    }

    public static void yzolvGg(rE0U8N re0u8n, Net_bTOPMZH btopmzh, int i, float[] fArr, int i2) {
        btopmzh.QVd7WzeM(34962, i, "bindBuffer");
        rE0U8N.UgSSdblux(re0u8n, "uploadVertices", null, fArr, 2);
        btopmzh.yzolvGg(0, i2, i2 * 4, 0);
        btopmzh.AAWjF6fH(0, "enableAttribute");
        for (int i3 = 1; i3 < 5; i3++) {
            btopmzh.AAWjF6fH(i3, "disableAttribute");
        }
        btopmzh.AAWjF6fH(4, "drawStrip");
    }
}
