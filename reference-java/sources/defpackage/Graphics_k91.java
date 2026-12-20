package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.Surface;
import java.Ads_io.PrintWriter;
import java.Ads_io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Graphics_k91 implements eal0ih, Hawi2, l3RCqHWn, uv2HvE, VyuNBw, w3qLGIUo8, kSsNXz1 {
    public static final /* synthetic */ Graphics_k91 K9OlLG;
    public static final Analytics_BvM6dqV efpUr;
    public final /* synthetic */ int ADIKda;
    public static final Graphics_k91 AAWjF6fH = new Graphics_k91(1);
    public static final Graphics_k91 QVd7WzeM = new Graphics_k91(3);
    public static final bf7HG ETXmI = bf7HG.ADIKda;
    public static final DCw78 yzolvGg = new DCw78(1.0f, 1.0f);
    public static final Graphics_k91 LyrUgTu = new Graphics_k91(4);
    public static final Graphics_k91 wZgCypW = new Graphics_k91(5);
    public static final /* synthetic */ Graphics_k91 VqSO4Lt = new Graphics_k91(7);
    public static final Graphics_k91 qLct9R1Ik = new Graphics_k91(8);
    public static final Graphics_k91 rj2oTU = new Graphics_k91(12);
    public static final /* synthetic */ Graphics_k91 rGxYDgGQl = new Graphics_k91(13);
    public static final Graphics_k91 O6GpiiET = new Graphics_k91(14);
    public static final Graphics_k91 v1apS = new Graphics_k91(17);
    public static final Graphics_k91 LjzdkTaiR = new Graphics_k91(19);
    public static final Graphics_k91 kYyJL6z = new Graphics_k91(20);
    public static final Graphics_k91 u7AVZt5 = new Graphics_k91(21);
    public static final Graphics_k91 nccOKIk2y = new Graphics_k91(23);
    public static final Graphics_k91 wG8XtF = new Graphics_k91(25);
    public static final Graphics_k91 YjE2wtb2 = new Graphics_k91(26);
    public static final Graphics_k91 wDcZsq = new Graphics_k91(27);
    public static final Graphics_k91 JDp16 = new Graphics_k91(28);
    public static final Graphics_k91 rDKpR1 = new Graphics_k91(29);

    static {
        int i = 6;
        K9OlLG = new Graphics_k91(i);
        efpUr = new Analytics_BvM6dqV(i);
    }

    public /* synthetic */ Graphics_k91(int i) {
        this.ADIKda = i;
    }

    public static final List ABtCvv(float f, List list) {
        if (f == 1.0f) {
            return list;
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AXn6vn2N) it.next()).whjgU(new HlQXtZ6tK(f, 12)));
        }
        return arrayList;
    }

    public static double[] BeCsUfuE(double[] dArr, double[] dArr2) {
        dArr.getClass();
        dArr2.getClass();
        double d = dArr[3];
        double d2 = dArr2[0];
        double d3 = dArr[0];
        double d4 = dArr2[3];
        double d5 = dArr[1];
        double d6 = dArr2[2];
        double d7 = (d5 * d6) + (d3 * d4) + (d * d2);
        double d8 = dArr[2];
        double Ads_d9 = dArr2[1];
        return new double[]{d7 - (d8 * Ads_d9), (d8 * d2) + (d5 * d4) + ((d * Ads_d9) - (d3 * d6)), (d8 * d4) + (((d3 * Ads_d9) + (d * d6)) - (d5 * d2)), (((d * d4) - (d3 * d2)) - (d5 * Ads_d9)) - (d8 * d6)};
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
    
        if ((r5 != null ? r5.floatValue() : 0.0f) == defpackage.TimelineKeyframeEngine.ezDzCv6) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static bDihOsQ CaRhJh1(long j, long j2, List list) {
        int Nz1TwXGk = Nz1TwXGk(j, list);
        if (Nz1TwXGk < 0) {
            return null;
        }
        boolean Ads_z = true;
        if (Nz1TwXGk >= list.size() - 1) {
            return null;
        }
        AXn6vn2N aXn6vn2N = (AXn6vn2N) list.get(Nz1TwXGk);
        AXn6vn2N aXn6vn2N2 = (AXn6vn2N) list.get(Nz1TwXGk + 1);
        bDihOsQ bdihosq = new bDihOsQ(aXn6vn2N, aXn6vn2N2);
        float f = aXn6vn2N.QVd7WzeM;
        float f2 = aXn6vn2N2.QVd7WzeM;
        if (aXn6vn2N.ETXmI != d24Zke.HOLD) {
            if (bdihosq.f6rOkeW()) {
                Float f3 = aXn6vn2N.rj2oTU;
                if ((f3 != null ? f3.floatValue() : 0.0f) == TimelineKeyframeEngine.ezDzCv6) {
                    Float f4 = aXn6vn2N2.qLct9R1Ik;
                }
                if (f != f2 && !Ads_z) {
                    return null;
                }
            }
            Ads_z = false;
            if (f != f2) {
            }
        } else if (aXn6vn2N2.AAWjF6fH > j2 || f == f2) {
            return null;
        }
        return bdihosq;
    }

    public static final float DeqBrqJkz(float[] fArr, float[] fArr2) {
        return Math.abs(fArr2[2] - fArr[2]) + Math.abs(fArr2[1] - fArr[1]) + Math.abs(fArr2[0] - fArr[0]);
    }

    public static String EdgpIq(Context context, Thread thread, Throwable th) {
        StringBuilder sb = new StringBuilder("--- Keyflow crash report ---\n");
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date());
        format.getClass();
        sb.append(format);
        sb.append('\n');
        sb.append(u7AVZt5(context, true));
        sb.append("Thread: " + thread.getName());
        sb.append("\n\n");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String stringWriter2 = stringWriter.toString();
        stringWriter2.getClass();
        sb.append(FrFCZD.DVehOvVpO(12000, stringWriter2));
        return sb.toString();
    }

    public static float HyZdy(float f, float f2) {
        return (((float) Math.rint((f2 - f) / 360.0f)) * 360.0f) + f;
    }

    public static final void ICM9sxe(BiWD0 biWD0, String str, hdYbi hdybi, List list) {
        jAL4kp1Rj whjgU = biWD0.whjgU(hdybi.ADIKda);
        if (list.isEmpty()) {
            whjgU.remove(str);
        } else if (whjgU.get(str) != list) {
            whjgU.put(str, list);
        }
    }

    public static wrznDVW IexGxNR(long j) {
        String concat = "lamp_".concat(FrFCZD.DVehOvVpO(6, EffectDef_yk.UhKhm3qDn()));
        rMiNPd rminpd = rMiNPd.LIGHT;
        p1HJVeMJ1 p1hjvemj1 = new p1HJVeMJ1();
        M4CsBsTZ rj2oTU2 = MediaCodec_L8WylxF6.rj2oTU(TimelineKeyframeEngine.ezDzCv6, new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6), ((KluSSK) BVWVeKmIb.K54fJgGL(new AT7YH2do((String) null, TimelineKeyframeEngine.ezDzCv6, 0, (H2ruV) null, (moqyAYg) null, (List) null, (w3fDSVV) null, false, (LP8aN) null, 1023).UgSSdblux)).whjgU.l844Z(-1.0f));
        return new wrznDVW(concat, "Light", rminpd, p1hjvemj1, new m9fuUr(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, rj2oTU2.f6rOkeW, rj2oTU2.whjgU, 511), false, null, 0L, j, null, null, true, false, false, null, null, null, null, null, false, null, 2094688);
    }

    public static final int IlzY9q(int i, LinkedHashMap linkedHashMap) {
        return ((int[]) P70L5.EdgpIq(Integer.valueOf(i), linkedHashMap))[0];
    }

    public static boolean JDp16(wrznDVW wrzndvw) {
        wrzndvw.getClass();
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        return LjzdkTaiR(wrzndvw, bR5hKZl9 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl9 : null) != null;
    }

    public static final float JYycKj(float f, float f2) {
        while (f - f2 > 180.0f) {
            f -= 360.0f;
        }
        while (f2 - f > 180.0f) {
            f += 360.0f;
        }
        return f;
    }

    public static double[] Je7HgT(double d, double[] dArr, double[] dArr2) {
        double[] dArr3;
        dArr2.getClass();
        int i = 0;
        double d2 = (dArr[3] * dArr2[3]) + (dArr[2] * dArr2[2]) + (dArr[1] * dArr2[1]) + (dArr[0] * dArr2[0]);
        double d3 = 0.0d;
        if (d2 < 0.0d) {
            d2 = -d2;
            dArr3 = new double[4];
            for (int i2 = 0; i2 < 4; i2++) {
                dArr3[i2] = -dArr2[i2];
            }
        } else {
            dArr3 = dArr2;
        }
        double d4 = d2;
        if (d4 <= 0.9995d) {
            double acos = Math.acos(EffectDef_p54LN8d.lfEweIeJ(d4, -1.0d, 1.0d));
            double sin = Math.sin(acos);
            double sin2 = Math.sin((1.0d - d) * acos) / sin;
            double sin3 = Math.sin(acos * d) / sin;
            double[] dArr4 = new double[4];
            while (i < 4) {
                dArr4[i] = (dArr3[i] * sin3) + (dArr[i] * sin2);
                i++;
            }
            return dArr4;
        }
        double[] dArr5 = new double[4];
        for (int i3 = 0; i3 < 4; i3++) {
            double d5 = dArr[i3];
            dArr5[i3] = x81uH1X.LjzdkTaiR(dArr3[i3], d5, d, d5);
        }
        for (int i4 = 0; i4 < 4; i4++) {
            double d6 = dArr5[i4];
            d3 += d6 * d6;
        }
        double sqrt = Math.sqrt(d3);
        double[] dArr6 = new double[4];
        while (i < 4) {
            dArr6[i] = dArr5[i] / sqrt;
            i++;
        }
        return dArr6;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[LOOP:2: B:26:0x005b->B:53:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final l1lJDdG6 K9OlLG(ArrayList arrayList, long j, long j2) {
        boolean Ads_z;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            bDihOsQ CaRhJh1 = CaRhJh1(j, j2, (List) obj);
            if (CaRhJh1 != null) {
                arrayList2.add(CaRhJh1);
            }
        }
        if (arrayList2.isEmpty()) {
            return BZ0Z9V.f6rOkeW;
        }
        bDihOsQ bdihosq = (bDihOsQ) BVWVeKmIb.K54fJgGL(arrayList2);
        if (!arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                if (((bDihOsQ) obj2).f6rOkeW.ETXmI != d24Zke.HOLD) {
                    if (!arrayList2.isEmpty()) {
                        int size3 = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            bDihOsQ bdihosq2 = (bDihOsQ) obj3;
                            AXn6vn2N aXn6vn2N = bdihosq2.f6rOkeW;
                            AXn6vn2N aXn6vn2N2 = bdihosq2.whjgU;
                            if (aXn6vn2N.AAWjF6fH == j && aXn6vn2N2.AAWjF6fH == j2) {
                                AXn6vn2N aXn6vn2N3 = bdihosq.f6rOkeW;
                                d24Zke d24zke = aXn6vn2N3.ETXmI;
                                if (d24zke == aXn6vn2N.ETXmI) {
                                    Ads_z = true;
                                    switch (Izr3jepI.f6rOkeW[d24zke.ordinal()]) {
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                            if (Ads_z) {
                                                break;
                                            }
                                        case 5:
                                            if (EffectDef_kpF3wsvz.efpUr(aXn6vn2N3.LyrUgTu, aXn6vn2N.LyrUgTu) && EffectDef_kpF3wsvz.efpUr(bdihosq.whjgU.yzolvGg, aXn6vn2N2.yzolvGg) && aXn6vn2N3.wZgCypW == aXn6vn2N.wZgCypW) {
                                                if (Ads_z) {
                                                }
                                            }
                                            break;
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 9:
                                        case 10:
                                            Ads_z = EffectDef_kpF3wsvz.efpUr(aXn6vn2N3.K9OlLG, aXn6vn2N.K9OlLG);
                                            if (Ads_z) {
                                            }
                                            break;
                                        default:
                                            Analytics_hLre3N.ADIKda();
                                            return null;
                                    }
                                }
                                Ads_z = false;
                                if (Ads_z) {
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                int size4 = arrayList2.size();
                                while (i < size4) {
                                    Object obj4 = arrayList2.get(i);
                                    i++;
                                    bDihOsQ bdihosq3 = (bDihOsQ) obj4;
                                    if (bdihosq3.f6rOkeW.ETXmI != d24Zke.LINEAR || bdihosq3.f6rOkeW()) {
                                        return sHG9lP.f6rOkeW;
                                    }
                                }
                            }
                            return iT4V1J.f6rOkeW;
                        }
                    }
                    return new h8L56OI(bdihosq.f6rOkeW, bdihosq.whjgU);
                }
            }
        }
        return new h8L56OI(bdihosq.f6rOkeW, bdihosq.whjgU);
    }

    public static TIe1hOChq LjzdkTaiR(wrznDVW wrzndvw, yNf4kkN ynf4kkn) {
        LRzXLP lRzXLP;
        Object obj;
        List list;
        wrzndvw.getClass();
        Object obj2 = null;
        if (ynf4kkn == null || (lRzXLP = ynf4kkn.K9OlLG) == null) {
            return null;
        }
        Iterator it = wrzndvw.wZgCypW.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((l7wYZH) obj).f6rOkeW, lRzXLP.f6rOkeW)) {
                break;
            }
        }
        l7wYZH l7wyzh = (l7wYZH) obj;
        if (l7wyzh == null || (list = l7wyzh.ezDzCv6) == null) {
            return null;
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((TIe1hOChq) next).f6rOkeW.size() >= 2) {
                obj2 = next;
                break;
            }
        }
        return (TIe1hOChq) obj2;
    }

    public static final ArrayList LyrUgTu(long j, long j2, int i) {
        long j3 = j2 - j;
        long BeCsUfuE = EffectDef_p54LN8d.BeCsUfuE(i, 1L, j3 < 1 ? 1L : j3);
        wGMl1V wgml1v = BeCsUfuE <= Long.MIN_VALUE ? wGMl1V.ETXmI : new wGMl1V(1L, BeCsUfuE - 1);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(wgml1v, 10));
        Iterator it = wgml1v.iterator();
        while (true) {
            CPxmJiHS cPxmJiHS = (CPxmJiHS) it;
            if (!cPxmJiHS.QVd7WzeM) {
                return arrayList;
            }
            arrayList.add(Long.valueOf(((cPxmJiHS.nextLong() * j3) / BeCsUfuE) + j));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static wrznDVW M2b6zB(long j, long j2) {
        return new wrznDVW("text_" + System.currentTimeMillis(), "", rMiNPd.TEXT, new yNf4kkN("KeyflawX Text", 48.0f, 4294967295L, 0L, TimelineKeyframeEngine.ezDzCv6, gchGcLaB.NORMAL, FvyDl.CENTER, 500.0f, 300.0f, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, 2096664), new m9fuUr(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2016), false, null, j, j + j2, null, null, false, false, false, null, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, false, null, 2096736);
    }

    public static double[] NypfFTf(H2ruV h2ruV) {
        h2ruV.getClass();
        double w1oFEcp8 = w1oFEcp8(h2ruV.f6rOkeW);
        double w1oFEcp82 = w1oFEcp8(h2ruV.whjgU);
        double w1oFEcp83 = w1oFEcp8(h2ruV.ezDzCv6);
        return BeCsUfuE(BeCsUfuE(new double[]{0.0d, 0.0d, Math.sin(w1oFEcp83), Math.cos(w1oFEcp83)}, new double[]{0.0d, Math.sin(w1oFEcp82), 0.0d, Math.cos(w1oFEcp82)}), new double[]{Math.sin(w1oFEcp8), 0.0d, 0.0d, Math.cos(w1oFEcp8)});
    }

    public static int Nz1TwXGk(long j, List list) {
        int size = list.size() - 1;
        int i = 0;
        int i2 = -1;
        while (i <= size) {
            int i3 = (i + size) >>> 1;
            if (((AXn6vn2N) list.get(i3)).AAWjF6fH <= j) {
                i = i3 + 1;
                i2 = i3;
            } else {
                size = i3 - 1;
            }
        }
        return i2;
    }

    public static H2ruV OR3ZV9Ue(H2ruV h2ruV, H2ruV h2ruV2) {
        return new H2ruV(JYycKj(h2ruV.f6rOkeW, h2ruV2.f6rOkeW), JYycKj(h2ruV.whjgU, h2ruV2.whjgU), JYycKj(h2ruV.ezDzCv6, h2ruV2.ezDzCv6));
    }

    public static wrznDVW QsFrG(long j, float f, float f2, long j2, long j3) {
        return new wrznDVW("solid_" + System.currentTimeMillis(), "Solid Color", rMiNPd.SOLID, new osrqzj57(j, f, f2, null), new m9fuUr(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2016), false, null, j2, j2 + j3, null, null, false, false, false, null, null, null, null, null, false, null, 2096736);
    }

    public static Object RJNeFuOXC(rE0U8N re0u8n, List list, int i, OeH2scV0n oeH2scV0n) {
        int i2;
        re0u8n.getClass();
        list.getClass();
        if (1 > i || i >= 7) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((tSE6O) it.next()).f6rOkeW));
        }
        List kpJ6UDC = BVWVeKmIb.kpJ6UDC(arrayList);
        if (!kpJ6UDC.equals(oq9Xze3p.w1oFEcp8(0, 1)) && !kpJ6UDC.equals(oq9Xze3p.w1oFEcp8(0, 1, 2)) && !kpJ6UDC.equals(oq9Xze3p.w1oFEcp8(0, 1, 2, 3, 4))) {
            Analytics_hLre3N.wZgCypW("All touched caller attribute layouts required");
            return null;
        }
        Integer num = 2978;
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(36006, 36007, 2978, 35725, 34964, 34965, 34016, 2932, 2930, 2885, 2886, 32969, 32968, 32971, 32970, 32777, 34877, 3107);
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(w1oFEcp8, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        Iterator it2 = w1oFEcp8.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            Iterator it3 = it2;
            int intValue = ((Number) next).intValue();
            Integer num2 = num;
            if (intValue != 2978 && intValue != 3107) {
                i2 = 1;
                linkedHashMap.put(next, re0u8n.l844Z(intValue, i2));
                num = num2;
                it2 = it3;
            }
            i2 = 4;
            linkedHashMap.put(next, re0u8n.l844Z(intValue, i2));
            num = num2;
            it2 = it3;
        }
        Integer num3 = num;
        List<DataModel_yluye> w1oFEcp82 = oq9Xze3p.w1oFEcp8(new DataModel_yluye(2928, 2), new DataModel_yluye(3106, 4), new DataModel_yluye(2931, 1));
        int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(w1oFEcp82, 10));
        if (ABtCvv2 < 16) {
            ABtCvv2 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv2);
        for (DataModel_yluye yluyeVar : w1oFEcp82) {
            Object obj = yluyeVar.ADIKda;
            linkedHashMap2.put(obj, re0u8n.ezDzCv6(((Number) obj).intValue(), ((Number) yluyeVar.AAWjF6fH).intValue()));
        }
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8(3089, 3042, 2929, 2884);
        int ABtCvv3 = P70L5.ABtCvv(vughN.nRQYckxJL(w1oFEcp83, 10));
        if (ABtCvv3 < 16) {
            ABtCvv3 = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(ABtCvv3);
        for (Object obj2 : w1oFEcp83) {
            linkedHashMap3.put(obj2, Boolean.valueOf(re0u8n.HFMOOd6dn(((Number) obj2).intValue())));
        }
        int ABtCvv4 = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(ABtCvv4 >= 16 ? ABtCvv4 : 16);
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            tSE6O tse6o = (tSE6O) it4.next();
            linkedHashMap4.put(Integer.valueOf(tse6o.f6rOkeW), Boolean.valueOf(re0u8n.pCMOplmOO(tse6o.f6rOkeW)));
        }
        Integer ADIKda = re0u8n.ADIKda();
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, i);
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
        Iterator it5 = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it5;
            Iterator it6 = it5;
            if (!vga4y9fVar.QVd7WzeM) {
                break;
            }
            rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{vga4y9fVar.nextInt() + 33984}, null, 4);
            arrayList2.add(Integer.valueOf(re0u8n.l844Z(32873, 1)[0]));
            it5 = it6;
            linkedHashMap3 = linkedHashMap3;
        }
        LinkedHashMap linkedHashMap5 = linkedHashMap3;
        rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{33984}, null, 4);
        try {
            Object f6rOkeW = oeH2scV0n.f6rOkeW();
            rE0U8N.UgSSdblux(re0u8n, "bindFramebuffer", new int[]{IlzY9q(36006, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "bindRenderbuffer", new int[]{IlzY9q(36007, linkedHashMap)}, null, 4);
            if (ADIKda != null) {
                rE0U8N.UgSSdblux(re0u8n, "bindReadFramebuffer", new int[]{ADIKda.intValue()}, null, 4);
            }
            rE0U8N.UgSSdblux(re0u8n, "viewport", (int[]) P70L5.EdgpIq(num3, linkedHashMap), null, 4);
            rE0U8N.UgSSdblux(re0u8n, "useProgram", new int[]{IlzY9q(35725, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "blendFunction", new int[]{IlzY9q(32969, linkedHashMap), IlzY9q(32968, linkedHashMap), IlzY9q(32971, linkedHashMap), IlzY9q(32970, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "blendEquation", new int[]{IlzY9q(32777, linkedHashMap), IlzY9q(34877, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "depthFunction", new int[]{IlzY9q(2932, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "depthMask", new int[]{IlzY9q(2930, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "depthRange", null, (float[]) P70L5.EdgpIq(2928, linkedHashMap2), 2);
            rE0U8N.UgSSdblux(re0u8n, "cullFace", new int[]{IlzY9q(2885, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "frontFace", new int[]{IlzY9q(2886, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "colorMask", (int[]) P70L5.EdgpIq(3107, linkedHashMap), null, 4);
            rE0U8N.UgSSdblux(re0u8n, "clearColor", null, (float[]) P70L5.EdgpIq(3106, linkedHashMap2), 2);
            rE0U8N.UgSSdblux(re0u8n, "clearDepth", null, (float[]) P70L5.EdgpIq(2931, linkedHashMap2), 2);
            for (Map.Entry entry : linkedHashMap5.entrySet()) {
                rE0U8N.UgSSdblux(re0u8n, ((Boolean) entry.getValue()).booleanValue() ? "enable" : "disable", new int[]{((Number) entry.getKey()).intValue()}, null, 4);
            }
            Iterator it7 = list.iterator();
            while (it7.hasNext()) {
                tSE6O tse6o2 = (tSE6O) it7.next();
                tse6o2.f6rOkeW(re0u8n);
                rE0U8N.UgSSdblux(re0u8n, ((Boolean) P70L5.EdgpIq(Integer.valueOf(tse6o2.f6rOkeW), linkedHashMap4)).booleanValue() ? "enableAttribute" : "disableAttribute", new int[]{tse6o2.f6rOkeW}, null, 4);
            }
            rE0U8N.UgSSdblux(re0u8n, "bindBuffer", new int[]{34962, IlzY9q(34964, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "bindBuffer", new int[]{34963, IlzY9q(34965, linkedHashMap)}, null, 4);
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i3 < size) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                int i5 = i4 + 1;
                if (i4 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                int intValue2 = ((Number) obj3).intValue();
                rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{i4 + 33984}, null, 4);
                rE0U8N.UgSSdblux(re0u8n, "bindTexture", new int[]{3553, intValue2}, null, 4);
                i4 = i5;
            }
            rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{IlzY9q(34016, linkedHashMap)}, null, 4);
            return f6rOkeW;
        } catch (Throwable th) {
            ArrayList arrayList3 = arrayList2;
            rE0U8N.UgSSdblux(re0u8n, "bindFramebuffer", new int[]{IlzY9q(36006, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "bindRenderbuffer", new int[]{IlzY9q(36007, linkedHashMap)}, null, 4);
            if (ADIKda != null) {
                rE0U8N.UgSSdblux(re0u8n, "bindReadFramebuffer", new int[]{ADIKda.intValue()}, null, 4);
            }
            rE0U8N.UgSSdblux(re0u8n, "viewport", (int[]) P70L5.EdgpIq(num3, linkedHashMap), null, 4);
            rE0U8N.UgSSdblux(re0u8n, "useProgram", new int[]{IlzY9q(35725, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "blendFunction", new int[]{IlzY9q(32969, linkedHashMap), IlzY9q(32968, linkedHashMap), IlzY9q(32971, linkedHashMap), IlzY9q(32970, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "blendEquation", new int[]{IlzY9q(32777, linkedHashMap), IlzY9q(34877, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "depthFunction", new int[]{IlzY9q(2932, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "depthMask", new int[]{IlzY9q(2930, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "depthRange", null, (float[]) P70L5.EdgpIq(2928, linkedHashMap2), 2);
            rE0U8N.UgSSdblux(re0u8n, "cullFace", new int[]{IlzY9q(2885, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "frontFace", new int[]{IlzY9q(2886, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "colorMask", (int[]) P70L5.EdgpIq(3107, linkedHashMap), null, 4);
            rE0U8N.UgSSdblux(re0u8n, "clearColor", null, (float[]) P70L5.EdgpIq(3106, linkedHashMap2), 2);
            rE0U8N.UgSSdblux(re0u8n, "clearDepth", null, (float[]) P70L5.EdgpIq(2931, linkedHashMap2), 2);
            for (Map.Entry entry2 : linkedHashMap5.entrySet()) {
                rE0U8N.UgSSdblux(re0u8n, ((Boolean) entry2.getValue()).booleanValue() ? "enable" : "disable", new int[]{((Number) entry2.getKey()).intValue()}, null, 4);
            }
            Iterator it8 = list.iterator();
            while (it8.hasNext()) {
                tSE6O tse6o3 = (tSE6O) it8.next();
                tse6o3.f6rOkeW(re0u8n);
                rE0U8N.UgSSdblux(re0u8n, ((Boolean) P70L5.EdgpIq(Integer.valueOf(tse6o3.f6rOkeW), linkedHashMap4)).booleanValue() ? "enableAttribute" : "disableAttribute", new int[]{tse6o3.f6rOkeW}, null, 4);
            }
            rE0U8N.UgSSdblux(re0u8n, "bindBuffer", new int[]{34962, IlzY9q(34964, linkedHashMap)}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "bindBuffer", new int[]{34963, IlzY9q(34965, linkedHashMap)}, null, 4);
            int size2 = arrayList3.size();
            int i6 = 0;
            int i7 = 0;
            while (i6 < size2) {
                ArrayList arrayList4 = arrayList3;
                Object obj4 = arrayList4.get(i6);
                i6++;
                int Ads_i8 = i7 + 1;
                if (i7 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                int intValue3 = ((Number) obj4).intValue();
                rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{i7 + 33984}, null, 4);
                rE0U8N.UgSSdblux(re0u8n, "bindTexture", new int[]{3553, intValue3}, null, 4);
                arrayList3 = arrayList4;
                i7 = Ads_i8;
            }
            rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{IlzY9q(34016, linkedHashMap)}, null, 4);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:296:0x00ee, code lost:
    
        if (r8.QVd7WzeM == defpackage.TimelineKeyframeEngine.ezDzCv6) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00de, code lost:
    
        if (r8.QVd7WzeM == defpackage.TimelineKeyframeEngine.ezDzCv6) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0523 A[LOOP:17: B:248:0x0521->B:249:0x0523, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x053a A[LOOP:16: B:241:0x04d5->B:253:0x053a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0546 A[EDGE_INSN: B:254:0x0546->B:255:0x0546 BREAK  A[LOOP:16: B:241:0x04d5->B:253:0x053a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x07c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x07f5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x07fc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0805  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0854 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x07f8  */
    /* JADX WARN: Type inference failed for: r2v29, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static RURXC UhKhm3qDn(inNtt inntt, m9fuUr m9fuur, m9fuUr m9fuur2, gxyqcTMAJ gxyqctmaj, gxyqcTMAJ gxyqctmaj2, float f, float f2, b828m b828mVar, boolean Ads_z, long j) {
        DataModel_yluye yluyeVar;
        pHeEm0 pheem0;
        boolean z2;
        boolean z3;
        List list;
        int i;
        List list2;
        PoseTrack_BwRocq bwRocq;
        m9fuUr m9fuur3;
        m9fuUr m9fuur4;
        boolean Ads_z4;
        List<AXn6vn2N> list3;
        List ABtCvv;
        m9fuUr m9fuur5;
        m9fuUr m9fuur6;
        m9fuUr m9fuur7;
        m9fuUr m9fuur8;
        boolean isEmpty;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z5;
        int i2;
        pHeEm0 pheem02;
        AXn6vn2N aXn6vn2N;
        boolean z6;
        AXn6vn2N f6rOkeW;
        long j2;
        int i3;
        float[] fArr;
        int i4;
        List list4 = inntt.pCMOplmOO;
        List list5 = inntt.l844Z;
        List list6 = inntt.ul9uLJUM;
        List<AXn6vn2N> list7 = inntt.UgSSdblux;
        List list8 = inntt.HFMOOd6dn;
        float f3 = m9fuur2.QVd7WzeM;
        float f4 = m9fuur2.AAWjF6fH;
        float f5 = m9fuur2.l844Z;
        if ((j8bBm6Bc(gxyqctmaj) && j8bBm6Bc(gxyqctmaj2)) || !lfEweIeJ(gxyqctmaj) || !lfEweIeJ(gxyqctmaj2)) {
            List nRQYckxJL = nRQYckxJL(m9fuur2.f6rOkeW - m9fuur.f6rOkeW, inntt.f6rOkeW);
            List nRQYckxJL2 = nRQYckxJL(m9fuur2.whjgU - m9fuur.whjgU, inntt.whjgU);
            List nRQYckxJL3 = nRQYckxJL(m9fuur2.ADIKda - m9fuur.ADIKda, inntt.ezDzCv6);
            List nRQYckxJL4 = nRQYckxJL(f5 - m9fuur.l844Z, list7);
            List nRQYckxJL5 = nRQYckxJL(f4 - m9fuur.AAWjF6fH, list6);
            List nRQYckxJL6 = nRQYckxJL(f3 - m9fuur.QVd7WzeM, list5);
            float f6 = m9fuur.ezDzCv6;
            List vm8bbaTX = vm8bbaTX(f6 == TimelineKeyframeEngine.ezDzCv6 ? 1.0f : m9fuur2.ezDzCv6 / f6, list8);
            float UI_f7 = m9fuur.ul9uLJUM;
            return new RURXC(inNtt.f6rOkeW(inntt, nRQYckxJL, nRQYckxJL2, nRQYckxJL3, nRQYckxJL5, nRQYckxJL6, nRQYckxJL4, vm8bbaTX, vm8bbaTX(UI_f7 != TimelineKeyframeEngine.ezDzCv6 ? m9fuur2.ul9uLJUM / UI_f7 : 1.0f, list4)), m9fuur2, Ads_z);
        }
        pHeEm0 pheem03 = new pHeEm0(gxyqctmaj, gxyqctmaj2, m9fuur, f, f2, b828mVar, j < 1 ? 1L : j);
        List<AXn6vn2N> ul9uLJUM = pheem03.ul9uLJUM(inntt, 0);
        List<AXn6vn2N> ul9uLJUM2 = pheem03.ul9uLJUM(inntt, 1);
        if (!ul9uLJUM.isEmpty()) {
            for (AXn6vn2N aXn6vn2N2 : ul9uLJUM) {
                if (aXn6vn2N2.qLct9R1Ik != null || aXn6vn2N2.rj2oTU != null) {
                    break;
                }
            }
        }
        if (!ul9uLJUM2.isEmpty()) {
            for (AXn6vn2N aXn6vn2N3 : ul9uLJUM2) {
                if (aXn6vn2N3.qLct9R1Ik == null && aXn6vn2N3.rj2oTU == null) {
                }
                mVr0MH Nz1TwXGk = EffectDef_Vc02bE4.Nz1TwXGk(ul9uLJUM, ul9uLJUM2);
                yluyeVar = new DataModel_yluye(Nz1TwXGk.f6rOkeW, Nz1TwXGk.whjgU);
            }
        }
        yluyeVar = new DataModel_yluye(ul9uLJUM, ul9uLJUM2);
        List list9 = (List) yluyeVar.ADIKda;
        List list10 = (List) yluyeVar.AAWjF6fH;
        gxyqcTMAJ gxyqctmaj3 = pheem03.whjgU;
        gxyqcTMAJ gxyqctmaj4 = pheem03.f6rOkeW;
        if (gxyqctmaj4 != null) {
            m9fuUr m9fuur9 = gxyqctmaj4.f6rOkeW;
            if (m9fuur9.AAWjF6fH == TimelineKeyframeEngine.ezDzCv6) {
            }
            Net_bTOPMZH btopmzh = new Net_bTOPMZH(inntt);
            List list11 = (List) btopmzh.LyrUgTu;
            List list12 = (List) btopmzh.yzolvGg;
            List list13 = (List) btopmzh.ETXmI;
            int i5 = 1;
            List w1oFEcp8 = oq9Xze3p.w1oFEcp8(list13, list12, list11);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : w1oFEcp8) {
                if (!((List) obj).isEmpty()) {
                    arrayList3.add(obj);
                }
            }
            isEmpty = arrayList3.isEmpty();
            iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
            if (isEmpty) {
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList3.size();
                iSrlW8ZYG isrlw8zyg2 = isrlw8zyg;
                int i6 = 0;
                while (i6 < size) {
                    Object obj2 = arrayList3.get(i6);
                    int i7 = i6 + 1;
                    int Ads_i8 = size;
                    List list14 = (List) obj2;
                    List list15 = list4;
                    ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(list14, 10));
                    Iterator it = list14.iterator();
                    while (it.hasNext()) {
                        arrayList5.add(Long.valueOf(((AXn6vn2N) it.next()).AAWjF6fH));
                        list5 = list5;
                    }
                    kD6XDyk.rinpGNjq6(arrayList5, arrayList4);
                    i6 = i7;
                    size = Ads_i8;
                    list4 = list15;
                }
                list = list4;
                List list16 = list5;
                List kpJ6UDC = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList4)));
                DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                long longValue = ((Number) BVWVeKmIb.K54fJgGL(kpJ6UDC)).longValue();
                m9fuUr m9fuur10 = gxyqctmaj4 != null ? gxyqctmaj4.f6rOkeW : null;
                m9fuUr m9fuur11 = gxyqctmaj3 != null ? gxyqctmaj3.f6rOkeW : null;
                m9fuUr m9fuur12 = pheem03.ezDzCv6;
                eyVXRY.ADIKda = new float[]{(VqSO4Lt(list13, longValue, m9fuur12.AAWjF6fH) + (m9fuur10 != null ? m9fuur10.AAWjF6fH : TimelineKeyframeEngine.ezDzCv6)) - (m9fuur11 != null ? m9fuur11.AAWjF6fH : TimelineKeyframeEngine.ezDzCv6), (VqSO4Lt(list12, longValue, m9fuur12.QVd7WzeM) + (m9fuur10 != null ? m9fuur10.QVd7WzeM : TimelineKeyframeEngine.ezDzCv6)) - (m9fuur11 != null ? m9fuur11.QVd7WzeM : TimelineKeyframeEngine.ezDzCv6), (VqSO4Lt(list11, longValue, m9fuur12.l844Z) + (m9fuur10 != null ? m9fuur10.l844Z : TimelineKeyframeEngine.ezDzCv6)) - (m9fuur11 != null ? m9fuur11.l844Z : TimelineKeyframeEngine.ezDzCv6)};
                ArrayList arrayList6 = new ArrayList(kpJ6UDC.size());
                ArrayList arrayList7 = new ArrayList(kpJ6UDC.size());
                arrayList6.add(pHeEm0.HFMOOd6dn(pheem03, btopmzh, eyVXRY, ((Number) BVWVeKmIb.K54fJgGL(kpJ6UDC)).longValue()));
                int size2 = kpJ6UDC.size() - 1;
                int UI_i9 = 0;
                while (UI_i9 < size2) {
                    long longValue2 = ((Number) kpJ6UDC.get(UI_i9)).longValue();
                    int i10 = UI_i9 + 1;
                    List list17 = list11;
                    long longValue3 = ((Number) kpJ6UDC.get(i10)).longValue();
                    List list18 = list12;
                    List[] listArr = new List[3];
                    listArr[0] = list13;
                    listArr[i5] = list18;
                    listArr[2] = list17;
                    Iterator it2 = oq9Xze3p.w1oFEcp8(listArr).iterator();
                    if (!it2.hasNext()) {
                        Analytics_hLre3N.yzolvGg();
                        return null;
                    }
                    List list19 = (List) it2.next();
                    float f8 = TimelineKeyframeEngine.ezDzCv6;
                    float abs = Math.abs(VqSO4Lt(list19, longValue3, TimelineKeyframeEngine.ezDzCv6) - VqSO4Lt(list19, longValue2, TimelineKeyframeEngine.ezDzCv6));
                    while (it2.hasNext()) {
                        int i11 = size2;
                        List list20 = (List) it2.next();
                        abs = Math.max(abs, Math.abs(VqSO4Lt(list20, longValue3, f8) - VqSO4Lt(list20, longValue2, f8)));
                        size2 = i11;
                        f8 = TimelineKeyframeEngine.ezDzCv6;
                    }
                    int i12 = size2;
                    List list21 = list6;
                    List list22 = list7;
                    ArrayList LyrUgTu2 = LyrUgTu(longValue2, longValue3, Math.max((int) EffectDef_p54LN8d.BeCsUfuE((longValue3 - longValue2) / pheem03.HFMOOd6dn, 1L, 64L), EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(abs / 30.0f), i5, Token.CATCH)));
                    if (wZgCypW(arrayList3, longValue2, longValue3)) {
                        Long l = (Long) BVWVeKmIb.NrZbcH(LyrUgTu2);
                        if (l != null) {
                            longValue2 = l.longValue();
                        }
                        long j3 = longValue3 - 1;
                        if (longValue2 < j3) {
                            LyrUgTu2 = BVWVeKmIb.Iae6nVod2(LyrUgTu2, Long.valueOf(j3));
                        }
                    }
                    ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(LyrUgTu2, 10));
                    int i13 = 0;
                    for (int size3 = LyrUgTu2.size(); i13 < size3; size3 = size3) {
                        Object obj3 = LyrUgTu2.get(i13);
                        i13++;
                        long longValue4 = ((Number) obj3).longValue();
                        arrayList8.add(new DataModel_yluye(Long.valueOf(longValue4), pHeEm0.HFMOOd6dn(pheem03, btopmzh, eyVXRY, longValue4)));
                    }
                    arrayList7.add(arrayList8);
                    arrayList6.add(pHeEm0.HFMOOd6dn(pheem03, btopmzh, eyVXRY, longValue3));
                    list6 = list21;
                    list11 = list17;
                    UI_i9 = i10;
                    list12 = list18;
                    list7 = list22;
                    size2 = i12;
                    i5 = 1;
                }
                List list23 = list12;
                List list24 = list11;
                List list25 = list6;
                List list26 = list7;
                ArrayList arrayList9 = new ArrayList(3);
                for (int i14 = 0; i14 < 3; i14++) {
                    arrayList9.add(new ArrayList(kpJ6UDC.size()));
                }
                List w1oFEcp82 = oq9Xze3p.w1oFEcp8(list13, list23, list24);
                int size4 = kpJ6UDC.size();
                int i15 = 0;
                AXn6vn2N aXn6vn2N4 = null;
                while (true) {
                    if (i15 >= size4) {
                        break;
                    }
                    long longValue5 = ((Number) kpJ6UDC.get(i15)).longValue();
                    ArrayList arrayList10 = new ArrayList(3);
                    int i16 = 0;
                    for (int i17 = 3; i16 < i17; i17 = 3) {
                        AXn6vn2N f6rOkeW2 = AXn6vn2N.f6rOkeW(qLct9R1Ik((List) w1oFEcp82.get(i16), arrayList3, longValue5), null, 0L, ((float[]) arrayList6.get(i15))[i16], null, null, null, 0, null, null, null, null, 2043);
                        if (aXn6vn2N4 != null) {
                            f6rOkeW2 = AXn6vn2N.f6rOkeW(f6rOkeW2, null, 0L, TimelineKeyframeEngine.ezDzCv6, null, aXn6vn2N4.yzolvGg, null, 0, null, null, null, null, 2031);
                        }
                        arrayList10.add(f6rOkeW2);
                        i16++;
                    }
                    if (i15 == kpJ6UDC.size() - 1) {
                        for (int i18 = 0; i18 < 3; i18++) {
                            ((Collection) arrayList9.get(i18)).add(arrayList10.get(i18));
                        }
                    } else {
                        int i19 = i15 + 1;
                        long longValue6 = ((Number) kpJ6UDC.get(i19)).longValue();
                        List list27 = kpJ6UDC;
                        l1lJDdG6 K9OlLG2 = K9OlLG(arrayList3, longValue5, longValue6);
                        List list28 = list25;
                        keVpa yzolvGg2 = Timeline_xc1.yzolvGg();
                        List list29 = w1oFEcp82;
                        int i20 = size4;
                        pHeEm0 pheem04 = pheem03;
                        yzolvGg2.add(new DataModel_yluye(Long.valueOf(longValue5), arrayList6.get(i15)));
                        Object obj4 = arrayList7.get(i15);
                        obj4.getClass();
                        yzolvGg2.addAll((Collection) obj4);
                        yzolvGg2.add(new DataModel_yluye(Long.valueOf(longValue6), arrayList6.get(i19)));
                        keVpa AAWjF6fH2 = Timeline_xc1.AAWjF6fH(yzolvGg2);
                        if (K9OlLG2 instanceof sHG9lP) {
                            arrayList = arrayList6;
                            arrayList2 = arrayList7;
                        } else {
                            DataModel_yluye yluyeVar2 = (DataModel_yluye) BVWVeKmIb.K54fJgGL(AAWjF6fH2);
                            long longValue7 = ((Number) yluyeVar2.ADIKda).longValue();
                            Object obj5 = yluyeVar2.AAWjF6fH;
                            obj5.getClass();
                            float[] fArr2 = (float[]) obj5;
                            DataModel_yluye yluyeVar3 = (DataModel_yluye) BVWVeKmIb.Kw4VCW3(AAWjF6fH2);
                            arrayList = arrayList6;
                            long longValue8 = ((Number) yluyeVar3.ADIKda).longValue();
                            Object obj6 = yluyeVar3.AAWjF6fH;
                            obj6.getClass();
                            float[] fArr3 = (float[]) obj6;
                            arrayList2 = arrayList7;
                            float Ads_f9 = longValue8 - longValue7;
                            Iterable rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(1, AAWjF6fH2.l844Z() - 1);
                            if (!(rinpGNjq6 instanceof Collection) || !((Collection) rinpGNjq6).isEmpty()) {
                                Iterator it3 = rinpGNjq6.iterator();
                                while (true) {
                                    vga4y9f vga4y9fVar = (vga4y9f) it3;
                                    Iterator it4 = it3;
                                    if (!vga4y9fVar.QVd7WzeM) {
                                        break;
                                    }
                                    DataModel_yluye yluyeVar4 = (DataModel_yluye) AAWjF6fH2.get(vga4y9fVar.nextInt());
                                    long longValue9 = ((Number) yluyeVar4.ADIKda).longValue();
                                    Object obj7 = yluyeVar4.AAWjF6fH;
                                    obj7.getClass();
                                    float[] fArr4 = (float[]) obj7;
                                    float f10 = Ads_f9;
                                    float f11 = (longValue9 - longValue7) / f10;
                                    if (K9OlLG2 instanceof h8L56OI) {
                                        h8L56OI h8l56oi = (h8L56OI) K9OlLG2;
                                        j2 = longValue7;
                                        f11 = DepthMeshTextureRenderer.nccOKIk2y(h8l56oi.f6rOkeW, h8l56oi.whjgU, f11);
                                    } else {
                                        j2 = longValue7;
                                        if (K9OlLG2.equals(BZ0Z9V.f6rOkeW)) {
                                            i3 = 3;
                                            f11 = TimelineKeyframeEngine.ezDzCv6;
                                            fArr = new float[i3];
                                            i4 = 0;
                                            while (i4 < i3) {
                                                float f12 = fArr2[i4];
                                                int DataModel_i21 = i4;
                                                fArr[DataModel_i21] = v9PYFr2V.whjgU(fArr3[DataModel_i21], f12, f11, f12);
                                                i4 = DataModel_i21 + 1;
                                                i3 = 3;
                                            }
                                            if (pHeEm0.ADIKda(fArr, fArr4)) {
                                                break;
                                            }
                                            it3 = it4;
                                            longValue7 = j2;
                                            Ads_f9 = f10;
                                        }
                                    }
                                    i3 = 3;
                                    fArr = new float[i3];
                                    i4 = 0;
                                    while (i4 < i3) {
                                    }
                                    if (pHeEm0.ADIKda(fArr, fArr4)) {
                                    }
                                }
                            }
                            z5 = true;
                            i2 = 0;
                            while (i2 < 3) {
                                Collection collection = (Collection) arrayList9.get(i2);
                                if (!z5) {
                                    f6rOkeW = AXn6vn2N.f6rOkeW((AXn6vn2N) arrayList10.get(i2), null, 0L, TimelineKeyframeEngine.ezDzCv6, d24Zke.LINEAR, null, null, 0, null, null, null, null, 2039);
                                    z6 = z5;
                                } else if (K9OlLG2 instanceof h8L56OI) {
                                    AXn6vn2N aXn6vn2N5 = (AXn6vn2N) arrayList10.get(i2);
                                    AXn6vn2N aXn6vn2N6 = ((h8L56OI) K9OlLG2).f6rOkeW;
                                    z6 = z5;
                                    f6rOkeW = AXn6vn2N.f6rOkeW(aXn6vn2N5, null, 0L, TimelineKeyframeEngine.ezDzCv6, aXn6vn2N6.ETXmI, null, aXn6vn2N6.LyrUgTu, aXn6vn2N6.wZgCypW, aXn6vn2N6.K9OlLG, null, null, null, 1815);
                                } else {
                                    z6 = z5;
                                    f6rOkeW = K9OlLG2 instanceof iT4V1J ? AXn6vn2N.f6rOkeW((AXn6vn2N) arrayList10.get(i2), null, 0L, TimelineKeyframeEngine.ezDzCv6, d24Zke.LINEAR, null, null, 0, null, null, null, null, 2039) : (AXn6vn2N) arrayList10.get(i2);
                                }
                                collection.add(f6rOkeW);
                                i2++;
                                z5 = z6;
                            }
                            if (z5) {
                                int NypfFTf = oq9Xze3p.NypfFTf(AAWjF6fH2);
                                pheem02 = pheem04;
                                IAygZ iAygZ = new IAygZ(wZgCypW(arrayList3, longValue5, longValue6), NypfFTf, pheem02, AAWjF6fH2);
                                ArrayList arrayList11 = new ArrayList();
                                int i22 = 0;
                                while (i22 < NypfFTf) {
                                    int i23 = i22 + 1;
                                    while (i23 < NypfFTf) {
                                        int i24 = i23 + 1;
                                        if (!((Boolean) iAygZ.invoke(Integer.valueOf(i22), Integer.valueOf(i24))).booleanValue()) {
                                            break;
                                        }
                                        i23 = i24;
                                    }
                                    if (i23 < NypfFTf) {
                                        arrayList11.add(Integer.valueOf(i23));
                                    }
                                    i22 = i23;
                                }
                                int size5 = arrayList11.size();
                                int i25 = 0;
                                while (i25 < size5) {
                                    Object obj8 = arrayList11.get(i25);
                                    i25++;
                                    DataModel_yluye yluyeVar5 = (DataModel_yluye) AAWjF6fH2.get(((Number) obj8).intValue());
                                    long longValue10 = ((Number) yluyeVar5.ADIKda).longValue();
                                    Object obj9 = yluyeVar5.AAWjF6fH;
                                    obj9.getClass();
                                    float[] fArr5 = (float[]) obj9;
                                    for (int i26 = 0; i26 < 3; i26++) {
                                        ((Collection) arrayList9.get(i26)).add(new AXn6vn2N(null, longValue10, fArr5[i26], null, null, null, 0, null, null, null, null, 2041));
                                    }
                                }
                                aXn6vn2N = null;
                            } else {
                                h8L56OI h8l56oi2 = K9OlLG2 instanceof h8L56OI ? (h8L56OI) K9OlLG2 : null;
                                aXn6vn2N = h8l56oi2 != null ? h8l56oi2.whjgU : null;
                                pheem02 = pheem04;
                            }
                            pheem03 = pheem02;
                            arrayList7 = arrayList2;
                            i15 = i19;
                            list25 = list28;
                            w1oFEcp82 = list29;
                            size4 = i20;
                            arrayList6 = arrayList;
                            aXn6vn2N4 = aXn6vn2N;
                            kpJ6UDC = list27;
                        }
                        z5 = false;
                        i2 = 0;
                        while (i2 < 3) {
                        }
                        if (z5) {
                        }
                        pheem03 = pheem02;
                        arrayList7 = arrayList2;
                        i15 = i19;
                        list25 = list28;
                        w1oFEcp82 = list29;
                        size4 = i20;
                        arrayList6 = arrayList;
                        aXn6vn2N4 = aXn6vn2N;
                        kpJ6UDC = list27;
                    }
                }
                pHeEm0 pheem05 = pheem03;
                List w1oFEcp83 = oq9Xze3p.w1oFEcp8(Boolean.valueOf(list25.isEmpty()), Boolean.valueOf(list16.isEmpty()), Boolean.valueOf(list26.isEmpty()));
                iSrlW8ZYG isrlw8zyg3 = pHeEm0.UgSSdblux(w1oFEcp83, arrayList9, 0) ? isrlw8zyg2 : (List) arrayList9.get(0);
                List list30 = pHeEm0.UgSSdblux(w1oFEcp83, arrayList9, 1) ? isrlw8zyg2 : (List) arrayList9.get(1);
                if (!pHeEm0.UgSSdblux(w1oFEcp83, arrayList9, 2)) {
                    isrlw8zyg2 = (List) arrayList9.get(2);
                }
                z3 = true;
                z2 = false;
                pheem0 = pheem05;
                bwRocq = new PoseTrack_BwRocq((List) isrlw8zyg3, list30, (List) isrlw8zyg2, m9fuUr.f6rOkeW(m9fuur2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, pHeEm0.l844Z(arrayList9, w1oFEcp83, 2, f5), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, pHeEm0.l844Z(arrayList9, w1oFEcp83, 0, f4), pHeEm0.l844Z(arrayList9, w1oFEcp83, 1, f3), 495));
            } else {
                bwRocq = new PoseTrack_BwRocq((List) isrlw8zyg, (List) isrlw8zyg, (List) isrlw8zyg, m9fuur2);
                z2 = false;
                z3 = true;
                pheem0 = pheem03;
                list = list4;
            }
            i = 10;
            float f13 = ((gxyqctmaj != null || (m9fuur8 = gxyqctmaj.f6rOkeW) == null) ? 1.0f : m9fuur8.ezDzCv6) / ((gxyqctmaj2 != null || (m9fuur7 = gxyqctmaj2.f6rOkeW) == null) ? 1.0f : m9fuur7.ezDzCv6);
            float f14 = (gxyqctmaj != null || (m9fuur6 = gxyqctmaj.f6rOkeW) == null) ? 1.0f : m9fuur6.ul9uLJUM;
            if (gxyqctmaj2 != null && (m9fuur5 = gxyqctmaj2.f6rOkeW) != null) {
                r16 = m9fuur5.ul9uLJUM;
            }
            float f15 = f14 / r16;
            Ads_z4 = (!Ads_z || ((Math.abs(f13 - f15) > (Math.abs(f13) * 1.0E-5f) ? 1 : (Math.abs(f13 - f15) == (Math.abs(f13) * 1.0E-5f) ? 0 : -1)) <= 0 ? z3 : z2)) ? z2 : z3;
            if (Ads_z4) {
                list3 = list8;
                ABtCvv = new ArrayList(vughN.nRQYckxJL(list3, i));
                for (AXn6vn2N aXn6vn2N7 : list3) {
                    ABtCvv.add(AXn6vn2N.f6rOkeW(aXn6vn2N7, EffectDef_yk.UhKhm3qDn(), 0L, aXn6vn2N7.QVd7WzeM * f15, null, null, null, 0, null, null, null, null, 2042));
                }
            } else {
                list3 = list8;
                ABtCvv = ABtCvv(f15, list);
            }
            return new RURXC(inNtt.f6rOkeW(inntt, list9, list10, pheem0.ul9uLJUM(inntt, 2), (List) bwRocq.ADIKda, (List) bwRocq.AAWjF6fH, (List) bwRocq.QVd7WzeM, ABtCvv(f13, list3), ABtCvv), (m9fuUr) bwRocq.ETXmI, (!Ads_z || Ads_z4) ? z3 : z2);
        }
        if (gxyqctmaj3 != null) {
            m9fuUr m9fuur13 = gxyqctmaj3.f6rOkeW;
            if (m9fuur13.AAWjF6fH == TimelineKeyframeEngine.ezDzCv6) {
            }
            Net_bTOPMZH btopmzh2 = new Net_bTOPMZH(inntt);
            List list112 = (List) btopmzh2.LyrUgTu;
            List list122 = (List) btopmzh2.yzolvGg;
            List list132 = (List) btopmzh2.ETXmI;
            int UI_i52 = 1;
            List w1oFEcp84 = oq9Xze3p.w1oFEcp8(list132, list122, list112);
            ArrayList arrayList32 = new ArrayList();
            while (r14.hasNext()) {
            }
            isEmpty = arrayList32.isEmpty();
            iSrlW8ZYG isrlw8zyg4 = iSrlW8ZYG.ADIKda;
            if (isEmpty) {
            }
            i = 10;
            float f132 = ((gxyqctmaj != null || (m9fuur8 = gxyqctmaj.f6rOkeW) == null) ? 1.0f : m9fuur8.ezDzCv6) / ((gxyqctmaj2 != null || (m9fuur7 = gxyqctmaj2.f6rOkeW) == null) ? 1.0f : m9fuur7.ezDzCv6);
            if (gxyqctmaj != null) {
            }
            if (gxyqctmaj2 != null) {
                r16 = m9fuur5.ul9uLJUM;
            }
            float f152 = f14 / r16;
            if (Ads_z) {
            }
            if (Ads_z4) {
            }
            return new RURXC(inNtt.f6rOkeW(inntt, list9, list10, pheem0.ul9uLJUM(inntt, 2), (List) bwRocq.ADIKda, (List) bwRocq.AAWjF6fH, (List) bwRocq.QVd7WzeM, ABtCvv(f132, list3), ABtCvv), (m9fuUr) bwRocq.ETXmI, (!Ads_z || Ads_z4) ? z3 : z2);
        }
        pheem0 = pheem03;
        z2 = false;
        z3 = true;
        list = list4;
        float f16 = ((gxyqctmaj4 == null || (m9fuur4 = gxyqctmaj4.f6rOkeW) == null) ? TimelineKeyframeEngine.ezDzCv6 : m9fuur4.l844Z) - ((gxyqctmaj3 == null || (m9fuur3 = gxyqctmaj3.f6rOkeW) == null) ? TimelineKeyframeEngine.ezDzCv6 : m9fuur3.l844Z);
        if (f16 == TimelineKeyframeEngine.ezDzCv6) {
            list2 = list7;
            i = 10;
        } else {
            i = 10;
            ArrayList arrayList12 = new ArrayList(vughN.nRQYckxJL(list7, 10));
            for (AXn6vn2N aXn6vn2N8 : list7) {
                arrayList12.add(AXn6vn2N.f6rOkeW(aXn6vn2N8, null, 0L, aXn6vn2N8.QVd7WzeM + f16, null, null, null, 0, null, null, null, null, 2043));
            }
            list2 = arrayList12;
        }
        bwRocq = new PoseTrack_BwRocq(list6, list5, list2, m9fuur2);
        float f1322 = ((gxyqctmaj != null || (m9fuur8 = gxyqctmaj.f6rOkeW) == null) ? 1.0f : m9fuur8.ezDzCv6) / ((gxyqctmaj2 != null || (m9fuur7 = gxyqctmaj2.f6rOkeW) == null) ? 1.0f : m9fuur7.ezDzCv6);
        if (gxyqctmaj != null) {
        }
        if (gxyqctmaj2 != null) {
        }
        float f1522 = f14 / r16;
        if (Ads_z) {
        }
        if (Ads_z4) {
        }
        return new RURXC(inNtt.f6rOkeW(inntt, list9, list10, pheem0.ul9uLJUM(inntt, 2), (List) bwRocq.ADIKda, (List) bwRocq.AAWjF6fH, (List) bwRocq.QVd7WzeM, ABtCvv(f1322, list3), ABtCvv), (m9fuUr) bwRocq.ETXmI, (!Ads_z || Ads_z4) ? z3 : z2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x070f, code lost:
    
        if (r54.equals(r11) == false) goto L369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0716, code lost:
    
        if (r54.equals(r15) == false) goto L369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0493, code lost:
    
        if (r54.equals("hexagon") == false) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0496, code lost:
    
        r19 = "arrow";
        UI_r6 = r18;
        r15 = r22;
        r11 = r25;
        r10 = r27;
        r8 = r30;
        r7 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x06ac, code lost:
    
        r9 = defpackage.yToyNaXI.POLYGON;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x04b4, code lost:
    
        if (r54.equals("pentagon") == false) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x04bb, code lost:
    
        if (r54.equals("star6") == false) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x04be, code lost:
    
        UI_r6 = r18;
        r7 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x04c7, code lost:
    
        if (r54.equals("star4") == false) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x04e6, code lost:
    
        if (r54.equals("burst") == false) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x06c1, code lost:
    
        if (r54.equals("hexagon") == false) goto L369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x06c5, code lost:
    
        EffectDef_r20 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x06a7, code lost:
    
        if (r54.equals(r1) == false) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x080f, code lost:
    
        if (r54.equals(r14) == false) goto L482;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x07c1, code lost:
    
        if (r54.equals(UI_r6) != false) goto L453;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0749, code lost:
    
        if (r54.equals(UI_r6) == false) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x074c, code lost:
    
        r2 = 0.45f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0752, code lost:
    
        if (r54.equals(r8) == false) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0759, code lost:
    
        if (r54.equals(r10) == false) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0760, code lost:
    
        if (r54.equals(r11) == false) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0767, code lost:
    
        if (r54.equals(r15) == false) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x06d4, code lost:
    
        if (r54.equals("star6") == false) goto L369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x06db, code lost:
    
        if (r54.equals("star4") == false) goto L369;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static x6BCUG VIhQS3(String str) {
        Object obj;
        Object obj2;
        String str2;
        Object obj3;
        Object obj4;
        long ezDzCv6;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        yToyNaXI ytoynaxi;
        yToyNaXI ytoynaxi2;
        yToyNaXI ytoynaxi3;
        float f;
        Object obj12;
        Object obj13;
        Object obj14;
        float f2;
        float f3;
        str.getClass();
        Object obj15 = "bubble";
        Object obj16 = "circle";
        Object obj17 = "square";
        Object obj18 = "flower";
        Object obj19 = "arc";
        Object obj20 = "pie";
        Object obj21 = "blob";
        Object obj22 = "bolt";
        Object obj23 = "gear";
        Object obj24 = "line";
        Object obj25 = "ring";
        Object obj26 = "seal";
        switch (str.hashCode()) {
            case -1621899867:
                obj = "star";
                obj2 = "octagon";
                if (str.equals(obj2)) {
                    str2 = "Octagon";
                    break;
                }
                str2 = "Shape";
                break;
            case -1378241396:
                obj = "star";
                if (!str.equals(obj15)) {
                    obj15 = obj15;
                    obj2 = "octagon";
                    str2 = "Shape";
                    break;
                } else {
                    str2 = "Bubble";
                    obj15 = obj15;
                    obj2 = "octagon";
                    break;
                }
            case -1360216880:
                obj = "star";
                if (!str.equals(obj16)) {
                    obj16 = obj16;
                    obj2 = "octagon";
                    str2 = "Shape";
                    break;
                } else {
                    str2 = "Circle";
                    obj16 = obj16;
                    obj2 = "octagon";
                    break;
                }
            case -1271629221:
                obj = "star";
                if (!str.equals(obj18)) {
                    obj18 = obj18;
                    obj2 = "octagon";
                    str2 = "Shape";
                    break;
                } else {
                    str2 = "Flower";
                    obj18 = obj18;
                    obj2 = "octagon";
                    break;
                }
            case -894674659:
                obj = "star";
                if (!str.equals(obj17)) {
                    obj17 = obj17;
                    obj2 = "octagon";
                    str2 = "Shape";
                    break;
                } else {
                    str2 = "Rectangle";
                    obj17 = obj17;
                    obj2 = "octagon";
                    break;
                }
            case 96850:
                obj = "star";
                if (!str.equals(obj19)) {
                    obj19 = obj19;
                    obj2 = "octagon";
                    str2 = "Shape";
                    break;
                } else {
                    str2 = "Arc";
                    obj19 = obj19;
                    obj2 = "octagon";
                    break;
                }
            case 110988:
                obj = "star";
                if (!str.equals(obj20)) {
                    obj20 = obj20;
                    obj2 = "octagon";
                    str2 = "Shape";
                    break;
                } else {
                    str2 = "Pie";
                    obj20 = obj20;
                    obj2 = "octagon";
                    break;
                }
            case 3026845:
                obj = "star";
                if (!str.equals(obj21)) {
                    obj21 = obj21;
                    obj2 = "octagon";
                    str2 = "Shape";
                    break;
                } else {
                    str2 = "Blob";
                    obj21 = obj21;
                    obj2 = "octagon";
                    break;
                }
            case 3029653:
                obj = "star";
                if (!str.equals(obj22)) {
                    obj22 = obj22;
                    obj2 = "octagon";
                    str2 = "Shape";
                    break;
                } else {
                    str2 = "Bolt";
                    obj22 = obj22;
                    obj2 = "octagon";
                    break;
                }
            case 3168655:
                obj = "star";
                if (!str.equals(obj23)) {
                    obj23 = obj23;
                    obj2 = "octagon";
                    str2 = "Shape";
                    break;
                } else {
                    str2 = "Gear";
                    obj23 = obj23;
                    obj2 = "octagon";
                    break;
                }
            case 3321844:
                obj = "star";
                if (!str.equals(obj24)) {
                    obj24 = obj24;
                    obj2 = "octagon";
                    str2 = "Shape";
                    break;
                } else {
                    str2 = "Line";
                    obj24 = obj24;
                    obj2 = "octagon";
                    break;
                }
            case 3500592:
                obj = "star";
                if (!str.equals(obj25)) {
                    obj25 = obj25;
                    obj2 = "octagon";
                    str2 = "Shape";
                    break;
                } else {
                    str2 = "Ring";
                    obj25 = obj25;
                    obj2 = "octagon";
                    break;
                }
            case 3526141:
                obj = "star";
                if (!str.equals(obj26)) {
                    obj26 = obj26;
                    obj2 = "octagon";
                    str2 = "Shape";
                    break;
                } else {
                    str2 = "Seal";
                    obj26 = obj26;
                    obj2 = "octagon";
                    break;
                }
            case 3540562:
                if (str.equals("star")) {
                    str2 = "Star";
                    obj = "star";
                    obj2 = "octagon";
                    break;
                }
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
            case 3642105:
                if (str.equals("wave")) {
                    str2 = "Wave";
                    obj = "star";
                    obj2 = "octagon";
                    break;
                }
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
            case 93090825:
                if (str.equals("arrow")) {
                    str2 = "Arrow";
                    obj = "star";
                    obj2 = "octagon";
                    break;
                }
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
            case 94103840:
                if (str.equals("burst")) {
                    str2 = "Burst";
                    obj = "star";
                    obj2 = "octagon";
                    break;
                }
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
            case 94935104:
                if (str.equals("cross")) {
                    str2 = "Cross";
                    obj = "star";
                    obj2 = "octagon";
                    break;
                }
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
            case 99151942:
                if (str.equals("heart")) {
                    str2 = "Heart";
                    obj = "star";
                    obj2 = "octagon";
                    break;
                }
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
            case 109757474:
                if (str.equals("star4")) {
                    str2 = "Star 4";
                    obj = "star";
                    obj2 = "octagon";
                    break;
                }
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
            case 109757476:
                if (str.equals("star6")) {
                    str2 = "Star 6";
                    obj = "star";
                    obj2 = "octagon";
                    break;
                }
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
            case 329147776:
                if (str.equals("pentagon")) {
                    str2 = "Pentagon";
                    obj = "star";
                    obj2 = "octagon";
                    break;
                }
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
            case 513358239:
                if (str.equals("parallelogram")) {
                    str2 = "Parallelogram";
                    obj = "star";
                    obj2 = "octagon";
                    break;
                }
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
            case 816461344:
                if (str.equals("hexagon")) {
                    str2 = "Hexagon";
                    obj = "star";
                    obj2 = "octagon";
                    break;
                }
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
            case 1097591272:
                if (str.equals("trapezoid")) {
                    str2 = "Trapezoid";
                    obj = "star";
                    obj2 = "octagon";
                    break;
                }
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
            case 1497762312:
                if (str.equals("triangle")) {
                    str2 = "Triangle";
                    obj = "star";
                    obj2 = "octagon";
                    break;
                }
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
            case 1655054676:
                if (str.equals("diamond")) {
                    str2 = "Diamond";
                    obj = "star";
                    obj2 = "octagon";
                    break;
                }
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
            case 2048730166:
                if (str.equals("rounded_rect")) {
                    str2 = "Rounded Rect";
                    obj = "star";
                    obj2 = "octagon";
                    break;
                }
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
            default:
                obj = "star";
                obj2 = "octagon";
                str2 = "Shape";
                break;
        }
        switch (str.hashCode()) {
            case -1621899867:
                obj3 = "wave";
                obj4 = obj15;
                if (str.equals(obj2)) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4294939904L);
                    break;
                }
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            case -1378241396:
                obj3 = "wave";
                obj4 = obj15;
                if (str.equals(obj4)) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                    break;
                }
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            case -1360216880:
                obj3 = "wave";
                Object obj27 = obj16;
                if (!str.equals(obj27)) {
                    obj16 = obj27;
                    obj4 = obj15;
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                    break;
                } else {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4289680094L);
                    obj16 = obj27;
                    obj4 = obj15;
                    break;
                }
            case -1271629221:
                obj3 = "wave";
                Object obj28 = obj18;
                if (!str.equals(obj28)) {
                    obj18 = obj28;
                    obj4 = obj15;
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                    break;
                } else {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4294927490L);
                    obj18 = obj28;
                    obj4 = obj15;
                    break;
                }
            case -894674659:
                obj3 = "wave";
                Object obj29 = obj17;
                if (!str.equals(obj29)) {
                    obj17 = obj29;
                    obj4 = obj15;
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                    break;
                } else {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                    obj17 = obj29;
                    obj4 = obj15;
                    break;
                }
            case 96850:
                obj3 = "wave";
                Object obj30 = obj19;
                if (!str.equals(obj30)) {
                    obj19 = obj30;
                    obj4 = obj15;
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                    break;
                } else {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4281521995L);
                    obj19 = obj30;
                    obj4 = obj15;
                    break;
                }
            case 110988:
                obj3 = "wave";
                Object obj31 = obj20;
                if (!str.equals(obj31)) {
                    obj20 = obj31;
                    obj4 = obj15;
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                    break;
                } else {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4278879487L);
                    obj20 = obj31;
                    obj4 = obj15;
                    break;
                }
            case 3026845:
                obj3 = "wave";
                Object obj32 = obj21;
                if (!str.equals(obj32)) {
                    obj21 = obj32;
                    obj4 = obj15;
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                    break;
                } else {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4281389400L);
                    obj21 = obj32;
                    obj4 = obj15;
                    break;
                }
            case 3029653:
                obj3 = "wave";
                Object obj33 = obj22;
                if (!str.equals(obj33)) {
                    obj22 = obj33;
                    obj4 = obj15;
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                    break;
                } else {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4294956554L);
                    obj22 = obj33;
                    obj4 = obj15;
                    break;
                }
            case 3168655:
                obj3 = "wave";
                Object obj34 = obj23;
                if (!str.equals(obj34)) {
                    obj23 = obj34;
                    obj4 = obj15;
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                    break;
                } else {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4287532691L);
                    obj23 = obj34;
                    obj4 = obj15;
                    break;
                }
            case 3321844:
                obj3 = "wave";
                Object obj35 = obj24;
                if (!str.equals(obj35)) {
                    obj24 = obj35;
                    obj4 = obj15;
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                    break;
                } else {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4294967295L);
                    obj24 = obj35;
                    obj4 = obj15;
                    break;
                }
            case 3500592:
                obj3 = "wave";
                Object obj36 = obj25;
                if (!str.equals(obj36)) {
                    obj25 = obj36;
                    obj4 = obj15;
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                    break;
                } else {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4289680094L);
                    obj25 = obj36;
                    obj4 = obj15;
                    break;
                }
            case 3526141:
                obj3 = "wave";
                Object obj37 = obj26;
                if (!str.equals(obj37)) {
                    obj26 = obj37;
                    obj4 = obj15;
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                    break;
                } else {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4294956554L);
                    obj26 = obj37;
                    obj4 = obj15;
                    break;
                }
            case 3540562:
                obj3 = "wave";
                Object obj38 = obj;
                if (!str.equals(obj38)) {
                    obj = obj38;
                    obj4 = obj15;
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                    break;
                } else {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4294915935L);
                    obj = obj38;
                    obj4 = obj15;
                    break;
                }
            case 3642105:
                if (str.equals("wave")) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284374246L);
                    obj3 = "wave";
                    obj4 = obj15;
                    break;
                }
                obj3 = "wave";
                obj4 = obj15;
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            case 93090825:
                if (str.equals("arrow")) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4278879487L);
                    obj3 = "wave";
                    obj4 = obj15;
                    break;
                }
                obj3 = "wave";
                obj4 = obj15;
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            case 94103840:
                if (str.equals("burst")) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4294942474L);
                    obj3 = "wave";
                    obj4 = obj15;
                    break;
                }
                obj3 = "wave";
                obj4 = obj15;
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            case 94935104:
                if (str.equals("cross")) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4294927490L);
                    obj3 = "wave";
                    obj4 = obj15;
                    break;
                }
                obj3 = "wave";
                obj4 = obj15;
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            case 99151942:
                if (str.equals("heart")) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4294913365L);
                    obj3 = "wave";
                    obj4 = obj15;
                    break;
                }
                obj3 = "wave";
                obj4 = obj15;
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            case 109757474:
                if (str.equals("star4")) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4294913365L);
                    obj3 = "wave";
                    obj4 = obj15;
                    break;
                }
                obj3 = "wave";
                obj4 = obj15;
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            case 109757476:
                if (str.equals("star6")) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4294915935L);
                    obj3 = "wave";
                    obj4 = obj15;
                    break;
                }
                obj3 = "wave";
                obj4 = obj15;
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            case 329147776:
                if (str.equals("pentagon")) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4281389400L);
                    obj3 = "wave";
                    obj4 = obj15;
                    break;
                }
                obj3 = "wave";
                obj4 = obj15;
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            case 513358239:
                if (str.equals("parallelogram")) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4281389400L);
                    obj3 = "wave";
                    obj4 = obj15;
                    break;
                }
                obj3 = "wave";
                obj4 = obj15;
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            case 816461344:
                if (str.equals("hexagon")) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4294939904L);
                    obj3 = "wave";
                    obj4 = obj15;
                    break;
                }
                obj3 = "wave";
                obj4 = obj15;
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            case 1097591272:
                if (str.equals("trapezoid")) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4294953984L);
                    obj3 = "wave";
                    obj4 = obj15;
                    break;
                }
                obj3 = "wave";
                obj4 = obj15;
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            case 1497762312:
                if (str.equals("triangle")) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4294953984L);
                    obj3 = "wave";
                    obj4 = obj15;
                    break;
                }
                obj3 = "wave";
                obj4 = obj15;
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            case 1655054676:
                if (str.equals("diamond")) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284374246L);
                    obj3 = "wave";
                    obj4 = obj15;
                    break;
                }
                obj3 = "wave";
                obj4 = obj15;
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            case 2048730166:
                if (str.equals("rounded_rect")) {
                    ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                    obj3 = "wave";
                    obj4 = obj15;
                    break;
                }
                obj3 = "wave";
                obj4 = obj15;
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
            default:
                obj3 = "wave";
                obj4 = obj15;
                ezDzCv6 = Timeline_an1.ezDzCv6(4284797695L);
                break;
        }
        switch (str.hashCode()) {
            case -1621899867:
                obj5 = "arrow";
                obj6 = obj3;
                obj7 = obj18;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                break;
            case -1378241396:
                obj5 = "arrow";
                obj6 = obj3;
                obj7 = obj18;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                if (str.equals(obj4)) {
                    ytoynaxi = yToyNaXI.SPEECH_BUBBLE;
                    break;
                }
                ytoynaxi = yToyNaXI.RECTANGLE;
                break;
            case -1360216880:
                obj5 = "arrow";
                obj6 = obj3;
                obj7 = obj18;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                if (str.equals(obj16)) {
                    ytoynaxi = yToyNaXI.ELLIPSE;
                    break;
                }
                ytoynaxi = yToyNaXI.RECTANGLE;
                break;
            case -1271629221:
                obj5 = "arrow";
                obj6 = obj3;
                obj7 = obj18;
                Object obj39 = obj20;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                if (!str.equals(obj7)) {
                    obj20 = obj39;
                    ytoynaxi = yToyNaXI.RECTANGLE;
                    break;
                } else {
                    obj20 = obj39;
                    ytoynaxi = yToyNaXI.FLOWER;
                    break;
                }
            case -894674659:
                obj5 = "arrow";
                obj6 = obj3;
                Object obj40 = obj20;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                if (!str.equals(obj17)) {
                    obj20 = obj40;
                    obj7 = obj18;
                    ytoynaxi = yToyNaXI.RECTANGLE;
                    break;
                } else {
                    obj20 = obj40;
                    ytoynaxi = yToyNaXI.RECTANGLE;
                    obj7 = obj18;
                    break;
                }
            case 96850:
                obj5 = "arrow";
                obj6 = obj3;
                Object obj41 = obj19;
                Object obj42 = obj20;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                if (!str.equals(obj41)) {
                    obj20 = obj42;
                    obj19 = obj41;
                    obj7 = obj18;
                    ytoynaxi = yToyNaXI.RECTANGLE;
                    break;
                } else {
                    ytoynaxi2 = yToyNaXI.ARC;
                    obj20 = obj42;
                    obj19 = obj41;
                    ytoynaxi = ytoynaxi2;
                    obj7 = obj18;
                    break;
                }
            case 110988:
                obj6 = obj3;
                Object obj43 = obj20;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                if (!str.equals(obj43)) {
                    obj20 = obj43;
                    obj5 = "arrow";
                    obj7 = obj18;
                    ytoynaxi = yToyNaXI.RECTANGLE;
                    break;
                } else {
                    ytoynaxi2 = yToyNaXI.PIE;
                    obj20 = obj43;
                    obj5 = "arrow";
                    ytoynaxi = ytoynaxi2;
                    obj7 = obj18;
                    break;
                }
            case 3026845:
                obj6 = obj3;
                obj8 = obj21;
                obj9 = obj23;
                Object obj44 = obj24;
                obj10 = obj26;
                obj11 = obj;
                if (!str.equals(obj8)) {
                    obj24 = obj44;
                    obj5 = "arrow";
                    obj7 = obj18;
                    ytoynaxi = yToyNaXI.RECTANGLE;
                    break;
                } else {
                    ytoynaxi2 = yToyNaXI.BLOB;
                    obj24 = obj44;
                    obj5 = "arrow";
                    ytoynaxi = ytoynaxi2;
                    obj7 = obj18;
                    break;
                }
            case 3029653:
                obj6 = obj3;
                Object obj45 = obj22;
                obj9 = obj23;
                Object obj46 = obj24;
                obj10 = obj26;
                obj11 = obj;
                if (!str.equals(obj45)) {
                    obj24 = obj46;
                    obj22 = obj45;
                    obj5 = "arrow";
                    obj7 = obj18;
                    obj8 = obj21;
                    ytoynaxi = yToyNaXI.RECTANGLE;
                    break;
                } else {
                    obj24 = obj46;
                    obj22 = obj45;
                    obj5 = "arrow";
                    ytoynaxi = yToyNaXI.LIGHTNING;
                    obj7 = obj18;
                    obj8 = obj21;
                    break;
                }
            case 3168655:
                obj6 = obj3;
                obj9 = obj23;
                Object obj47 = obj24;
                obj10 = obj26;
                obj11 = obj;
                if (!str.equals(obj9)) {
                    obj24 = obj47;
                    obj5 = "arrow";
                    obj7 = obj18;
                    obj8 = obj21;
                    ytoynaxi = yToyNaXI.RECTANGLE;
                    break;
                } else {
                    obj24 = obj47;
                    ytoynaxi = yToyNaXI.GEAR;
                    obj5 = "arrow";
                    obj7 = obj18;
                    obj8 = obj21;
                    break;
                }
            case 3321844:
                obj6 = obj3;
                Object obj48 = obj24;
                obj10 = obj26;
                obj11 = obj;
                if (!str.equals(obj48)) {
                    obj24 = obj48;
                    obj5 = "arrow";
                    obj7 = obj18;
                    obj8 = obj21;
                    obj9 = obj23;
                    ytoynaxi = yToyNaXI.RECTANGLE;
                    break;
                } else {
                    obj24 = obj48;
                    ytoynaxi = yToyNaXI.LINE;
                    obj5 = "arrow";
                    obj7 = obj18;
                    obj8 = obj21;
                    obj9 = obj23;
                    break;
                }
            case 3500592:
                obj6 = obj3;
                obj10 = obj26;
                obj11 = obj;
                if (str.equals(obj25)) {
                    ytoynaxi = yToyNaXI.RING;
                    obj5 = "arrow";
                    obj7 = obj18;
                    obj8 = obj21;
                    obj9 = obj23;
                    break;
                }
                obj5 = "arrow";
                obj7 = obj18;
                obj8 = obj21;
                obj9 = obj23;
                ytoynaxi = yToyNaXI.RECTANGLE;
                break;
            case 3526141:
                obj6 = obj3;
                obj10 = obj26;
                obj11 = obj;
                if (str.equals(obj10)) {
                    ytoynaxi = yToyNaXI.SEAL;
                    obj5 = "arrow";
                    obj7 = obj18;
                    obj8 = obj21;
                    obj9 = obj23;
                    break;
                }
                obj5 = "arrow";
                obj7 = obj18;
                obj8 = obj21;
                obj9 = obj23;
                ytoynaxi = yToyNaXI.RECTANGLE;
                break;
            case 3540562:
                obj6 = obj3;
                obj11 = obj;
                if (!str.equals(obj11)) {
                    obj5 = "arrow";
                    obj7 = obj18;
                    obj8 = obj21;
                    obj9 = obj23;
                    obj10 = obj26;
                    ytoynaxi = yToyNaXI.RECTANGLE;
                    break;
                }
                ytoynaxi = yToyNaXI.STAR;
                obj5 = "arrow";
                obj7 = obj18;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                break;
            case 3642105:
                obj6 = obj3;
                if (!str.equals(obj6)) {
                    obj5 = "arrow";
                    obj7 = obj18;
                    obj8 = obj21;
                    obj9 = obj23;
                    obj10 = obj26;
                    obj11 = obj;
                    ytoynaxi = yToyNaXI.RECTANGLE;
                    break;
                } else {
                    ytoynaxi = yToyNaXI.WAVE;
                    obj5 = "arrow";
                    obj7 = obj18;
                    obj8 = obj21;
                    obj9 = obj23;
                    obj10 = obj26;
                    obj11 = obj;
                    break;
                }
            case 93090825:
                if (str.equals("arrow")) {
                    ytoynaxi3 = yToyNaXI.ARROW;
                    ytoynaxi = ytoynaxi3;
                    obj5 = "arrow";
                    obj6 = obj3;
                    obj7 = obj18;
                    obj8 = obj21;
                    obj9 = obj23;
                    obj10 = obj26;
                    obj11 = obj;
                    break;
                }
                obj5 = "arrow";
                obj6 = obj3;
                obj7 = obj18;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                ytoynaxi = yToyNaXI.RECTANGLE;
                break;
            case 94103840:
                break;
            case 94935104:
                if (str.equals("cross")) {
                    ytoynaxi3 = yToyNaXI.CROSS;
                    ytoynaxi = ytoynaxi3;
                    obj5 = "arrow";
                    obj6 = obj3;
                    obj7 = obj18;
                    obj8 = obj21;
                    obj9 = obj23;
                    obj10 = obj26;
                    obj11 = obj;
                    break;
                }
                obj5 = "arrow";
                obj6 = obj3;
                obj7 = obj18;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                ytoynaxi = yToyNaXI.RECTANGLE;
                break;
            case 99151942:
                if (str.equals("heart")) {
                    ytoynaxi3 = yToyNaXI.HEART;
                    ytoynaxi = ytoynaxi3;
                    obj5 = "arrow";
                    obj6 = obj3;
                    obj7 = obj18;
                    obj8 = obj21;
                    obj9 = obj23;
                    obj10 = obj26;
                    obj11 = obj;
                    break;
                }
                obj5 = "arrow";
                obj6 = obj3;
                obj7 = obj18;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                ytoynaxi = yToyNaXI.RECTANGLE;
                break;
            case 109757474:
                break;
            case 109757476:
                break;
            case 329147776:
                break;
            case 513358239:
                if (str.equals("parallelogram")) {
                    ytoynaxi3 = yToyNaXI.PARALLELOGRAM;
                    ytoynaxi = ytoynaxi3;
                    obj5 = "arrow";
                    obj6 = obj3;
                    obj7 = obj18;
                    obj8 = obj21;
                    obj9 = obj23;
                    obj10 = obj26;
                    obj11 = obj;
                    break;
                }
                obj5 = "arrow";
                obj6 = obj3;
                obj7 = obj18;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                ytoynaxi = yToyNaXI.RECTANGLE;
                break;
            case 816461344:
                break;
            case 1097591272:
                if (str.equals("trapezoid")) {
                    ytoynaxi3 = yToyNaXI.TRAPEZOID;
                    ytoynaxi = ytoynaxi3;
                    obj5 = "arrow";
                    obj6 = obj3;
                    obj7 = obj18;
                    obj8 = obj21;
                    obj9 = obj23;
                    obj10 = obj26;
                    obj11 = obj;
                    break;
                }
                obj5 = "arrow";
                obj6 = obj3;
                obj7 = obj18;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                ytoynaxi = yToyNaXI.RECTANGLE;
                break;
            case 1497762312:
                if (str.equals("triangle")) {
                    ytoynaxi3 = yToyNaXI.TRIANGLE;
                    ytoynaxi = ytoynaxi3;
                    obj5 = "arrow";
                    obj6 = obj3;
                    obj7 = obj18;
                    obj8 = obj21;
                    obj9 = obj23;
                    obj10 = obj26;
                    obj11 = obj;
                    break;
                }
                obj5 = "arrow";
                obj6 = obj3;
                obj7 = obj18;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                ytoynaxi = yToyNaXI.RECTANGLE;
                break;
            case 1655054676:
                if (str.equals("diamond")) {
                    ytoynaxi3 = yToyNaXI.DIAMOND;
                    ytoynaxi = ytoynaxi3;
                    obj5 = "arrow";
                    obj6 = obj3;
                    obj7 = obj18;
                    obj8 = obj21;
                    obj9 = obj23;
                    obj10 = obj26;
                    obj11 = obj;
                    break;
                }
                obj5 = "arrow";
                obj6 = obj3;
                obj7 = obj18;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                ytoynaxi = yToyNaXI.RECTANGLE;
                break;
            case 2048730166:
                if (str.equals("rounded_rect")) {
                    ytoynaxi3 = yToyNaXI.ROUNDED_RECTANGLE;
                    ytoynaxi = ytoynaxi3;
                    obj5 = "arrow";
                    obj6 = obj3;
                    obj7 = obj18;
                    obj8 = obj21;
                    obj9 = obj23;
                    obj10 = obj26;
                    obj11 = obj;
                    break;
                }
                obj5 = "arrow";
                obj6 = obj3;
                obj7 = obj18;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                ytoynaxi = yToyNaXI.RECTANGLE;
                break;
            default:
                obj5 = "arrow";
                obj6 = obj3;
                obj7 = obj18;
                obj8 = obj21;
                obj9 = obj23;
                obj10 = obj26;
                obj11 = obj;
                ytoynaxi = yToyNaXI.RECTANGLE;
                break;
        }
        int i = 4;
        switch (str.hashCode()) {
            case -1621899867:
                if (str.equals(obj2)) {
                    i = 8;
                    break;
                }
                i = 5;
                break;
            case -1271629221:
                break;
            case 3026845:
                break;
            case 3168655:
                if (str.equals(obj9)) {
                    i = 10;
                    break;
                }
                i = 5;
                break;
            case 3526141:
                if (str.equals(obj10)) {
                    i = 14;
                    break;
                }
                i = 5;
                break;
            case 3540562:
                str.equals(obj11);
                i = 5;
                break;
            case 3642105:
                if (str.equals(obj6)) {
                    i = 3;
                    break;
                }
                i = 5;
                break;
            case 94103840:
                if (str.equals("burst")) {
                    i = 12;
                    break;
                }
                i = 5;
                break;
            case 109757474:
                break;
            case 109757476:
                break;
            case 329147776:
                str.equals("pentagon");
                i = 5;
                break;
            case 816461344:
                break;
            default:
                i = 5;
                break;
        }
        float f4 = 0.5f;
        switch (str.hashCode()) {
            case -1271629221:
                break;
            case 3026845:
                break;
            case 3168655:
                break;
            case 3526141:
                break;
            case 3642105:
                break;
            case 94103840:
                if (str.equals("burst")) {
                    f4 = 0.72f;
                    break;
                }
                f4 = 0.4f;
                break;
            case 109757474:
                if (str.equals("star4")) {
                    f4 = 0.35f;
                    break;
                }
                f4 = 0.4f;
                break;
            default:
                f4 = 0.4f;
                break;
        }
        float f5 = 40.0f;
        if (str.equals("rounded_rect")) {
            f = 40.0f;
        } else {
            f = str.equals(obj4) ? 28.0f : TimelineKeyframeEngine.ezDzCv6;
        }
        float f6 = 270.0f;
        if (!str.equals(obj20) && str.equals(obj19)) {
            f6 = 300.0f;
        }
        float UI_f7 = f6;
        float f8 = 420.0f;
        switch (str.hashCode()) {
            case 3029653:
                obj12 = obj5;
                obj13 = obj22;
                obj14 = obj24;
                if (str.equals(obj13)) {
                    f8 = 140.0f;
                    break;
                }
                f8 = 200.0f;
                break;
            case 3321844:
                obj12 = obj5;
                obj14 = obj24;
                if (!str.equals(obj14)) {
                    obj13 = obj22;
                    f8 = 200.0f;
                    break;
                } else {
                    obj13 = obj22;
                    break;
                }
            case 3642105:
                obj12 = obj5;
                break;
            case 93090825:
                obj12 = obj5;
                if (str.equals(obj12)) {
                    f8 = 320.0f;
                    obj13 = obj22;
                    obj14 = obj24;
                    break;
                }
                obj13 = obj22;
                obj14 = obj24;
                f8 = 200.0f;
                break;
            default:
                obj12 = obj5;
                obj13 = obj22;
                obj14 = obj24;
                f8 = 200.0f;
                break;
        }
        switch (str.hashCode()) {
            case 3029653:
                if (str.equals(obj13)) {
                    f5 = 240.0f;
                    f2 = f4;
                    f3 = f5;
                    break;
                }
                f2 = f4;
                f3 = 200.0f;
                break;
            case 3321844:
                break;
            case 3642105:
                if (str.equals(obj6)) {
                    f5 = 150.0f;
                    f2 = f4;
                    f3 = f5;
                    break;
                }
                f2 = f4;
                f3 = 200.0f;
                break;
            case 93090825:
                if (str.equals(obj12)) {
                    f5 = 180.0f;
                    f2 = f4;
                    f3 = f5;
                    break;
                }
                f2 = f4;
                f3 = 200.0f;
                break;
            default:
                f2 = f4;
                f3 = 200.0f;
                break;
        }
        return new x6BCUG(str2, ezDzCv6, ytoynaxi, i, f2, f, UI_f7, f8, f3);
    }

    public static final float VqSO4Lt(List list, long j, float f) {
        if (list.isEmpty()) {
            return f;
        }
        int Nz1TwXGk = Nz1TwXGk(j, list);
        return Nz1TwXGk < 0 ? ((AXn6vn2N) BVWVeKmIb.K54fJgGL(list)).QVd7WzeM : (((AXn6vn2N) list.get(Nz1TwXGk)).AAWjF6fH == j || Nz1TwXGk == list.size() + (-1)) ? ((AXn6vn2N) list.get(Nz1TwXGk)).QVd7WzeM : DepthMeshTextureRenderer.lfEweIeJ(list.subList(Nz1TwXGk, Nz1TwXGk + 2), j, f);
    }

    public static final byte[] WfEYtijf(Image.Plane plane) {
        ByteBuffer buffer = plane.getBuffer();
        buffer.rewind();
        byte[] bArr = new byte[buffer.remaining()];
        buffer.get(bArr);
        buffer.rewind();
        return bArr;
    }

    public static double[] YjE2wtb2() {
        return new double[]{0.0d, 0.0d, 0.0d, 1.0d};
    }

    public static CxyMMlU[] bZnQgG(String str, ArrayList arrayList, bVWC7MU bvwc7mu, long j, long j2, FvyDl fvyDl, int i) {
        str.getClass();
        fvyDl.getClass();
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) obj;
            if (xsf5ve8ae.LjzdkTaiR != TimelineKeyframeEngine.ezDzCv6 || !xsf5ve8ae.nxY6Wnl.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                int size2 = arrayList.size();
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    arrayList2.add(Timeline_xsf5Ve8AE.ezDzCv6((Timeline_xsf5Ve8AE) obj2, null, null, null, false, false, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, iSrlW8ZYG.ADIKda, null, null, null, null, null, null, -4194305, 65279));
                }
                pv pvVar = ccO9W.f6rOkeW;
                return ccO9W.UgSSdblux(str, arrayList2, bvwc7mu, ccO9W.HFMOOd6dn(arrayList2), j, j2, ccO9W.AAWjF6fH(fvyDl), i);
            }
        }
        return null;
    }

    public static String efpUr(List list) {
        CG2OL92Z7 cg2ol92z7 = PoseTrack_K8n3KsAeC.f6rOkeW;
        cg2ol92z7.getClass();
        Base64.Decoder decoder = Base64.getDecoder();
        Iterator it = ((OB8tk) cg2ol92z7.entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            F0yS3cLy f0yS3cLy = (F0yS3cLy) entry.getValue();
            List list2 = f0yS3cLy.whjgU;
            List list3 = f0yS3cLy.f6rOkeW;
            if (list2.size() != list3.size()) {
                return v9PYFr2V.AAWjF6fH(str, " arity");
            }
            int i = 0;
            for (Object obj : list3) {
                int i2 = i + 1;
                if (i < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                byte[] bArr = VPJTV.f6rOkeW;
                byte[] decode = decoder.decode((String) obj);
                decode.getClass();
                String ul9uLJUM = VPJTV.ul9uLJUM(list, VPJTV.f6rOkeW(decode));
                if (ul9uLJUM == null) {
                    return x81uH1X.QVd7WzeM(str, "#", i, " null");
                }
                byte[] digest = MessageDigest.getInstance("SHA-256").digest(T2AXuk0.IexGxNR(ul9uLJUM));
                digest.getClass();
                if (!vgE25n5N.qKXwb9(digest, "", new eLrpWci2(28), 30).equals(f0yS3cLy.whjgU.get(i))) {
                    return x81uH1X.QVd7WzeM(str, "#", i, " miss");
                }
                i = i2;
            }
        }
        return null;
    }

    public static boolean j8bBm6Bc(gxyqcTMAJ gxyqctmaj) {
        if (gxyqctmaj == null) {
            return true;
        }
        m9fuUr m9fuur = gxyqctmaj.f6rOkeW;
        return m9fuur.l844Z == TimelineKeyframeEngine.ezDzCv6 && m9fuur.AAWjF6fH == TimelineKeyframeEngine.ezDzCv6 && m9fuur.QVd7WzeM == TimelineKeyframeEngine.ezDzCv6 && m9fuur.ezDzCv6 == 1.0f && m9fuur.ul9uLJUM == 1.0f && gxyqctmaj.l844Z == 1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0208 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static pWy55fb jFnKp(pWy55fb pwy55fb, wrznDVW wrzndvw, List list, Long l) {
        ArrayList arrayList;
        float f;
        Bitmap bitmap;
        byte[] bArr;
        byte[] bArr2;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            l7wYZH l7wyzh = (l7wYZH) obj;
            if (l7wyzh.l844Z != jKjpnh.NONE && (l7wyzh.ul9uLJUM() || !l7wyzh.ezDzCv6.isEmpty())) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return pwy55fb;
        }
        int i = pwy55fb.f6rOkeW;
        float f2 = pwy55fb.UgSSdblux;
        float f3 = pwy55fb.ul9uLJUM;
        float f4 = pwy55fb.HFMOOd6dn;
        float f5 = pwy55fb.l844Z;
        int i2 = pwy55fb.whjgU;
        int size = arrayList2.size();
        int i3 = 0;
        byte[] bArr3 = null;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            l7wYZH l7wyzh2 = (l7wYZH) obj2;
            if (l7wyzh2.ul9uLJUM()) {
                EXaioM eXaioM = l7wyzh2.pCMOplmOO;
                if (eXaioM != null && l != null) {
                    gUgBW1mY gugbw1my = S2zNE.f6rOkeW;
                    ePIJk3pl ul9uLJUM = S2zNE.ul9uLJUM(S2zNE.whjgU(wrzndvw.f6rOkeW, l7wyzh2.f6rOkeW), eXaioM.whjgU);
                    if (ul9uLJUM != null) {
                        bArr = null;
                        byte[] f6rOkeW = ul9uLJUM.f6rOkeW(ul9uLJUM.whjgU(l.longValue() / 1000), null);
                        if (f6rOkeW == null) {
                            arrayList = arrayList2;
                        } else {
                            k2Ltq f6rOkeW2 = wrzndvw.f6rOkeW();
                            bArr = new byte[i * i2];
                            arrayList = arrayList2;
                            int i4 = 0;
                            while (i4 < i2) {
                                float f6 = f2;
                                float f6rOkeW3 = ((i4 * f4) + f5) / f6rOkeW2.f6rOkeW();
                                int i5 = i4;
                                int i6 = ul9uLJUM.whjgU;
                                int i7 = (int) (i6 * f6rOkeW3);
                                if (i7 >= 0 && i7 < i6) {
                                    int Ads_i8 = 0;
                                    while (Ads_i8 < i) {
                                        int UI_i9 = i7;
                                        float whjgU = ((Ads_i8 * f6) + f3) / f6rOkeW2.whjgU();
                                        int i10 = Ads_i8;
                                        int i11 = ul9uLJUM.f6rOkeW;
                                        int i12 = (int) (i11 * whjgU);
                                        if (i12 >= 0 && i12 < i11) {
                                            bArr[(i5 * i) + i10] = f6rOkeW[(i11 * UI_i9) + i12];
                                        }
                                        Ads_i8 = i10 + 1;
                                        i7 = UI_i9;
                                    }
                                }
                                i4 = i5 + 1;
                                f2 = f6;
                            }
                        }
                        f = f2;
                        if (bArr != null) {
                            if (l7wyzh2.UgSSdblux) {
                                int length = bArr.length;
                                for (int i13 = 0; i13 < length; i13++) {
                                    bArr[i13] = (byte) (255 - (bArr[i13] & 255));
                                }
                            }
                            int i14 = fop1Ytv.f6rOkeW[l7wyzh2.l844Z.ordinal()];
                            if (i14 == 1) {
                                if (bArr3 == null) {
                                    int i15 = i * i2;
                                    bArr3 = new byte[i15];
                                    for (int i16 = 0; i16 < i15; i16++) {
                                        bArr3[i16] = -1;
                                    }
                                }
                                bArr2 = bArr3;
                                int length2 = bArr3.length;
                                for (int i17 = 0; i17 < length2; i17++) {
                                    bArr3[i17] = (byte) (((bArr3[i17] & 255) * (255 - (bArr[i17] & 255))) / 255);
                                }
                            } else if (i14 == 2) {
                                if (bArr3 == null) {
                                    int i18 = i * i2;
                                    bArr3 = new byte[i18];
                                    for (int i19 = 0; i19 < i18; i19++) {
                                        bArr3[i19] = -1;
                                    }
                                }
                                bArr2 = bArr3;
                                int length3 = bArr3.length;
                                for (int i20 = 0; i20 < length3; i20++) {
                                    bArr3[i20] = (byte) (((bArr3[i20] & 255) * (bArr[i20] & 255)) / 255);
                                }
                            } else if (bArr3 == null) {
                                bArr3 = bArr;
                            } else {
                                int length4 = bArr3.length;
                                for (int DataModel_i21 = 0; DataModel_i21 < length4; DataModel_i21++) {
                                    bArr3[DataModel_i21] = (byte) Math.max(bArr3[DataModel_i21] & 255, bArr[DataModel_i21] & 255);
                                }
                            }
                            bArr3 = bArr2;
                        }
                        arrayList2 = arrayList;
                        f2 = f;
                    }
                }
                arrayList = arrayList2;
                f = f2;
                bArr = null;
                if (bArr != null) {
                }
                arrayList2 = arrayList;
                f2 = f;
            } else {
                arrayList = arrayList2;
                f = f2;
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ALPHA_8);
                createBitmap.getClass();
                try {
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.scale(1.0f / f, 1.0f / f4);
                    canvas.translate(-f3, -f5);
                    Paint paint = new Paint(1);
                    paint.setColor(-16777216);
                    canvas.drawPath(EffectDef_lpDEzQ097.EdgpIq(l7wyzh2.ezDzCv6, l7wyzh2.ul9uLJUM).f6rOkeW, paint);
                    byte[] bArr4 = new byte[i * i2];
                    int[] iArr = new int[i];
                    int i22 = 0;
                    while (i22 < i2) {
                        int i23 = pwy55fb.f6rOkeW;
                        bitmap = createBitmap;
                        int[] iArr2 = iArr;
                        int i24 = i22;
                        try {
                            bitmap.getPixels(iArr2, 0, i23, 0, i24, i23, 1);
                            int i25 = i24 * i;
                            for (int i26 = 0; i26 < i; i26++) {
                                bArr4[i25 + i26] = (byte) (iArr2[i26] >>> 24);
                            }
                            i22 = i24 + 1;
                            createBitmap = bitmap;
                            iArr = iArr2;
                        } catch (Exception unused) {
                            bitmap.recycle();
                            bArr = null;
                            if (bArr != null) {
                            }
                            arrayList2 = arrayList;
                            f2 = f;
                        } catch (Throwable th) {
                            th = th;
                            bitmap.recycle();
                            throw th;
                        }
                    }
                    createBitmap.recycle();
                    bArr = bArr4;
                } catch (Exception unused2) {
                    bitmap = createBitmap;
                } catch (Throwable th2) {
                    th = th2;
                    bitmap = createBitmap;
                }
                if (bArr != null) {
                }
                arrayList2 = arrayList;
                f2 = f;
            }
        }
        if (bArr3 == null) {
            return pwy55fb;
        }
        int i27 = i * i2;
        byte[] bArr5 = new byte[i27];
        for (int i28 = 0; i28 < i27; i28++) {
            bArr5[i28] = (byte) (((pwy55fb.ezDzCv6[i28] & 255) * (bArr3[i28] & 255)) / 255);
        }
        return new pWy55fb(i, i2, bArr5, pwy55fb.ul9uLJUM, pwy55fb.l844Z, pwy55fb.UgSSdblux, pwy55fb.HFMOOd6dn);
    }

    public static boolean lfEweIeJ(gxyqcTMAJ gxyqctmaj) {
        if (gxyqctmaj == null) {
            return true;
        }
        m9fuUr m9fuur = gxyqctmaj.f6rOkeW;
        return Math.abs(m9fuur.ezDzCv6) > 1.0E-6f && Math.abs(m9fuur.ul9uLJUM) > 1.0E-6f && Math.abs(gxyqctmaj.l844Z) > 1.0E-6f;
    }

    public static inNtt nATouEU(BiWD0 biWD0, String str) {
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        List list6;
        List list7;
        List list8;
        List list9;
        str.getClass();
        Model3D_ts1 ts1Var = hdYbi.QVd7WzeM;
        List list10 = (List) biWD0.whjgU("kfPosX").get(str);
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        if (list10 == null) {
            list10 = isrlw8zyg;
        }
        Model3D_ts1 ts1Var2 = hdYbi.QVd7WzeM;
        List list11 = (List) biWD0.whjgU("kfPosY").get(str);
        if (list11 == null) {
            list11 = isrlw8zyg;
        }
        Model3D_ts1 ts1Var3 = hdYbi.QVd7WzeM;
        List list12 = (List) biWD0.whjgU("kfPosZ").get(str);
        if (list12 == null) {
            list12 = isrlw8zyg;
        }
        Model3D_ts1 ts1Var4 = hdYbi.QVd7WzeM;
        List list13 = (List) biWD0.whjgU("kfRotateX").get(str);
        if (list13 == null) {
            list13 = isrlw8zyg;
        }
        Model3D_ts1 ts1Var5 = hdYbi.QVd7WzeM;
        List list14 = (List) biWD0.whjgU("kfRotateY").get(str);
        if (list14 == null) {
            list14 = isrlw8zyg;
        }
        Model3D_ts1 ts1Var6 = hdYbi.QVd7WzeM;
        List list15 = (List) biWD0.whjgU("kfRotate").get(str);
        if (list15 == null) {
            list15 = isrlw8zyg;
        }
        Model3D_ts1 ts1Var7 = hdYbi.QVd7WzeM;
        List list16 = (List) biWD0.whjgU("kfScale").get(str);
        if (list16 == null) {
            list16 = isrlw8zyg;
        }
        Model3D_ts1 ts1Var8 = hdYbi.QVd7WzeM;
        List list17 = (List) biWD0.whjgU("kfScaleY").get(str);
        if (list17 == null) {
            list17 = isrlw8zyg;
        }
        Model3D_ts1 ts1Var9 = hdYbi.QVd7WzeM;
        List list18 = (List) biWD0.whjgU("kfAnchorX").get(str);
        if (list18 == null) {
            list18 = isrlw8zyg;
        }
        Model3D_ts1 ts1Var10 = hdYbi.QVd7WzeM;
        List list19 = (List) biWD0.whjgU("kfAnchorY").get(str);
        if (list19 == null) {
            List list20 = list18;
            list9 = isrlw8zyg;
            list = list11;
            list2 = list12;
            list3 = list13;
            list4 = list14;
            list5 = list15;
            list6 = list16;
            list7 = list17;
            list8 = list20;
        } else {
            list = list11;
            list2 = list12;
            list3 = list13;
            list4 = list14;
            list5 = list15;
            list6 = list16;
            list7 = list17;
            list8 = list18;
            list9 = list19;
        }
        return new inNtt(list10, list, list2, list3, list4, list5, list6, list7, list8, list9);
    }

    public static final List nRQYckxJL(float f, List list) {
        if (f == TimelineKeyframeEngine.ezDzCv6 || list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AXn6vn2N aXn6vn2N = (AXn6vn2N) it.next();
            arrayList.add(AXn6vn2N.f6rOkeW(aXn6vn2N, null, 0L, aXn6vn2N.QVd7WzeM + f, null, null, null, 0, null, null, null, null, 2043));
        }
        return arrayList;
    }

    public static H2ruV nccOKIk2y(double[] dArr) {
        double atan2;
        double d;
        dArr.getClass();
        double d2 = dArr[0];
        double d3 = dArr[1];
        double d4 = dArr[2];
        double d5 = d4 * d4;
        double d6 = d5 + (d3 * d3) + (d2 * d2);
        double d7 = dArr[3];
        double sqrt = Math.sqrt((d7 * d7) + d6);
        Double valueOf = Double.valueOf(sqrt);
        if (sqrt <= 1.0E-12d) {
            valueOf = null;
        }
        if (valueOf == null) {
            return new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        }
        double doubleValue = valueOf.doubleValue();
        double d8 = dArr[0] / doubleValue;
        double Ads_d9 = dArr[1] / doubleValue;
        double Graphics_d10 = dArr[2] / doubleValue;
        double UI_d11 = dArr[3] / doubleValue;
        double d12 = Ads_d9 * Ads_d9;
        double d13 = Graphics_d10 * Graphics_d10;
        double d14 = 1.0d - ((d12 + d13) * 2.0d);
        double d15 = d8 * Ads_d9;
        double d16 = Graphics_d10 * UI_d11;
        double d17 = (d15 - d16) * 2.0d;
        double d18 = (d15 + d16) * 2.0d;
        double d19 = d8 * d8;
        double d20 = 1.0d - ((d19 + d13) * 2.0d);
        double f6rOkeW = lwH0w.f6rOkeW(Ads_d9, UI_d11, d8 * Graphics_d10, 2.0d);
        double d21 = ((d8 * UI_d11) + (Ads_d9 * Graphics_d10)) * 2.0d;
        double UI_d22 = 1.0d - ((d19 + d12) * 2.0d);
        double asin = Math.asin(EffectDef_p54LN8d.lfEweIeJ(-f6rOkeW, -1.0d, 1.0d));
        if (Math.abs(Math.cos(asin)) > 1.0E-5d) {
            d = Math.atan2(d21, UI_d22);
            atan2 = Math.atan2(d18, d14);
        } else {
            atan2 = Math.atan2(-d17, d20);
            d = 0.0d;
        }
        return new H2ruV((float) (d * 57.29577951308232d), (float) (asin * 57.29577951308232d), (float) (atan2 * 57.29577951308232d));
    }

    public static wrznDVW nxY6Wnl(long j, long j2) {
        return new wrznDVW("null_" + System.currentTimeMillis(), "Null Object", rMiNPd.NULL, xnXlp.f6rOkeW, new m9fuUr(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2016), false, null, j, j + j2, null, null, false, false, false, null, null, null, null, null, false, null, 2096736);
    }

    public static ArrayList oi1me3gJ(oc864eBag oc864ebag, rQxAQQ rqxaqq) {
        DataModel_xFIPftT xfipftt;
        DataModel_xFIPftT xfipftt2;
        DataModel_EyVXRY eyVXRY;
        DataModel_xFIPftT xfipftt3;
        int[] iArr;
        DataModel_xFIPftT xfipftt4;
        DataModel_EyVXRY eyVXRY2;
        int i;
        ArrayList arrayList;
        oc864eBag oc864ebag2;
        DataModel_EyVXRY eyVXRY3;
        int[] iArr2;
        int i2;
        oc864eBag oc864ebag3 = oc864ebag;
        rQxAQQ rqxaqq2 = rqxaqq;
        oc864ebag3.getClass();
        int[] iArr3 = oc864ebag3.whjgU;
        ArrayList arrayList2 = oc864ebag3.f6rOkeW;
        rqxaqq2.getClass();
        rQxAQQ.f6rOkeW(iArr3.length / 3, rqxaqq2.whjgU, "triangles");
        rQxAQQ.f6rOkeW(arrayList2.size(), rqxaqq2.ezDzCv6, "vertices");
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int[] iArr4 = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr4[i3] = -1;
        }
        DataModel_EyVXRY eyVXRY4 = new DataModel_EyVXRY();
        eyVXRY4.ADIKda = new ArrayList(Math.min(65535, Math.min(arrayList2.size(), 1024)));
        DataModel_EyVXRY eyVXRY5 = new DataModel_EyVXRY();
        eyVXRY5.ADIKda = new short[Math.min(iArr3.length, 4096)];
        DataModel_xFIPftT xfipftt5 = new DataModel_xFIPftT();
        int[] iArr5 = new int[Math.min(65535, arrayList2.size())];
        DataModel_EyVXRY eyVXRY6 = new DataModel_EyVXRY();
        eyVXRY6.ADIKda = "default";
        DataModel_xFIPftT xfipftt6 = new DataModel_xFIPftT();
        xfipftt6.ADIKda = -1;
        DataModel_EyVXRY eyVXRY7 = eyVXRY5;
        DataModel_xFIPftT xfipftt7 = new DataModel_xFIPftT();
        for (WZGFILxZ1 wZGFILxZ1 : oc864ebag3.ezDzCv6) {
            String str = wZGFILxZ1.ezDzCv6;
            int i4 = wZGFILxZ1.ul9uLJUM;
            DataModel_xFIPftT xfipftt8 = xfipftt5;
            if (EffectDef_kpF3wsvz.efpUr(str, eyVXRY6.ADIKda) && i4 == xfipftt6.ADIKda) {
                eyVXRY = eyVXRY6;
                xfipftt = xfipftt7;
                xfipftt2 = xfipftt6;
                xfipftt3 = xfipftt8;
            } else {
                DataModel_xFIPftT xfipftt9 = xfipftt6;
                oc864eBag oc864ebag4 = oc864ebag3;
                DataModel_EyVXRY eyVXRY8 = eyVXRY7;
                tGbU5au(xfipftt8, arrayList3, eyVXRY4, eyVXRY8, eyVXRY6, xfipftt9, xfipftt7, rqxaqq2, iArr4, iArr5, oc864ebag4);
                xfipftt = xfipftt7;
                xfipftt2 = xfipftt9;
                eyVXRY7 = eyVXRY8;
                eyVXRY = eyVXRY6;
                xfipftt3 = xfipftt8;
            }
            int[] iArr6 = iArr4;
            eyVXRY.ADIKda = wZGFILxZ1.ezDzCv6;
            xfipftt2.ADIKda = i4;
            int i5 = wZGFILxZ1.f6rOkeW;
            Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(i5, wZGFILxZ1.whjgU + i5), 3);
            int i6 = QsFrG.ADIKda;
            int i7 = QsFrG.AAWjF6fH;
            int Ads_i8 = QsFrG.QVd7WzeM;
            if ((Ads_i8 <= 0 || i6 > i7) && (Ads_i8 >= 0 || i7 > i6)) {
                iArr4 = iArr6;
                xfipftt5 = xfipftt3;
                xfipftt6 = xfipftt2;
                xfipftt7 = xfipftt;
                rqxaqq2 = rqxaqq;
                eyVXRY6 = eyVXRY;
                oc864ebag3 = oc864ebag;
            } else {
                int UI_i9 = i6;
                while (true) {
                    int i10 = iArr3[UI_i9];
                    int i11 = iArr3[UI_i9 + 1];
                    iArr = iArr3;
                    int i12 = iArr[UI_i9 + 2];
                    int[] iArr7 = iArr6;
                    if (((ArrayList) eyVXRY4.ADIKda).size() + (iArr6[i10] < 0 ? 1 : 0) + ((i11 == i10 || iArr6[i11] >= 0) ? 0 : 1) + ((i12 == i10 || i12 == i11 || iArr6[i12] >= 0) ? 0 : 1) > 65535) {
                        DataModel_xFIPftT xfipftt10 = xfipftt3;
                        DataModel_EyVXRY eyVXRY9 = eyVXRY;
                        DataModel_EyVXRY eyVXRY10 = eyVXRY7;
                        DataModel_xFIPftT xfipftt11 = xfipftt2;
                        DataModel_xFIPftT xfipftt12 = xfipftt;
                        i = i11;
                        tGbU5au(xfipftt10, arrayList3, eyVXRY4, eyVXRY10, eyVXRY9, xfipftt11, xfipftt12, rqxaqq, iArr7, iArr5, oc864ebag);
                        xfipftt3 = xfipftt10;
                        iArr6 = iArr7;
                        eyVXRY2 = eyVXRY9;
                        xfipftt6 = xfipftt11;
                        xfipftt4 = xfipftt12;
                        eyVXRY7 = eyVXRY10;
                        arrayList = arrayList3;
                        eyVXRY3 = eyVXRY4;
                        iArr2 = iArr5;
                        i2 = i10;
                        oc864ebag2 = oc864ebag;
                    } else {
                        xfipftt4 = xfipftt;
                        iArr6 = iArr7;
                        eyVXRY2 = eyVXRY;
                        i = i11;
                        xfipftt6 = xfipftt2;
                        arrayList = arrayList3;
                        oc864ebag2 = oc864ebag;
                        eyVXRY3 = eyVXRY4;
                        iArr2 = iArr5;
                        i2 = i10;
                    }
                    rinpGNjq6(iArr6, eyVXRY3, iArr2, oc864ebag2, xfipftt3, eyVXRY7, i2);
                    rinpGNjq6(iArr6, eyVXRY3, iArr2, oc864ebag2, xfipftt3, eyVXRY7, i);
                    rinpGNjq6(iArr6, eyVXRY3, iArr2, oc864ebag2, xfipftt3, eyVXRY7, i12);
                    iArr5 = iArr2;
                    eyVXRY4 = eyVXRY3;
                    if (UI_i9 == i7) {
                        break;
                    }
                    UI_i9 += Ads_i8;
                    arrayList3 = arrayList;
                    eyVXRY = eyVXRY2;
                    xfipftt2 = xfipftt6;
                    iArr3 = iArr;
                    xfipftt = xfipftt4;
                }
                DataModel_EyVXRY eyVXRY11 = eyVXRY2;
                iArr4 = iArr6;
                xfipftt5 = xfipftt3;
                eyVXRY6 = eyVXRY11;
                oc864ebag3 = oc864ebag;
                arrayList3 = arrayList;
                iArr3 = iArr;
                xfipftt7 = xfipftt4;
                rqxaqq2 = rqxaqq;
            }
        }
        tGbU5au(xfipftt5, arrayList3, eyVXRY4, eyVXRY7, eyVXRY6, xfipftt6, xfipftt7, rqxaqq2, iArr4, iArr5, oc864ebag3);
        return arrayList3;
    }

    public static final AXn6vn2N qLct9R1Ik(List list, ArrayList arrayList, long j) {
        AXn6vn2N aXn6vn2N = (AXn6vn2N) BVWVeKmIb.rhcemTaC(list, Nz1TwXGk(j, list));
        if (aXn6vn2N != null) {
            if (aXn6vn2N.AAWjF6fH != j) {
                aXn6vn2N = null;
            }
            if (aXn6vn2N != null) {
                return aXn6vn2N;
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            List list2 = (List) obj;
            AXn6vn2N aXn6vn2N2 = (AXn6vn2N) BVWVeKmIb.rhcemTaC(list2, Nz1TwXGk(j, list2));
            if (aXn6vn2N2 != null) {
                AXn6vn2N aXn6vn2N3 = aXn6vn2N2.AAWjF6fH == j ? aXn6vn2N2 : null;
                if (aXn6vn2N3 != null) {
                    return AXn6vn2N.f6rOkeW(aXn6vn2N3, EffectDef_yk.UhKhm3qDn(), 0L, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, null, null, 2046);
                }
            }
        }
        return new AXn6vn2N(null, j, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, null, null, 2041);
    }

    public static boolean rDKpR1(double d, double[] dArr) {
        dArr.getClass();
        double abs = Math.abs(dArr[3]);
        if (abs > 1.0d) {
            abs = 1.0d;
        }
        return (Math.acos(abs) * 2.0d) * 57.29577951308232d < d;
    }

    public static final void rinpGNjq6(int[] iArr, DataModel_EyVXRY eyVXRY, int[] iArr2, oc864eBag oc864ebag, DataModel_xFIPftT xfipftt, DataModel_EyVXRY eyVXRY2, int i) {
        int i2 = iArr[i];
        if (i2 < 0) {
            i2 = ((ArrayList) eyVXRY.ADIKda).size();
            iArr2[i2] = i;
            ((ArrayList) eyVXRY.ADIKda).add(oc864ebag.f6rOkeW.get(i));
            iArr[i] = i2;
        }
        int i3 = xfipftt.ADIKda;
        short[] sArr = (short[]) eyVXRY2.ADIKda;
        if (i3 == sArr.length) {
            eyVXRY2.ADIKda = Arrays.copyOf(sArr, Math.min(oc864ebag.whjgU.length, sArr.length * 2));
        }
        short[] sArr2 = (short[]) eyVXRY2.ADIKda;
        int i4 = xfipftt.ADIKda;
        xfipftt.ADIKda = i4 + 1;
        sArr2[i4] = (short) i2;
    }

    public static double[] rj2oTU(H2ruV h2ruV, float f) {
        h2ruV.getClass();
        float f2 = h2ruV.f6rOkeW;
        float f3 = h2ruV.whjgU;
        float f4 = h2ruV.ezDzCv6;
        double sqrt = Math.sqrt((f4 * f4) + (f3 * f3) + (f2 * f2));
        if (sqrt < 1.0E-12d || Math.abs(f) > Float.MAX_VALUE) {
            return YjE2wtb2();
        }
        double d = (f * 0.017453292519943295d) / 2.0d;
        double sin = Math.sin(d) / sqrt;
        return new double[]{f2 * sin, f3 * sin, f4 * sin, Math.cos(d)};
    }

    public static final void tGbU5au(DataModel_xFIPftT xfipftt, ArrayList arrayList, DataModel_EyVXRY eyVXRY, DataModel_EyVXRY eyVXRY2, DataModel_EyVXRY eyVXRY3, DataModel_xFIPftT xfipftt2, DataModel_xFIPftT xfipftt3, rQxAQQ rqxaqq, int[] iArr, int[] iArr2, oc864eBag oc864ebag) {
        int i = xfipftt.ADIKda;
        if (i == 0) {
            return;
        }
        arrayList.add(new HCty0((List) eyVXRY.ADIKda, Arrays.copyOf((short[]) eyVXRY2.ADIKda, i), (String) eyVXRY3.ADIKda, xfipftt2.ADIKda));
        xfipftt3.ADIKda = ((ArrayList) eyVXRY.ADIKda).size() + xfipftt3.ADIKda;
        rQxAQQ.f6rOkeW(arrayList.size(), rqxaqq.ul9uLJUM, "chunks");
        rQxAQQ.f6rOkeW(xfipftt3.ADIKda, rqxaqq.ezDzCv6, "vertices");
        int size = ((Collection) eyVXRY.ADIKda).size();
        for (int i2 = 0; i2 < size; i2++) {
            iArr[iArr2[i2]] = -1;
        }
        eyVXRY.ADIKda = new ArrayList(Math.min(65535, Math.min(oc864ebag.f6rOkeW.size(), 1024)));
        xfipftt.ADIKda = 0;
    }

    public static String u7AVZt5(Context context, boolean Ads_z) {
        String str;
        Object qTFpCLH;
        String str2;
        context.getClass();
        StringBuilder sb = new StringBuilder();
        String str3 = "Keyflow";
        if (Ads_z && ((Boolean) pQcyLM.f6rOkeW.getValue()).booleanValue()) {
            str3 = "Keyflow NFP";
        }
        sb.append(str3 + " " + Timeline_xc1.ADIKda + " (build " + Timeline_xc1.AAWjF6fH + ", " + Timeline_xc1.QVd7WzeM + ")");
        sb.append('\n');
        String str4 = Build.MANUFACTURER;
        String str5 = Build.MODEL;
        StringBuilder sb2 = new StringBuilder("Device: ");
        sb2.append(str4);
        sb2.append(" ");
        sb2.append(str5);
        sb.append(sb2.toString());
        sb.append('\n');
        sb.append(H6OWkXZ5h.qLct9R1Ik("Android: ", Build.VERSION.RELEASE, " (API ", Build.VERSION.SDK_INT, ")"));
        sb.append('\n');
        String[] strArr = Build.SUPPORTED_ABIS;
        strArr.getClass();
        String str6 = strArr.length == 0 ? null : strArr[0];
        if (str6 == null) {
            str6 = "unknown";
        }
        sb.append("ABI: ".concat(str6));
        sb.append('\n');
        String VIhQS3 = EffectDef_r20.VIhQS3();
        if (VIhQS3 != null) {
            sb.append("GPU: ".concat(VIhQS3));
            sb.append('\n');
        }
        czmLhNTR czmlhntr = EffectShapeDefinitions.AAWjF6fH;
        if (czmlhntr != null) {
            int i = czmlhntr.l844Z;
            if (i != czmlhntr.ezDzCv6) {
                str2 = " → " + i + " dpi (UI ×" + String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(czmlhntr.whjgU)}, 1)) + ")";
            } else {
                str2 = "";
            }
            int i2 = czmlhntr.ul9uLJUM;
            int i3 = czmlhntr.ezDzCv6;
            int i4 = DisplayMetrics.DENSITY_DEVICE_STABLE;
            String str7 = czmlhntr.f6rOkeW.ADIKda;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(i2);
            sb3.append("dp wide, ");
            sb3.append(i3);
            sb3.append(" dpi (stock ");
            sb3.append(i4);
            str = x81uH1X.wZgCypW(sb3, ")", str2, ", size=", str7);
        } else {
            str = null;
        }
        if (str != null) {
            sb.append("Display: ".concat(str));
            sb.append('\n');
        }
        try {
            String rDKpR12 = EffectDef_t4.rDKpR1(context);
            boolean M2b6zB = FrFCZD.M2b6zB(rDKpR12);
            qTFpCLH = rDKpR12;
            if (M2b6zB) {
                qTFpCLH = null;
            }
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        String str8 = (String) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
        if (str8 != null) {
            sb.append("Tester: ".concat(str8));
            sb.append('\n');
        }
        return sb.toString();
    }

    public static List udFZ2CUi(TIe1hOChq tIe1hOChq, LRzXLP lRzXLP, FvyDl fvyDl, ArrayList arrayList, Float f) {
        int i;
        float f2;
        SW62Fp7sx sW62Fp7sx;
        float f3;
        float f4;
        float f5;
        float f6;
        ArrayList arrayList2 = arrayList;
        lRzXLP.getClass();
        float UI_f7 = lRzXLP.l844Z;
        fvyDl.getClass();
        if (arrayList2.isEmpty()) {
            return iSrlW8ZYG.ADIKda;
        }
        dFMsijD dfmsijd = new dFMsijD();
        dfmsijd.ETXmI = new ArrayList();
        dfmsijd.AAWjF6fH = new ArrayList();
        dfmsijd.QVd7WzeM = new ArrayList();
        dfmsijd.ADIKda = tIe1hOChq.whjgU;
        List list = tIe1hOChq.f6rOkeW;
        VlqFMIt vlqFMIt = (VlqFMIt) BVWVeKmIb.Jtx7w0m(list);
        if (vlqFMIt != null) {
            dFMsijD.f6rOkeW(dfmsijd, vlqFMIt.f6rOkeW, vlqFMIt.whjgU);
        }
        int whjgU = tIe1hOChq.whjgU();
        int i2 = 0;
        while (true) {
            if (i2 >= whjgU) {
                break;
            }
            VlqFMIt vlqFMIt2 = (VlqFMIt) list.get(i2);
            i2++;
            VlqFMIt vlqFMIt3 = (VlqFMIt) list.get(i2 % list.size());
            float f8 = vlqFMIt2.f6rOkeW;
            float Ads_f9 = vlqFMIt2.whjgU;
            float f10 = vlqFMIt2.l844Z + f8;
            float f11 = Ads_f9 + vlqFMIt2.UgSSdblux;
            float f12 = vlqFMIt3.f6rOkeW;
            float f13 = f12 + vlqFMIt3.ezDzCv6;
            float f14 = vlqFMIt3.whjgU;
            SEssj sEssj = new SEssj(f8, Ads_f9, f10, f11, f13, f14 + vlqFMIt3.ul9uLJUM, f12, f14);
            int i3 = sEssj.ezDzCv6() ? 1 : 24;
            while (true) {
                float f15 = i / i3;
                dFMsijD.f6rOkeW(dfmsijd, sEssj.HFMOOd6dn(f15), sEssj.pCMOplmOO(f15));
                i = i != i3 ? i + 1 : 1;
            }
        }
        if (f != null) {
            f2 = f.floatValue();
        } else {
            Iterator it = arrayList2.iterator();
            if (!it.hasNext()) {
                Analytics_hLre3N.yzolvGg();
                return null;
            }
            float f16 = ((sAD3B3i) it.next()).ezDzCv6;
            while (it.hasNext()) {
                f16 = Math.min(f16, ((sAD3B3i) it.next()).ezDzCv6);
            }
            f2 = f16;
        }
        yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(arrayList2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = udFZ2CUi.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it2;
            if (!vga4y9fVar.QVd7WzeM) {
                break;
            }
            Object next = vga4y9fVar.next();
            Float valueOf = Float.valueOf(((sAD3B3i) arrayList2.get(((Number) next).intValue())).ezDzCv6);
            Object obj = linkedHashMap.get(valueOf);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(valueOf, obj);
            }
            ((List) obj).add(next);
        }
        float[] fArr = new float[arrayList2.size()];
        Iterator it3 = linkedHashMap.values().iterator();
        while (true) {
            int i4 = 2;
            if (!it3.hasNext()) {
                float f17 = f2;
                float f18 = TimelineKeyframeEngine.ezDzCv6;
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                int size = arrayList2.size();
                int i5 = 0;
                int i6 = 0;
                while (i6 < size) {
                    Object obj2 = arrayList2.get(i6);
                    i6++;
                    int i7 = i5 + 1;
                    if (i5 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    sAD3B3i sad3b3i = (sAD3B3i) obj2;
                    float f19 = fArr[i5];
                    boolean Ads_z = lRzXLP.whjgU;
                    ArrayList arrayList4 = (ArrayList) dfmsijd.AAWjF6fH;
                    ArrayList arrayList5 = (ArrayList) dfmsijd.QVd7WzeM;
                    ArrayList arrayList6 = (ArrayList) dfmsijd.ETXmI;
                    if (arrayList6.size() < i4 || dfmsijd.ul9uLJUM() <= 1.0E-5f) {
                        Float f20 = (Float) BVWVeKmIb.Jtx7w0m(arrayList6);
                        float floatValue = f20 != null ? f20.floatValue() : f18;
                        Float f21 = (Float) BVWVeKmIb.Jtx7w0m(arrayList4);
                        f3 = f18;
                        sW62Fp7sx = new SW62Fp7sx(floatValue, f21 != null ? f21.floatValue() : f18, Ads_z ? -1.0f : 1.0f, f3);
                    } else {
                        if (Ads_z) {
                            f19 = dfmsijd.ul9uLJUM() - f19;
                        }
                        if (dfmsijd.ADIKda) {
                            f19 = (dfmsijd.ul9uLJUM() + (f19 % dfmsijd.ul9uLJUM())) % dfmsijd.ul9uLJUM();
                            if (Ads_z && f19 == f18) {
                                f19 = dfmsijd.ul9uLJUM();
                            }
                        }
                        int NypfFTf = oq9Xze3p.NypfFTf(arrayList5);
                        int Ads_i8 = 1;
                        while (Ads_i8 < NypfFTf) {
                            int UI_i9 = (Ads_i8 + NypfFTf) >>> 1;
                            if (((Number) arrayList5.get(UI_i9)).floatValue() < f19) {
                                Ads_i8 = UI_i9 + 1;
                            } else {
                                NypfFTf = UI_i9;
                            }
                        }
                        float floatValue2 = ((Number) arrayList5.get(Ads_i8)).floatValue();
                        int i10 = Ads_i8 - 1;
                        Object obj3 = arrayList5.get(i10);
                        obj3.getClass();
                        float floatValue3 = floatValue2 - ((Number) obj3).floatValue();
                        float floatValue4 = ((Number) arrayList6.get(Ads_i8)).floatValue();
                        Object obj4 = arrayList6.get(i10);
                        obj4.getClass();
                        float floatValue5 = (floatValue4 - ((Number) obj4).floatValue()) / floatValue3;
                        float floatValue6 = ((Number) arrayList4.get(Ads_i8)).floatValue();
                        Object obj5 = arrayList4.get(i10);
                        obj5.getClass();
                        float floatValue7 = (floatValue6 - ((Number) obj5).floatValue()) / floatValue3;
                        Object obj6 = arrayList5.get(i10);
                        obj6.getClass();
                        float floatValue8 = f19 - ((Number) obj6).floatValue();
                        float f22 = Ads_z ? -1.0f : 1.0f;
                        sW62Fp7sx = new SW62Fp7sx((floatValue5 * floatValue8) + ((Number) arrayList6.get(i10)).floatValue(), (floatValue8 * floatValue7) + ((Number) arrayList4.get(i10)).floatValue(), floatValue5 * f22, floatValue7 * f22);
                        f3 = f18;
                    }
                    float f23 = sad3b3i.ezDzCv6;
                    float f24 = f23 - f17;
                    float f25 = sW62Fp7sx.ul9uLJUM;
                    float f26 = sW62Fp7sx.f6rOkeW - (f25 * f24);
                    float f27 = sW62Fp7sx.ezDzCv6;
                    float f28 = (f24 * f27) + sW62Fp7sx.whjgU;
                    boolean z2 = lRzXLP.ezDzCv6;
                    arrayList3.add(new SW62Fp7sx(f26, f28, z2 ? f27 : 1.0f, z2 ? f25 : f3, (sad3b3i.f6rOkeW + sad3b3i.whjgU) / 2.0f, f23, f27, f25));
                    arrayList2 = arrayList;
                    i5 = i7;
                    f18 = f3;
                    i4 = 2;
                }
                return arrayList3;
            }
            List list2 = (List) it3.next();
            Iterator it4 = list2.iterator();
            if (!it4.hasNext()) {
                Analytics_hLre3N.yzolvGg();
                return null;
            }
            int intValue = ((Number) it4.next()).intValue();
            float f29 = ((sAD3B3i) arrayList2.get(intValue)).f6rOkeW + ((sAD3B3i) arrayList2.get(intValue)).ul9uLJUM;
            while (it4.hasNext()) {
                int intValue2 = ((Number) it4.next()).intValue();
                f29 = Math.min(f29, ((sAD3B3i) arrayList2.get(intValue2)).f6rOkeW + ((sAD3B3i) arrayList2.get(intValue2)).ul9uLJUM);
            }
            Iterator it5 = list2.iterator();
            if (!it5.hasNext()) {
                Analytics_hLre3N.yzolvGg();
                return null;
            }
            int intValue3 = ((Number) it5.next()).intValue();
            float f30 = ((sAD3B3i) arrayList2.get(intValue3)).whjgU + ((sAD3B3i) arrayList2.get(intValue3)).ul9uLJUM;
            while (it5.hasNext()) {
                int intValue4 = ((Number) it5.next()).intValue();
                f30 = Math.max(f30, ((sAD3B3i) arrayList2.get(intValue4)).whjgU + ((sAD3B3i) arrayList2.get(intValue4)).ul9uLJUM);
            }
            int intValue5 = ((Number) BVWVeKmIb.K54fJgGL(list2)).intValue();
            int intValue6 = ((Number) BVWVeKmIb.Kw4VCW3(list2)).intValue();
            float f31 = ((((sAD3B3i) arrayList2.get(intValue5)).f6rOkeW + ((sAD3B3i) arrayList2.get(intValue5)).whjgU) / 2.0f) + ((sAD3B3i) arrayList2.get(intValue5)).ul9uLJUM;
            float f32 = ((((sAD3B3i) arrayList2.get(intValue6)).f6rOkeW + ((sAD3B3i) arrayList2.get(intValue6)).whjgU) / 2.0f) + ((sAD3B3i) arrayList2.get(intValue6)).ul9uLJUM;
            float ul9uLJUM = (dfmsijd.ul9uLJUM() - UI_f7) - lRzXLP.UgSSdblux;
            int i11 = LsJQc.f6rOkeW[fvyDl.ordinal()];
            float f33 = (i11 != i ? (i11 == 2 || i11 == 3) ? ul9uLJUM - (f30 - f29) : 0.0f : (ul9uLJUM - (f30 - f29)) / 2.0f) + UI_f7;
            Iterator it6 = list2.iterator();
            int i12 = 0;
            while (it6.hasNext()) {
                int i13 = i12 + 1;
                int intValue7 = ((Number) it6.next()).intValue();
                float f34 = f29;
                sAD3B3i sad3b3i2 = (sAD3B3i) arrayList2.get(intValue7);
                float f35 = UI_f7;
                float f36 = ((sad3b3i2.f6rOkeW + sad3b3i2.whjgU) / 2.0f) + sad3b3i2.ul9uLJUM;
                if (lRzXLP.ul9uLJUM) {
                    f4 = f36;
                    if (list2.size() > 1) {
                        float f37 = f32 - f31;
                        if (Math.abs(f37) > 1.0E-5f) {
                            f5 = f2;
                            f6 = v9PYFr2V.whjgU(ul9uLJUM, f37, i12 / (list2.size() - 1), (f35 + f4) - f31);
                            fArr[intValue7] = f6;
                            i12 = i13;
                            f29 = f34;
                            UI_f7 = f35;
                            f2 = f5;
                            i = 1;
                        }
                    }
                } else {
                    f4 = f36;
                }
                f5 = f2;
                f6 = (f33 + f4) - f34;
                fArr[intValue7] = f6;
                i12 = i13;
                f29 = f34;
                UI_f7 = f35;
                f2 = f5;
                i = 1;
            }
        }
    }

    public static wrznDVW v1apS(long j) {
        int i = 7;
        return new wrznDVW("cam_".concat(FrFCZD.DVehOvVpO(6, EffectDef_yk.UhKhm3qDn())), "Camera", rMiNPd.CAMERA, new Qcmk62(TimelineKeyframeEngine.ezDzCv6, i, (String) null), new m9fuUr(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2047), false, null, 0L, j, null, null, true, false, false, null, null, null, null, null, false, null, 2094688);
    }

    public static final List vm8bbaTX(float f, List list) {
        if (f == 1.0f || list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AXn6vn2N) it.next()).whjgU(new HlQXtZ6tK(f, 11)));
        }
        return arrayList;
    }

    public static float vnhhF08tq(wrznDVW wrzndvw, float f, DataModel_yluye yluyeVar) {
        LRzXLP lRzXLP;
        char c;
        float f2;
        int i;
        float f3;
        Iterator it;
        Float valueOf;
        float f4;
        float f5;
        Float valueOf2;
        Float valueOf3;
        wrzndvw.getClass();
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        yNf4kkN ynf4kkn = bR5hKZl9 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl9 : null;
        if (ynf4kkn != null) {
            String str = ynf4kkn.f6rOkeW;
            float f6 = ynf4kkn.pCMOplmOO;
            TIe1hOChq LjzdkTaiR2 = LjzdkTaiR(wrzndvw, ynf4kkn);
            if (LjzdkTaiR2 != null && (lRzXLP = ynf4kkn.K9OlLG) != null) {
                boolean Ads_z = lRzXLP.ul9uLJUM;
                float UI_f7 = lRzXLP.UgSSdblux;
                float f8 = lRzXLP.l844Z;
                float[] wG8XtF2 = EffectDef_mkhcLAB.wG8XtF(Timeline_xc1.LjzdkTaiR(LjzdkTaiR2));
                if (wG8XtF2 != null) {
                    float Ads_f9 = ynf4kkn.whjgU * f;
                    float floatValue = yluyeVar != null ? ((Number) yluyeVar.ADIKda).floatValue() : f6;
                    if (floatValue < TimelineKeyframeEngine.ezDzCv6) {
                        floatValue = 0.0f;
                    }
                    int i2 = 1;
                    if (yluyeVar != null) {
                        f2 = ((Number) yluyeVar.AAWjF6fH).floatValue();
                        c = 0;
                    } else {
                        float f10 = Ads_f9 * ynf4kkn.QVd7WzeM;
                        int i3 = 0;
                        for (int i4 = 0; i4 < str.length(); i4++) {
                            if (str.charAt(i4) == '\n') {
                                i3++;
                            }
                        }
                        c = 0;
                        f2 = (i3 + 1) * f10;
                    }
                    if (f2 < TimelineKeyframeEngine.ezDzCv6) {
                        f2 = 0.0f;
                    }
                    Iterator it2 = ynf4kkn.LyrUgTu.iterator();
                    float f11 = 1.0f;
                    float f12 = 0.0f;
                    while (true) {
                        i = i2;
                        if (!it2.hasNext()) {
                            break;
                        }
                        Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) it2.next();
                        if (xsf5ve8ae.ul9uLJUM) {
                            float abs = Math.abs(xsf5ve8ae.LjzdkTaiR);
                            Iterator it3 = xsf5ve8ae.nxY6Wnl.iterator();
                            if (it3.hasNext()) {
                                f3 = f2;
                                float abs2 = Math.abs(((AXn6vn2N) it3.next()).QVd7WzeM);
                                while (it3.hasNext()) {
                                    abs2 = Math.max(abs2, Math.abs(((AXn6vn2N) it3.next()).QVd7WzeM));
                                    it2 = it2;
                                }
                                it = it2;
                                valueOf = Float.valueOf(abs2);
                            } else {
                                f3 = f2;
                                it = it2;
                                valueOf = null;
                            }
                            f12 += Math.max(abs, valueOf != null ? valueOf.floatValue() : TimelineKeyframeEngine.ezDzCv6) * str.length();
                            float abs3 = Math.abs(xsf5ve8ae.qLct9R1Ik) / 100.0f;
                            float abs4 = Math.abs(xsf5ve8ae.rj2oTU) / 100.0f;
                            Iterator it4 = xsf5ve8ae.IexGxNR.iterator();
                            if (it4.hasNext()) {
                                f4 = 100.0f;
                                float abs5 = Math.abs(((AXn6vn2N) it4.next()).QVd7WzeM);
                                while (it4.hasNext()) {
                                    abs5 = Math.max(abs5, Math.abs(((AXn6vn2N) it4.next()).QVd7WzeM));
                                    abs3 = abs3;
                                }
                                f5 = abs3;
                                valueOf2 = Float.valueOf(abs5);
                            } else {
                                f5 = abs3;
                                f4 = 100.0f;
                                valueOf2 = null;
                            }
                            float floatValue2 = (valueOf2 != null ? valueOf2.floatValue() : f4) / f4;
                            Iterator it5 = xsf5ve8ae.BeCsUfuE.iterator();
                            if (it5.hasNext()) {
                                float abs6 = Math.abs(((AXn6vn2N) it5.next()).QVd7WzeM);
                                while (it5.hasNext()) {
                                    abs6 = Math.max(abs6, Math.abs(((AXn6vn2N) it5.next()).QVd7WzeM));
                                }
                                valueOf3 = Float.valueOf(abs6);
                            } else {
                                valueOf3 = null;
                            }
                            float floatValue3 = valueOf3 != null ? valueOf3.floatValue() : f4;
                            float[] fArr = new float[4];
                            fArr[c] = f5;
                            fArr[i] = abs4;
                            fArr[2] = floatValue2;
                            fArr[3] = floatValue3 / f4;
                            f11 = Timeline_vOY1MgJ.IexGxNR(f11, fArr);
                            i2 = i;
                            f2 = f3;
                            it2 = it;
                        } else {
                            i2 = i;
                        }
                    }
                    float f13 = f2 * f11;
                    float f14 = f13 - wG8XtF2[c];
                    float f15 = f13 - wG8XtF2[i];
                    float f16 = (wG8XtF2[2] + f13) - f6;
                    float f17 = (wG8XtF2[3] + f13) - ynf4kkn.ADIKda;
                    float[] fArr2 = new float[4];
                    fArr2[c] = f14;
                    fArr2[i] = f15;
                    fArr2[2] = f16;
                    fArr2[3] = f17;
                    float IexGxNR = Timeline_vOY1MgJ.IexGxNR(TimelineKeyframeEngine.ezDzCv6, fArr2);
                    if (LjzdkTaiR2.whjgU) {
                        return IexGxNR;
                    }
                    float EdgpIq = EffectDef_mkhcLAB.EdgpIq(LjzdkTaiR2);
                    float f18 = floatValue + f12;
                    if (!Ads_z) {
                        int i5 = LsJQc.f6rOkeW[ynf4kkn.HFMOOd6dn.ordinal()];
                        if (i5 == i) {
                            f8 = (((f8 + EdgpIq) - UI_f7) - f18) / 2.0f;
                        } else if (i5 == 2 || i5 == 3) {
                            f8 = (EdgpIq - UI_f7) - f18;
                        }
                    }
                    float f19 = Ads_z ? EdgpIq - UI_f7 : f8 + f18;
                    float f20 = -f8;
                    float f21 = -f19;
                    float f22 = f8 - EdgpIq;
                    float f23 = f19 - EdgpIq;
                    float[] fArr3 = new float[4];
                    fArr3[c] = f20;
                    fArr3[1] = f21;
                    fArr3[2] = f22;
                    fArr3[3] = f23;
                    return Timeline_vOY1MgJ.IexGxNR(TimelineKeyframeEngine.ezDzCv6, fArr3) + IexGxNR;
                }
            }
        }
        return TimelineKeyframeEngine.ezDzCv6;
    }

    public static final double w1oFEcp8(float f) {
        return (f * 0.017453292519943295d) / 2.0d;
    }

    public static double[] wDcZsq(double[] dArr) {
        return new double[]{-dArr[0], -dArr[1], -dArr[2], dArr[3]};
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x012f, code lost:
    
        if (r9.equals("repeater_randomize") == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0156, code lost:
    
        r10 = new java.util.ArrayList();
        r11 = r12.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0163, code lost:
    
        if (r11.hasNext() == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0165, code lost:
    
        r0 = r11.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0172, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(((defpackage.HyAptSK) r0).whjgU, r9) == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0174, code lost:
    
        r10.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0178, code lost:
    
        r11 = new java.util.ArrayList();
        r0 = r10.size();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0184, code lost:
    
        if (r2 >= r0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0186, code lost:
    
        r5 = r10.get(r2);
        r2 = r2 + 1;
        r3 = (java.lang.Float) ((defpackage.HyAptSK) r5).ul9uLJUM.get("seed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0196, code lost:
    
        if (r3 == null) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0198, code lost:
    
        r11.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x019c, code lost:
    
        r10 = defpackage.BVWVeKmIb.veVFw0SX(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01a4, code lost:
    
        if (r12.isEmpty() == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01a7, code lost:
    
        r11 = r12.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01af, code lost:
    
        if (r11.hasNext() == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01bd, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(((defpackage.HyAptSK) r11.next()).whjgU, r9) == false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01bf, code lost:
    
        r11 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01c8, code lost:
    
        if (r10.contains(java.lang.Float.valueOf(r11)) != false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01cc, code lost:
    
        if (r11 != 1.0f) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01d2, code lost:
    
        if (r12.isEmpty() == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01d5, code lost:
    
        r0 = r12.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01dd, code lost:
    
        if (r0.hasNext() == false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01df, code lost:
    
        r2 = (defpackage.HyAptSK) r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01eb, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r2.whjgU, r9) == false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01f3, code lost:
    
        if (r2.ul9uLJUM.get("seed") != null) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01fe, code lost:
    
        r11 = r11 + 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01f6, code lost:
    
        r1.put("seed", java.lang.Float.valueOf(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0137, code lost:
    
        if (r9.equals("repeater") != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x013e, code lost:
    
        if (r9.equals("repeater_morph") == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0148, code lost:
    
        if (r9.equals("repeater_color") == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0152, code lost:
    
        if (r9.equals("repeater_stagger") == false) goto L93;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinkedHashMap wG8XtF(String str, float f, float f2, List list, Set set) {
        str.getClass();
        set.getClass();
        Float valueOf = Float.valueOf(f);
        Float f3 = null;
        if (Math.abs(f) > Float.MAX_VALUE || f <= 1.0f) {
            valueOf = null;
        }
        float floatValue = valueOf != null ? valueOf.floatValue() : 200.0f;
        Float valueOf2 = Float.valueOf(f2);
        if (Math.abs(f2) <= Float.MAX_VALUE && f2 > 1.0f) {
            f3 = valueOf2;
        }
        float floatValue2 = f3 != null ? f3.floatValue() : 200.0f;
        float max = Math.max(floatValue, floatValue2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        switch (str.hashCode()) {
            case -1422241156:
                if (str.equals("repeater_path")) {
                    linkedHashMap.put("sizeX", Float.valueOf(4.0f * max));
                    linkedHashMap.put("sizeY", Float.valueOf(2.6f * max));
                    linkedHashMap.put("waveAmplitude", Float.valueOf(0.6f * max));
                    linkedHashMap.put("waveLength", Float.valueOf(max * 2.0f));
                    break;
                }
                break;
            case -1142157935:
                if (str.equals("repeater_morph")) {
                    linkedHashMap.put("size", Float.valueOf(max * 4.0f));
                    break;
                }
                break;
            case -436781176:
                if (str.equals("repeater")) {
                    linkedHashMap.put("cellX", Float.valueOf(floatValue * 1.15f));
                    linkedHashMap.put("cellY", Float.valueOf(floatValue2 * 1.15f));
                    linkedHashMap.put("spacing", Float.valueOf(1.15f * max));
                    linkedHashMap.put("stepX", Float.valueOf(0.9f * floatValue));
                    linkedHashMap.put("radius", Float.valueOf(1.6f * max));
                    linkedHashMap.put("spread", Float.valueOf(max * 0.32f));
                    linkedHashMap.put("areaX", Float.valueOf(floatValue * 5.0f));
                    linkedHashMap.put("areaY", Float.valueOf(floatValue2 * 5.0f));
                    break;
                }
                break;
            case 146735240:
                if (str.equals("repeater_proximity")) {
                    linkedHashMap.put("radius", Float.valueOf(max * 1.8f));
                    break;
                }
                break;
        }
        switch (str.hashCode()) {
            case -1239880202:
                break;
            case -1151398932:
                break;
            case -1142157935:
                break;
            case -436781176:
                break;
            case -190756422:
                break;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!set.contains((String) entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap2;
    }

    public static final boolean wZgCypW(ArrayList arrayList, long j, long j2) {
        AXn6vn2N aXn6vn2N;
        if (j2 - j > 1 && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                bDihOsQ CaRhJh1 = CaRhJh1(j, j2, (List) obj);
                if (((CaRhJh1 == null || (aXn6vn2N = CaRhJh1.f6rOkeW) == null) ? null : aXn6vn2N.ETXmI) == d24Zke.HOLD) {
                    return true;
                }
            }
        }
        return false;
    }

    public wrznDVW A05T2PMh(long j, String str) {
        str.getClass();
        x6BCUG VIhQS3 = VIhQS3(str);
        return new wrznDVW("shape_" + str + "_" + System.currentTimeMillis(), VIhQS3.f6rOkeW, rMiNPd.SHAPE, new dqe5KkZ(VIhQS3.ezDzCv6, Timeline_an1.nRQYckxJL(VIhQS3.whjgU) & 4294967295L, VIhQS3.pCMOplmOO, VIhQS3.ADIKda, VIhQS3.UgSSdblux, VIhQS3.ul9uLJUM, VIhQS3.l844Z, VIhQS3.HFMOOd6dn, 6156), new m9fuUr(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2016), false, null, j, j + 5000, null, null, false, false, false, null, null, null, null, null, false, null, 2096736);
    }

    @Override // defpackage.VyuNBw
    public Map AAWjF6fH(PoseTrack_gUo9vfan guo9vfan) {
        guo9vfan.getClass();
        return null;
    }

    @Override // defpackage.VyuNBw
    public J3bWI ADIKda(PoseTrack_gUo9vfan guo9vfan, Float f, Collection collection, boolean Ads_z) {
        guo9vfan.getClass();
        return rDFDM.f6rOkeW;
    }

    @Override // defpackage.VyuNBw
    public Map ETXmI(PoseTrack_gUo9vfan guo9vfan, Float f) {
        guo9vfan.getClass();
        return null;
    }

    @Override // defpackage.VyuNBw
    public AQxJ86p36 HFMOOd6dn(PoseTrack_gUo9vfan guo9vfan) {
        guo9vfan.getClass();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object O6GpiiET(Context context, Timeline_CIEeezFy cIEeezFy, xIoW1C xiow1c, String str, long j, long j2, ZoQjxgQI zoQjxgQI) {
        g0k98qR g0k98qr;
        int i;
        ExecutorService executorService;
        if (zoQjxgQI instanceof g0k98qR) {
            g0k98qr = (g0k98qR) zoQjxgQI;
            int i2 = g0k98qr.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g0k98qr.ETXmI = i2 - Integer.MIN_VALUE;
                g0k98qR g0k98qr2 = g0k98qr;
                Object obj = g0k98qr2.AAWjF6fH;
                i = g0k98qr2.ETXmI;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    int i3 = xiow1c.f6rOkeW;
                    int i4 = xiow1c.whjgU;
                    int max = Math.max(1, i3);
                    int max2 = Math.max(1, i4);
                    float min = Math.min(1.0f, 1024.0f / Math.max(max, max2));
                    int[] iArr = {Math.max(1, ModelVideoImportPipeline.JYycKj(max * min)), Math.max(1, ModelVideoImportPipeline.JYycKj(max2 * min))};
                    ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                    try {
                        newSingleThreadExecutor.getClass();
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        ypHWXh yphwxh = new ypHWXh(newSingleThreadExecutor);
                        GLRender_VX2ki4cp8 vX2ki4cp8 = new GLRender_VX2ki4cp8(context, iArr, xiow1c, cIEeezFy, str, j, j2, null);
                        g0k98qr2.ADIKda = newSingleThreadExecutor;
                        g0k98qr2.ETXmI = 1;
                        obj = EffectDef_kpF3wsvz.K54fJgGL(yphwxh, vX2ki4cp8, g0k98qr2);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (obj == chvqd) {
                            return chvqd;
                        }
                        executorService = newSingleThreadExecutor;
                    } catch (Throwable th2) {
                        th = th2;
                        executorService = newSingleThreadExecutor;
                        executorService.shutdown();
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    executorService = g0k98qr2.ADIKda;
                    try {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        executorService.shutdown();
                        throw th;
                    }
                }
                executorService.shutdown();
                return obj;
            }
        }
        g0k98qr = new g0k98qR(this, zoQjxgQI);
        g0k98qR g0k98qr22 = g0k98qr;
        Object obj2 = g0k98qr22.AAWjF6fH;
        i = g0k98qr22.ETXmI;
        if (i != 0) {
        }
        executorService.shutdown();
        return obj2;
    }

    @Override // defpackage.VyuNBw
    public H2ruV QVd7WzeM(PoseTrack_gUo9vfan guo9vfan, Float f, String str, H2ruV h2ruV) {
        guo9vfan.getClass();
        str.getClass();
        h2ruV.getClass();
        return null;
    }

    @Override // defpackage.w3qLGIUo8
    public boolean UgSSdblux(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.l3RCqHWn
    public Object ezDzCv6(t1 t1Var) {
        Object ADIKda = t1Var.ADIKda(new oOwmwT(tpdBX5TzA.class, Executor.class));
        ADIKda.getClass();
        return new ypHWXh((Executor) ADIKda);
    }

    @Override // defpackage.Hawi2
    public RIs4oPKOG f6rOkeW() {
        return yzolvGg;
    }

    @Override // defpackage.Hawi2
    public bf7HG getLayoutDirection() {
        return ETXmI;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x01c6, code lost:
    
        r29 = r1;
        r1 = android.os.SystemClock.uptimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01d0, code lost:
    
        if ((r7.flags & 4) == 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01d2, code lost:
    
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01d8, code lost:
    
        r1 = r7.presentationTimeUs;
        r0 = r7.size;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01dc, code lost:
    
        if (r0 <= 0) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01e0, code lost:
    
        if (r1 <= r29) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01e2, code lost:
    
        UI_r6.releaseOutputBuffer(r13, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ea, code lost:
    
        r17 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01ec, code lost:
    
        if (r0 <= 0) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01f0, code lost:
    
        if (r1 < r8) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01f2, code lost:
    
        r14 = UI_r6.getOutputImage(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01f6, code lost:
    
        if (r14 == null) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01f8, code lost:
    
        r0 = r3.invoke(r14, new java.lang.Integer(r15));
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0201, code lost:
    
        r14.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0205, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0206, code lost:
    
        r14.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0209, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01d6, code lost:
    
        r14 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x027d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x015b A[Catch: all -> 0x016f, TryCatch #11 {all -> 0x016f, blocks: (B:18:0x014e, B:20:0x015b, B:22:0x0163, B:24:0x0169, B:26:0x0177, B:29:0x0185, B:30:0x019f, B:32:0x01c0, B:43:0x01c6, B:47:0x01d8, B:51:0x01e2, B:57:0x01f2, B:61:0x0201, B:63:0x020e, B:65:0x0213, B:73:0x0206, B:74:0x0209, B:35:0x0298, B:39:0x02ab, B:40:0x02b2), top: B:17:0x014e }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01c6 A[EDGE_INSN: B:42:0x01c6->B:43:0x01c6 BREAK  A[LOOP:0: B:17:0x014e->B:37:0x02a4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x024a -> B:13:0x0254). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0268 -> B:14:0x0275). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object kYyJL6z(String str, long j, long j2, HZG6iE9 hZG6iE9, GDlMcAC gDlMcAC, ZoQjxgQI zoQjxgQI) {
        MediaCodec_WudQn2 wudQn2;
        MediaCodec mediaCodec;
        MediaExtractor mediaExtractor;
        Object qTFpCLH;
        Object obj;
        long j3;
        int i;
        int i2;
        MediaCodec.BufferInfo bufferInfo;
        MediaCodec mediaCodec2;
        long uptimeMillis;
        int i3;
        HZG6iE9 hZG6iE92;
        GDlMcAC gDlMcAC2;
        MediaCodec mediaCodec3;
        MediaExtractor mediaExtractor2;
        MediaCodec_WudQn2 wudQn22;
        long j4;
        Integer wDcZsq2;
        long j5;
        int i4;
        int i5;
        int dequeueOutputBuffer;
        long j6;
        long uptimeMillis2;
        long j7;
        int i6;
        int i7;
        int Ads_i8;
        long j8;
        long j9;
        int UI_i9;
        HZG6iE9 hZG6iE93;
        long j10;
        int i10;
        int i11;
        MediaCodec.BufferInfo bufferInfo2;
        long j11;
        long j12;
        int i12;
        int i13;
        if (!(zoQjxgQI instanceof MediaCodec_WudQn2) || (mediaExtractor = (i13 = (wudQn2 = (MediaCodec_WudQn2) zoQjxgQI).kYyJL6z) & Integer.MIN_VALUE) == 0) {
            wudQn2 = new MediaCodec_WudQn2(this, zoQjxgQI);
        } else {
            wudQn2.kYyJL6z = i13 - Integer.MIN_VALUE;
        }
        Object obj2 = wudQn2.v1apS;
        int i14 = wudQn2.kYyJL6z;
        try {
            if (i14 != 0) {
                if (i14 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_i9 = wudQn2.O6GpiiET;
                j11 = wudQn2.VqSO4Lt;
                i11 = wudQn2.rGxYDgGQl;
                i10 = wudQn2.rj2oTU;
                int i15 = wudQn2.qLct9R1Ik;
                long j13 = wudQn2.K9OlLG;
                long j14 = wudQn2.wZgCypW;
                MediaCodec.BufferInfo bufferInfo3 = wudQn2.LyrUgTu;
                mediaCodec2 = wudQn2.yzolvGg;
                MediaCodec mediaCodec4 = wudQn2.ETXmI;
                MediaExtractor mediaExtractor3 = wudQn2.QVd7WzeM;
                GDlMcAC gDlMcAC3 = wudQn2.AAWjF6fH;
                hZG6iE93 = wudQn2.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj2);
                j10 = j14;
                bufferInfo2 = bufferInfo3;
                i = i15;
                j8 = j13;
                mediaCodec3 = mediaCodec4;
                mediaExtractor2 = mediaExtractor3;
                gDlMcAC2 = gDlMcAC3;
                wudQn22 = wudQn2;
                int i16 = i11;
                hZG6iE92 = hZG6iE93;
                i3 = i16;
                long j15 = j10;
                i6 = UI_i9;
                i7 = i10;
                Ads_i8 = i;
                long j16 = j11;
                bufferInfo = bufferInfo2;
                j9 = j16;
                j3 = j15;
                if (i6 == 0) {
                    long j17 = j8;
                    i2 = i7;
                    j4 = j17;
                    uptimeMillis = j9;
                    i = Ads_i8;
                    while (true) {
                        try {
                            EffectDef_gFtJR2g0.DeqBrqJkz(wudQn22.getContext());
                            j5 = uptimeMillis;
                            if (i3 != 0) {
                                i4 = i3;
                                int dequeueInputBuffer = mediaCodec2.dequeueInputBuffer(10000L);
                                if (dequeueInputBuffer >= 0) {
                                    ByteBuffer inputBuffer = mediaCodec2.getInputBuffer(dequeueInputBuffer);
                                    int readSampleData = inputBuffer != null ? mediaExtractor2.readSampleData(inputBuffer, 0) : -1;
                                    if (readSampleData >= 0 && mediaExtractor2.getSampleTime() <= j4 + 500000) {
                                        mediaCodec2.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, mediaExtractor2.getSampleTime(), 0);
                                        mediaExtractor2.advance();
                                    }
                                    mediaCodec2.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                    i5 = 1;
                                    dequeueOutputBuffer = mediaCodec2.dequeueOutputBuffer(bufferInfo, 10000L);
                                    if (dequeueOutputBuffer >= 0) {
                                        break;
                                    }
                                    j12 = j4;
                                    i12 = i5;
                                    if (SystemClock.uptimeMillis() - j5 > 8000) {
                                        throw new IllegalStateException("tracker decoder stalled");
                                    }
                                    j4 = j12;
                                    i3 = i12;
                                    uptimeMillis = j5;
                                }
                            } else {
                                i4 = i3;
                            }
                            i5 = i4;
                            dequeueOutputBuffer = mediaCodec2.dequeueOutputBuffer(bufferInfo, 10000L);
                            if (dequeueOutputBuffer >= 0) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            mediaCodec = mediaCodec3;
                            mediaExtractor = mediaExtractor2;
                            if (mediaCodec != null) {
                            }
                            try {
                                mediaExtractor.release();
                                throw th;
                            } catch (Throwable unused) {
                                throw th;
                            }
                        }
                    }
                }
                mediaCodec = mediaCodec3;
                mediaExtractor = mediaExtractor2;
                try {
                    Boolean bool = Boolean.TRUE;
                    if (mediaCodec != null) {
                        try {
                            mediaCodec.stop();
                        } catch (Throwable unused2) {
                        }
                        try {
                            mediaCodec.release();
                        } catch (Throwable unused3) {
                        }
                    }
                    try {
                        mediaExtractor.release();
                    } catch (Throwable unused4) {
                    }
                    return bool;
                } catch (Throwable th2) {
                    th = th2;
                    if (mediaCodec != null) {
                        try {
                            mediaCodec.stop();
                        } catch (Throwable unused5) {
                        }
                        try {
                            mediaCodec.release();
                        } catch (Throwable unused6) {
                        }
                    }
                    mediaExtractor.release();
                    throw th;
                }
            }
            UI_s6jImW7A.rGxYDgGQl(obj2);
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str);
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(24);
                    qTFpCLH = new Integer((extractMetadata == null || (wDcZsq2 = IfHYK.wDcZsq(10, extractMetadata)) == null) ? 0 : wDcZsq2.intValue());
                } finally {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Throwable unused7) {
                    }
                }
            } catch (Throwable th3) {
                qTFpCLH = new DataModel_QTFpCLH(th3);
            }
            Object num = new Integer(0);
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = num;
            }
            int intValue = ((Number) qTFpCLH).intValue();
            mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(str);
                Iterator it = EffectDef_p54LN8d.rinpGNjq6(0, mediaExtractor.getTrackCount()).iterator();
                while (true) {
                    if (!((vga4y9f) it).QVd7WzeM) {
                        obj = null;
                        break;
                    }
                    try {
                        obj = ((vga4y9f) it).next();
                        String string = mediaExtractor.getTrackFormat(((Number) obj).intValue()).getString("mime");
                        if (string != null && string.startsWith("video/")) {
                            break;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        mediaCodec = null;
                        if (mediaCodec != null) {
                        }
                        mediaExtractor.release();
                        throw th;
                    }
                }
                Integer num2 = (Integer) obj;
                if (num2 == null) {
                    Boolean bool2 = Boolean.FALSE;
                    try {
                        mediaExtractor.release();
                    } catch (Throwable unused8) {
                    }
                    return bool2;
                }
                int intValue2 = num2.intValue();
                mediaExtractor.selectTrack(intValue2);
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(intValue2);
                trackFormat.getClass();
                String string2 = trackFormat.getString("mime");
                if (string2 == null) {
                    Boolean bool3 = Boolean.FALSE;
                    try {
                        mediaExtractor.release();
                    } catch (Throwable unused9) {
                    }
                    return bool3;
                }
                trackFormat.setInteger("color-format", 2135033992);
                trackFormat.setInteger("priority", 1);
                MediaCodec createDecoderByType = MediaCodec.createDecoderByType(string2);
                createDecoderByType.getClass();
                createDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                createDecoderByType.start();
                j3 = j;
                mediaExtractor.seekTo(j3, 0);
                i = intValue;
                i2 = intValue2;
                bufferInfo = new MediaCodec.BufferInfo();
                mediaCodec2 = createDecoderByType;
                uptimeMillis = SystemClock.uptimeMillis();
                i3 = 0;
                hZG6iE92 = hZG6iE9;
                gDlMcAC2 = gDlMcAC;
                mediaCodec3 = mediaCodec2;
                mediaExtractor2 = mediaExtractor;
                wudQn22 = wudQn2;
                j4 = j2;
                while (true) {
                    EffectDef_gFtJR2g0.DeqBrqJkz(wudQn22.getContext());
                    j5 = uptimeMillis;
                    if (i3 != 0) {
                    }
                    i5 = i4;
                    dequeueOutputBuffer = mediaCodec2.dequeueOutputBuffer(bufferInfo, 10000L);
                    if (dequeueOutputBuffer >= 0) {
                    }
                    j4 = j12;
                    i3 = i12;
                    uptimeMillis = j5;
                }
                mediaCodec = mediaCodec3;
                mediaExtractor = mediaExtractor2;
                Boolean bool4 = Boolean.TRUE;
                if (mediaCodec != null) {
                }
                mediaExtractor.release();
                return bool4;
            } catch (Throwable th5) {
                th = th5;
                mediaCodec = null;
            }
            Object obj3 = null;
            mediaCodec2.releaseOutputBuffer(dequeueOutputBuffer, false);
            if (obj3 == null) {
                i7 = i2;
                i3 = i5;
                Ads_i8 = i;
                j8 = j6;
                j9 = uptimeMillis2;
                if (i6 == 0) {
                }
                mediaCodec = mediaCodec3;
                mediaExtractor = mediaExtractor2;
                Boolean bool42 = Boolean.TRUE;
                if (mediaCodec != null) {
                }
                mediaExtractor.release();
                return bool42;
            }
            Long l = new Long(j7);
            wudQn22.ADIKda = hZG6iE92;
            wudQn22.AAWjF6fH = gDlMcAC2;
            wudQn22.QVd7WzeM = mediaExtractor2;
            wudQn22.ETXmI = mediaCodec3;
            wudQn22.yzolvGg = mediaCodec2;
            wudQn22.LyrUgTu = bufferInfo;
            wudQn22.wZgCypW = j3;
            wudQn22.K9OlLG = j6;
            wudQn22.qLct9R1Ik = i;
            wudQn22.rj2oTU = i2;
            int i17 = i5;
            wudQn22.rGxYDgGQl = i17;
            wudQn22.VqSO4Lt = uptimeMillis2;
            UI_i9 = i6;
            wudQn22.O6GpiiET = UI_i9;
            wudQn22.kYyJL6z = 1;
            Object whjgU = gDlMcAC2.whjgU(obj3, l, wudQn22);
            cHVQD chvqd = cHVQD.ADIKda;
            if (whjgU == chvqd) {
                return chvqd;
            }
            hZG6iE93 = hZG6iE92;
            j10 = j3;
            i10 = i2;
            i11 = i17;
            j8 = j6;
            bufferInfo2 = bufferInfo;
            j11 = uptimeMillis2;
            int i162 = i11;
            hZG6iE92 = hZG6iE93;
            i3 = i162;
            long j152 = j10;
            i6 = UI_i9;
            i7 = i10;
            Ads_i8 = i;
            long j162 = j11;
            bufferInfo = bufferInfo2;
            j9 = j162;
            j3 = j152;
            if (i6 == 0) {
            }
            mediaCodec = mediaCodec3;
            mediaExtractor = mediaExtractor2;
            Boolean bool422 = Boolean.TRUE;
            if (mediaCodec != null) {
            }
            mediaExtractor.release();
            return bool422;
        } catch (Throwable th6) {
            th = th6;
            mediaCodec = 1;
        }
    }

    @Override // defpackage.Hawi2
    public long l844Z() {
        return 9205357640488583168L;
    }

    @Override // defpackage.VyuNBw
    public H2ruV pCMOplmOO(PoseTrack_gUo9vfan guo9vfan, String str, String str2, H2ruV h2ruV) {
        guo9vfan.getClass();
        str.getClass();
        str2.getClass();
        h2ruV.getClass();
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bc, code lost:
    
        if (r0 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b6, code lost:
    
        if (r0 == r15) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e3, code lost:
    
        if (r4 == r15) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0140 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object rGxYDgGQl(wrznDVW wrzndvw, List list, long j, Long l, VflyhM vflyhM, ZoQjxgQI zoQjxgQI) {
        fMO6TW fmo6tw;
        int i;
        float whjgU;
        float f6rOkeW;
        List list2;
        float f;
        float f2;
        long j2;
        float f3;
        List list3;
        Object K54fJgGL;
        pWy55fb pwy55fb;
        wrznDVW wrzndvw2 = wrzndvw;
        List list4 = list;
        long j3 = j;
        if (zoQjxgQI instanceof fMO6TW) {
            fmo6tw = (fMO6TW) zoQjxgQI;
            int i2 = fmo6tw.K9OlLG;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fmo6tw.K9OlLG = i2 - Integer.MIN_VALUE;
                fMO6TW fmo6tw2 = fmo6tw;
                Object obj = fmo6tw2.LyrUgTu;
                i = fmo6tw2.K9OlLG;
                Skjdi skjdi = null;
                cHVQD chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    k2Ltq f6rOkeW2 = wrzndvw2.f6rOkeW();
                    whjgU = f6rOkeW2.whjgU();
                    f6rOkeW = f6rOkeW2.f6rOkeW();
                    if (whjgU > TimelineKeyframeEngine.ezDzCv6 && f6rOkeW > TimelineKeyframeEngine.ezDzCv6) {
                        BR5hKZl9 bR5hKZl9 = wrzndvw2.ul9uLJUM;
                        if (bR5hKZl9 instanceof bDB2c) {
                            NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                            Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                            Graphics_Sbnio7rPS sbnio7rPS = new Graphics_Sbnio7rPS(bR5hKZl9, whjgU, f6rOkeW, null);
                            fmo6tw2.ADIKda = wrzndvw2;
                            fmo6tw2.AAWjF6fH = list4;
                            fmo6tw2.QVd7WzeM = j3;
                            fmo6tw2.ETXmI = whjgU;
                            fmo6tw2.yzolvGg = f6rOkeW;
                            fmo6tw2.K9OlLG = 1;
                            obj = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, sbnio7rPS, fmo6tw2);
                        } else if (bR5hKZl9 instanceof FLGIkr) {
                            NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                            ztdEs0i ztdes0i = new ztdEs0i(wrzndvw2, bR5hKZl9, whjgU, f6rOkeW, list4, l, null);
                            whjgU = whjgU;
                            f3 = f6rOkeW;
                            list3 = list4;
                            fmo6tw2.ADIKda = wrzndvw2;
                            fmo6tw2.AAWjF6fH = list3;
                            fmo6tw2.QVd7WzeM = j3;
                            fmo6tw2.ETXmI = whjgU;
                            fmo6tw2.yzolvGg = f3;
                            fmo6tw2.K9OlLG = 2;
                            K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd2, ztdes0i, fmo6tw2);
                        } else if (((bR5hKZl9 instanceof yNf4kkN) || (bR5hKZl9 instanceof dqe5KkZ) || (bR5hKZl9 instanceof osrqzj57) || (bR5hKZl9 instanceof I3SCFW)) && vflyhM != null) {
                            NYQxJsd nYQxJsd3 = c3510L.f6rOkeW;
                            qjhlQy0 qjhlqy0 = K7AczM5.f6rOkeW.LyrUgTu;
                            list2 = list;
                            Graphics_BhT142hia bhT142hia = new Graphics_BhT142hia(wrzndvw2, whjgU, f6rOkeW, j3, vflyhM, null);
                            fmo6tw2.ADIKda = wrzndvw2;
                            fmo6tw2.AAWjF6fH = list2;
                            fmo6tw2.QVd7WzeM = j3;
                            fmo6tw2.ETXmI = whjgU;
                            fmo6tw2.yzolvGg = f6rOkeW;
                            fmo6tw2.K9OlLG = 3;
                            obj = EffectDef_kpF3wsvz.K54fJgGL(qjhlqy0, bhT142hia, fmo6tw2);
                            if (obj != chvqd) {
                                f = whjgU;
                                f2 = f6rOkeW;
                                j2 = j3;
                                pwy55fb = (pWy55fb) obj;
                                if (pwy55fb != null) {
                                }
                            }
                        }
                    }
                    return null;
                }
                if (i == 1) {
                    float f4 = fmo6tw2.yzolvGg;
                    whjgU = fmo6tw2.ETXmI;
                    long j4 = fmo6tw2.QVd7WzeM;
                    list4 = fmo6tw2.AAWjF6fH;
                    wrznDVW wrzndvw3 = fmo6tw2.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    j3 = j4;
                    f6rOkeW = f4;
                    wrzndvw2 = wrzndvw3;
                    pwy55fb = (pWy55fb) obj;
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
                        float f5 = fmo6tw2.yzolvGg;
                        float f6 = fmo6tw2.ETXmI;
                        j2 = fmo6tw2.QVd7WzeM;
                        List list5 = fmo6tw2.AAWjF6fH;
                        wrznDVW wrzndvw4 = fmo6tw2.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        list2 = list5;
                        f = f6;
                        f2 = f5;
                        wrzndvw2 = wrzndvw4;
                        pwy55fb = (pWy55fb) obj;
                        if (pwy55fb != null) {
                            f6rOkeW = f2;
                            whjgU = f;
                            list4 = list2;
                            j3 = j2;
                            if (!(wrzndvw2.ul9uLJUM instanceof FLGIkr)) {
                                return pwy55fb;
                            }
                            NYQxJsd nYQxJsd4 = c3510L.f6rOkeW;
                            Graphics_RyQn1YFc ryQn1YFc = new Graphics_RyQn1YFc(pwy55fb, wrzndvw2, list4, skjdi, 29);
                            fmo6tw2.ADIKda = null;
                            fmo6tw2.AAWjF6fH = null;
                            fmo6tw2.QVd7WzeM = j3;
                            fmo6tw2.ETXmI = whjgU;
                            fmo6tw2.yzolvGg = f6rOkeW;
                            fmo6tw2.K9OlLG = 4;
                            Object K54fJgGL2 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd4, ryQn1YFc, fmo6tw2);
                            if (K54fJgGL2 != chvqd) {
                                return K54fJgGL2;
                            }
                        }
                        return null;
                    }
                    float UI_f7 = fmo6tw2.yzolvGg;
                    whjgU = fmo6tw2.ETXmI;
                    long j5 = fmo6tw2.QVd7WzeM;
                    List list6 = fmo6tw2.AAWjF6fH;
                    wrznDVW wrzndvw5 = fmo6tw2.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    j3 = j5;
                    K54fJgGL = obj;
                    f3 = UI_f7;
                    list3 = list6;
                    wrzndvw2 = wrzndvw5;
                    list4 = list3;
                    pwy55fb = (pWy55fb) K54fJgGL;
                    f6rOkeW = f3;
                    if (!(wrzndvw2.ul9uLJUM instanceof FLGIkr)) {
                    }
                }
                return chvqd;
            }
        }
        fmo6tw = new fMO6TW(this, zoQjxgQI);
        fMO6TW fmo6tw22 = fmo6tw;
        Object obj2 = fmo6tw22.LyrUgTu;
        i = fmo6tw22.K9OlLG;
        Skjdi skjdi2 = null;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
        return chvqd2;
    }

    public String toString() {
        switch (this.ADIKda) {
            case 21:
                return "Default stack-based caller finder";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.eal0ih
    public Rect ul9uLJUM(Activity activity) {
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object invoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            invoke.getClass();
            return new Rect((Rect) invoke);
        } catch (Exception e) {
            if ((e instanceof NoSuchFieldException) || (e instanceof NoSuchMethodException) || (e instanceof IllegalAccessException) || (e instanceof InvocationTargetException)) {
                return UI_KM7m9.AAWjF6fH.ul9uLJUM(activity);
            }
            throw e;
        }
    }

    @Override // defpackage.w3qLGIUo8
    public void whjgU(O4vlU o4vlU) {
        o4vlU.clear();
    }

    @Override // defpackage.kSsNXz1
    public long yzolvGg(ZsGXTw2sM zsGXTw2sM, int i) {
        return ((QM13DLl5f) zsGXTw2sM.yzolvGg).AAWjF6fH(i);
    }
}
