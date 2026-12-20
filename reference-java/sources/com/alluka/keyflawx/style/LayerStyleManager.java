package com.alluka.keyflawx.style;

import com.alluka.keyflawx.playback.FrameStepManager;
import com.alluka.keyflawx.playback.MotionBlurLayerManager;
import com.alluka.keyflawx.playback.PreRenderCacheManager;
import defpackage.BR5hKZl9;
import defpackage.DtCPkAhvHS;
import defpackage.EDdrGK7h;
import defpackage.Gs0LuPN;
import defpackage.MPkTA3x;
import defpackage.NVU1I76T;
import defpackage.OeH2scV0n;
import defpackage.QigpcTxW;
import defpackage.SpeIa36AK;
import defpackage.V5wTnZ;
import defpackage.V89bSX2BkV;
import defpackage.Xke4AdRM;
import defpackage.Yh9SB1;
import defpackage.YsU7tp;
import defpackage.dqe5KkZ;
import defpackage.lpDEzQ097;
import defpackage.qcMlACWN;
import defpackage.sBdI1DoRUZ;
import defpackage.tw5kSC8X;
import defpackage.wrznDVW;
import defpackage.yAS1mhXis2;
import defpackage.yNf4kkN;
import defpackage.zZMjorsI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class LayerStyleManager {
    public static V5wTnZ CGCJaHsiIM;
    public static volatile String GKq38MfC;
    public static volatile long UHRdfFZU;
    public static final yAS1mhXis2 c3kDDFvK3;
    public static volatile String gF9zmS4;
    public static final ConcurrentHashMap VjuiSz15 = new ConcurrentHashMap();
    public static final AtomicInteger GNJJJSAf = new AtomicInteger(1);

    static {
        HashMap hashMap = new HashMap(8);
        hashMap.put("shadow_color", new EDdrGK7h("shadow_color", "Warna Bayangan"));
        hashMap.put("shadow_size", new EDdrGK7h("shadow_size", "Ukuran Bayangan"));
        hashMap.put("shadow_alpha", new EDdrGK7h("shadow_alpha", "Alpha Bayangan"));
        hashMap.put("shadow_pos_x", new EDdrGK7h("shadow_pos_x", "Posisi X Bayangan"));
        hashMap.put("shadow_pos_y", new EDdrGK7h("shadow_pos_y", "Posisi Y Bayangan"));
        hashMap.put("shadow_pos", new EDdrGK7h("shadow_pos", "Posisi Bayangan"));
        hashMap.put("border_color", new EDdrGK7h("border_color", "Warna Border"));
        hashMap.put("border_size", new EDdrGK7h("border_size", "Ukuran Border"));
        Collections.unmodifiableMap(hashMap);
        c3kDDFvK3 = new yAS1mhXis2();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006c, code lost:
    
        if (r11 > 0.01f) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final QigpcTxW CGCJaHsiIM(String str, long j, boolean z) {
        boolean z2;
        QigpcTxW qigpcTxW;
        zZMjorsI hwGIq43 = hwGIq43(str);
        if (hwGIq43 == null) {
            return new QigpcTxW(false, -16777216, 15.0f, MPkTA3x.ezDzCv6, 12.0f, 12.0f, false, 0, -16777216, MPkTA3x.ezDzCv6);
        }
        synchronized (hwGIq43) {
            try {
                float GKq38MfC2 = GKq38MfC(hwGIq43, "shadow_size", j);
                float GKq38MfC3 = GKq38MfC(hwGIq43, "shadow_alpha", j);
                float GKq38MfC4 = GKq38MfC(hwGIq43, "shadow_pos_x", j);
                float GKq38MfC5 = GKq38MfC(hwGIq43, "shadow_pos_y", j);
                int gF9zmS42 = gF9zmS4(hwGIq43, "shadow_color", j);
                float GKq38MfC6 = GKq38MfC(hwGIq43, "border_size", j);
                int gF9zmS43 = gF9zmS4(hwGIq43, "border_color", j);
                int i = hwGIq43.sJLpDVHI;
                boolean w0KhwPmH4 = w0KhwPmH4(hwGIq43, "shadow_alpha");
                boolean w0KhwPmH42 = w0KhwPmH4(hwGIq43, "border_size");
                boolean z3 = false;
                if (z) {
                    z2 = hwGIq43.VjuiSz15 && GKq38MfC3 > 0.01f;
                    if (hwGIq43.c3kDDFvK3) {
                    }
                    qigpcTxW = new QigpcTxW(z2, gF9zmS42, GKq38MfC2, GKq38MfC3, GKq38MfC4, GKq38MfC5, z3, i, gF9zmS43, GKq38MfC6);
                } else {
                    z2 = (hwGIq43.VjuiSz15 || w0KhwPmH4 || GKq38MfC3 > 0.01f) && GKq38MfC3 > 0.01f;
                    if ((hwGIq43.c3kDDFvK3 || w0KhwPmH42 || GKq38MfC6 > 0.01f) && GKq38MfC6 > 0.01f) {
                        z3 = true;
                    }
                    qigpcTxW = new QigpcTxW(z2, gF9zmS42, GKq38MfC2, GKq38MfC3, GKq38MfC4, GKq38MfC5, z3, i, gF9zmS43, GKq38MfC6);
                }
            } catch (Throwable th) {
                throw th;
            }
            throw th;
        }
        return qigpcTxW;
    }

    public static final void DPcYq08IPM(String str) {
        zZMjorsI hwGIq43;
        if (VjuiSz15.isEmpty()) {
            return;
        }
        try {
            NVU1I76T CGCJaHsiIM2 = FrameStepManager.CGCJaHsiIM();
            if (CGCJaHsiIM2 == null || CGCJaHsiIM2.ul9uLJUM == null || CGCJaHsiIM2.pCMOplmOO() || (hwGIq43 = hwGIq43(wMfnL4Ss(str))) == null || hwGIq43.PQeTSVc.isEmpty()) {
                return;
            }
            CGCJaHsiIM2.ul9uLJUM.getValue();
        } catch (Throwable unused) {
        }
    }

    public static final void G6qHT2S(String str, int i, boolean z) {
        if (str.length() == 0) {
            return;
        }
        int max = Math.max(0, Math.min(2, i));
        zZMjorsI PQeTSVc = PQeTSVc(str);
        synchronized (PQeTSVc) {
            PQeTSVc.sJLpDVHI = max;
            if (z && PQeTSVc.be1UVu8 <= 0.01f) {
                PQeTSVc.be1UVu8 = 18.0f;
            }
        }
        iAaOLnv();
    }

    public static final void GEi5BTC(String str, boolean z) {
        if (str.length() == 0) {
            return;
        }
        zZMjorsI PQeTSVc = PQeTSVc(str);
        synchronized (PQeTSVc) {
            if (z) {
                try {
                    if (PQeTSVc.be1UVu8 <= 0.01f) {
                        PQeTSVc.be1UVu8 = 18.0f;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            PQeTSVc.c3kDDFvK3 = z;
        }
        iAaOLnv();
    }

    public static float GKq38MfC(zZMjorsI zzmjorsi, String str, long j) {
        List list = (List) zzmjorsi.PQeTSVc.get(str);
        if (list == null || list.isEmpty()) {
            return IIZXRTC(zzmjorsi, str);
        }
        int size = list.size();
        int i = 0;
        if (j <= ((V89bSX2BkV) list.get(0)).VjuiSz15 || size == 1) {
            return ((V89bSX2BkV) list.get(0)).GNJJJSAf;
        }
        int i2 = size - 1;
        V89bSX2BkV v89bSX2BkV = (V89bSX2BkV) list.get(i2);
        if (j >= v89bSX2BkV.VjuiSz15) {
            return v89bSX2BkV.GNJJJSAf;
        }
        while (i < i2) {
            V89bSX2BkV v89bSX2BkV2 = (V89bSX2BkV) list.get(i);
            i++;
            V89bSX2BkV v89bSX2BkV3 = (V89bSX2BkV) list.get(i);
            long j2 = v89bSX2BkV2.VjuiSz15;
            if (j >= j2) {
                long j3 = v89bSX2BkV3.VjuiSz15;
                if (j <= j3) {
                    long j4 = j3 - j2;
                    if (j4 <= 0) {
                        return v89bSX2BkV3.GNJJJSAf;
                    }
                    float f = (float) ((j - j2) / j4);
                    float f2 = v89bSX2BkV2.GNJJJSAf;
                    return VjuiSz15(str, ((v89bSX2BkV3.GNJJJSAf - f2) * f) + f2);
                }
            }
        }
        return IIZXRTC(zzmjorsi, str);
    }

    public static final void GNJJJSAf() {
        if (GKq38MfC != null) {
            GKq38MfC = null;
            int i = GNJJJSAf.get();
            try {
                V5wTnZ v5wTnZ = CGCJaHsiIM;
                if (v5wTnZ != null) {
                    v5wTnZ.setValue(Integer.valueOf(i));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static float IIZXRTC(zZMjorsI zzmjorsi, String str) {
        switch (str.hashCode()) {
            case -1563765824:
                return !str.equals("shadow_size") ? MPkTA3x.ezDzCv6 : zzmjorsi.CGCJaHsiIM;
            case -1248643713:
                return !str.equals("shadow_alpha") ? MPkTA3x.ezDzCv6 : zzmjorsi.gF9zmS4;
            case -1234698898:
                return !str.equals("shadow_pos_x") ? MPkTA3x.ezDzCv6 : zzmjorsi.UHRdfFZU;
            case -1234698897:
                return !str.equals("shadow_pos_y") ? MPkTA3x.ezDzCv6 : zzmjorsi.GKq38MfC;
            case 748806196:
                return !str.equals("border_size") ? MPkTA3x.ezDzCv6 : zzmjorsi.be1UVu8;
            default:
                return MPkTA3x.ezDzCv6;
        }
    }

    public static final void KFWzVXZUa() {
        try {
            if (CGCJaHsiIM == null) {
                CGCJaHsiIM = lpDEzQ097.Nz1TwXGk(Integer.valueOf(GNJJJSAf.get()));
            }
            V5wTnZ v5wTnZ = CGCJaHsiIM;
            if (v5wTnZ != null) {
                v5wTnZ.getValue();
            }
        } catch (Throwable unused) {
        }
    }

    public static float OoSFfuaRsz(Map map, String str, float f) {
        Object obj = map.get(str);
        return obj instanceof Number ? ((Number) obj).floatValue() : f;
    }

    public static final zZMjorsI PQeTSVc(String str) {
        if (str == null || str.length() == 0) {
            return new zZMjorsI();
        }
        ConcurrentHashMap concurrentHashMap = VjuiSz15;
        zZMjorsI zzmjorsi = (zZMjorsI) concurrentHashMap.get(str);
        if (zzmjorsi != null) {
            return zzmjorsi;
        }
        zZMjorsI zzmjorsi2 = new zZMjorsI();
        zZMjorsI zzmjorsi3 = (zZMjorsI) concurrentHashMap.putIfAbsent(str, zzmjorsi2);
        return zzmjorsi3 == null ? zzmjorsi2 : zzmjorsi3;
    }

    public static final void Pklcmu2(String str, boolean z) {
        if (str.length() == 0) {
            return;
        }
        zZMjorsI PQeTSVc = PQeTSVc(str);
        synchronized (PQeTSVc) {
            if (z) {
                try {
                    if (PQeTSVc.gF9zmS4 <= 0.01f) {
                        PQeTSVc.gF9zmS4 = 75.0f;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            PQeTSVc.VjuiSz15 = z;
        }
        iAaOLnv();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static void RgszFzzQd(zZMjorsI zzmjorsi, String str, float f) {
        float VjuiSz152 = VjuiSz15(str, f);
        switch (str.hashCode()) {
            case -1563765824:
                if (str.equals("shadow_size")) {
                    zzmjorsi.CGCJaHsiIM = VjuiSz152;
                    break;
                }
                break;
            case -1248643713:
                if (str.equals("shadow_alpha")) {
                    zzmjorsi.gF9zmS4 = VjuiSz152;
                    break;
                }
                break;
            case -1234698898:
                if (str.equals("shadow_pos_x")) {
                    zzmjorsi.UHRdfFZU = VjuiSz152;
                    break;
                }
                break;
            case -1234698897:
                if (str.equals("shadow_pos_y")) {
                    zzmjorsi.GKq38MfC = VjuiSz152;
                    break;
                }
                break;
            case 748806196:
                if (str.equals("border_size")) {
                    zzmjorsi.be1UVu8 = VjuiSz152;
                    break;
                }
                break;
        }
    }

    public static final boolean TmbWSdE(String str, String str2, long j) {
        zZMjorsI hwGIq43 = hwGIq43(str);
        boolean z = false;
        if (hwGIq43 == null) {
            return false;
        }
        synchronized (hwGIq43) {
            List list = (List) hwGIq43.PQeTSVc.get(str2);
            if (list != null) {
                if (c3kDDFvK3(list, j) >= 0) {
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        if (r10 > 0.01f) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final QigpcTxW UHRdfFZU(wrznDVW wrzndvw, long j) {
        String str;
        zZMjorsI hwGIq43;
        boolean z;
        if (!VjuiSz15.isEmpty() && wrzndvw != null && (str = wrzndvw.f6rOkeW) != null && (hwGIq43 = hwGIq43(str)) != null) {
            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
            boolean z2 = bR5hKZl9 instanceof dqe5KkZ;
            boolean z3 = bR5hKZl9 instanceof yNf4kkN;
            if (z2 || z3) {
                synchronized (hwGIq43) {
                    try {
                        float GKq38MfC2 = GKq38MfC(hwGIq43, "shadow_size", j);
                        float GKq38MfC3 = GKq38MfC(hwGIq43, "shadow_alpha", j);
                        float GKq38MfC4 = GKq38MfC(hwGIq43, "shadow_pos_x", j);
                        float GKq38MfC5 = GKq38MfC(hwGIq43, "shadow_pos_y", j);
                        int gF9zmS42 = gF9zmS4(hwGIq43, "shadow_color", j);
                        float GKq38MfC6 = GKq38MfC(hwGIq43, "border_size", j);
                        int gF9zmS43 = gF9zmS4(hwGIq43, "border_color", j);
                        int i = hwGIq43.sJLpDVHI;
                        if (z2) {
                            if (hwGIq43.VjuiSz15) {
                            }
                            z = false;
                        } else {
                            if (GKq38MfC3 > 0.01f) {
                                z = true;
                            }
                            z = false;
                        }
                        boolean z4 = !z2 ? GKq38MfC6 <= 0.01f : !hwGIq43.c3kDDFvK3 || GKq38MfC6 <= 0.01f;
                        if (z || z4) {
                            return new QigpcTxW(z, gF9zmS42, GKq38MfC2, GKq38MfC3, GKq38MfC4, GKq38MfC5, z4, i, gF9zmS43, GKq38MfC6);
                        }
                        return null;
                    } finally {
                    }
                }
            }
        }
        return null;
    }

    public static final long UycxZ1sk(long j) {
        long VjuiSz152 = FrameStepManager.VjuiSz15();
        if (VjuiSz152 < 0) {
            return j >= 0 ? j : Math.max(0L, UHRdfFZU);
        }
        UHRdfFZU = VjuiSz152;
        return VjuiSz152;
    }

    public static final float VjuiSz15(String str, float f) {
        return (Float.isNaN(f) || Float.isInfinite(f)) ? MPkTA3x.ezDzCv6 : ("shadow_pos_x".equals(str) || "shadow_pos_y".equals(str)) ? Math.max(-100.0f, Math.min(100.0f, f)) : Math.max(MPkTA3x.ezDzCv6, Math.min(100.0f, f));
    }

    public static final List appendLayerStyleEffects(wrznDVW wrzndvw, List list, long j) {
        QigpcTxW UHRdfFZU2;
        if (VjuiSz15.isEmpty() || !sBdI1DoRUZ.VjuiSz15() || (UHRdfFZU2 = UHRdfFZU(wrzndvw, j)) == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList((list != null ? list.size() : 0) + 2);
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        if (UHRdfFZU2.c3kDDFvK3) {
            HashMap hashMap = new HashMap(8);
            int i = UHRdfFZU2.IIZXRTC;
            float max = Math.max(5.0E-4f, Math.min(0.1f, (UHRdfFZU2.be1UVu8 / 100.0f) * 0.08f));
            hashMap.put("colorR", Float.valueOf(((i >> 16) & 255) / 255.0f));
            hashMap.put("colorG", Float.valueOf(((i >> 8) & 255) / 255.0f));
            hashMap.put("colorB", Float.valueOf((i & 255) / 255.0f));
            hashMap.put("width", Float.valueOf(max));
            hashMap.put("position", Float.valueOf(UHRdfFZU2.sJLpDVHI));
            hashMap.put("softness", Float.valueOf(0.002f));
            hashMap.put("opacity", Float.valueOf(1.0f));
            arrayList.add(new Xke4AdRM("border", null, hashMap, Collections.EMPTY_MAP));
        }
        if (!UHRdfFZU2.VjuiSz15) {
            return arrayList;
        }
        HashMap hashMap2 = new HashMap(8);
        int i2 = UHRdfFZU2.GNJJJSAf;
        float f = ((i2 >> 16) & 255) / 255.0f;
        float f2 = ((i2 >> 8) & 255) / 255.0f;
        float f3 = (i2 & 255) / 255.0f;
        float max2 = Math.max(MPkTA3x.ezDzCv6, Math.min(1.0f, UHRdfFZU2.gF9zmS4 / 100.0f));
        float max3 = Math.max(MPkTA3x.ezDzCv6, Math.min(0.3f, (UHRdfFZU2.CGCJaHsiIM / 100.0f) * 0.25f));
        double d = UHRdfFZU2.UHRdfFZU * 0.002f;
        double d2 = UHRdfFZU2.GKq38MfC * 0.002f;
        float hypot = (float) Math.hypot(d, d2);
        float degrees = hypot > 1.0E-6f ? (float) Math.toDegrees(Math.atan2(d2, d)) : 45.0f;
        if (degrees < MPkTA3x.ezDzCv6) {
            degrees += 360.0f;
        }
        hashMap2.put("shadowR", Float.valueOf(f));
        hashMap2.put("shadowG", Float.valueOf(f2));
        hashMap2.put("shadowB", Float.valueOf(f3));
        hashMap2.put("opacity", Float.valueOf(max2));
        hashMap2.put("direction", Float.valueOf(degrees));
        hashMap2.put("distance", Float.valueOf(hypot));
        hashMap2.put("softness", Float.valueOf(max3));
        arrayList.add(new Xke4AdRM("drop_shadow", null, hashMap2, Collections.EMPTY_MAP));
        return arrayList;
    }

    public static final void b41aE3Xw6x(String str, String str2, int i, long j) {
        if (str.length() == 0) {
            return;
        }
        int i2 = i | (-16777216);
        zZMjorsI PQeTSVc = PQeTSVc(str);
        synchronized (PQeTSVc) {
            try {
                if (str2.equals("shadow_color")) {
                    PQeTSVc.GNJJJSAf = i2;
                } else if (str2.equals("border_color")) {
                    PQeTSVc.IIZXRTC = i2;
                }
                if ("shadow_color".equals(str2)) {
                    PQeTSVc.VjuiSz15 = true;
                    if (PQeTSVc.gF9zmS4 <= 0.01f) {
                        PQeTSVc.gF9zmS4 = 75.0f;
                    }
                } else if ("border_color".equals(str2)) {
                    PQeTSVc.c3kDDFvK3 = true;
                    if (PQeTSVc.be1UVu8 <= 0.01f) {
                        PQeTSVc.be1UVu8 = 18.0f;
                    }
                }
                List list = (List) PQeTSVc.PQeTSVc.get(str2);
                if (list != null && !list.isEmpty()) {
                    long max = Math.max(0L, j);
                    int c3kDDFvK32 = c3kDDFvK3(list, max);
                    if (c3kDDFvK32 >= 0) {
                        ((V89bSX2BkV) list.get(c3kDDFvK32)).CGCJaHsiIM = i2;
                    } else {
                        list.add(new V89bSX2BkV(i2, max));
                        Collections.sort(list, c3kDDFvK3);
                    }
                }
            } finally {
            }
        }
        iAaOLnv();
    }

    public static final int be1UVu8(String str, String str2) {
        int size;
        zZMjorsI hwGIq43 = hwGIq43(str);
        if (hwGIq43 == null) {
            return 0;
        }
        synchronized (hwGIq43) {
            List list = (List) hwGIq43.PQeTSVc.get(str2);
            size = list != null ? list.size() : 0;
        }
        return size;
    }

    public static int c3kDDFvK3(List list, long j) {
        int size = list.size();
        int i = -1;
        long j2 = 36;
        for (int i2 = 0; i2 < size; i2++) {
            long abs = Math.abs(((V89bSX2BkV) list.get(i2)).VjuiSz15 - j);
            if (abs <= 35 && abs < j2) {
                i = i2;
                j2 = abs;
            }
        }
        return i;
    }

    public static void f7PKgqLlb0(List list, long j, float f) {
        long max = Math.max(0L, j);
        int c3kDDFvK32 = c3kDDFvK3(list, max);
        if (c3kDDFvK32 >= 0) {
            ((V89bSX2BkV) list.get(c3kDDFvK32)).GNJJJSAf = f;
        } else {
            list.add(new V89bSX2BkV(max, f));
            Collections.sort(list, c3kDDFvK3);
        }
    }

    public static int gF9zmS4(zZMjorsI zzmjorsi, String str, long j) {
        List list = (List) zzmjorsi.PQeTSVc.get(str);
        if (list == null || list.isEmpty()) {
            if (str.equals("shadow_color")) {
                return zzmjorsi.GNJJJSAf;
            }
            if (str.equals("border_color")) {
                return zzmjorsi.IIZXRTC;
            }
            return -1;
        }
        int size = list.size();
        if (j <= ((V89bSX2BkV) list.get(0)).VjuiSz15 || size == 1) {
            return ((V89bSX2BkV) list.get(0)).CGCJaHsiIM | (-16777216);
        }
        int i = size - 1;
        V89bSX2BkV v89bSX2BkV = (V89bSX2BkV) list.get(i);
        if (j >= v89bSX2BkV.VjuiSz15) {
            return v89bSX2BkV.CGCJaHsiIM | (-16777216);
        }
        int i2 = 0;
        while (i2 < i) {
            V89bSX2BkV v89bSX2BkV2 = (V89bSX2BkV) list.get(i2);
            i2++;
            V89bSX2BkV v89bSX2BkV3 = (V89bSX2BkV) list.get(i2);
            long j2 = v89bSX2BkV2.VjuiSz15;
            if (j >= j2) {
                long j3 = v89bSX2BkV3.VjuiSz15;
                if (j <= j3) {
                    long j4 = j3 - j2;
                    if (j4 <= 0) {
                        return v89bSX2BkV3.CGCJaHsiIM | (-16777216);
                    }
                    float f = (float) ((j - j2) / j4);
                    int i3 = v89bSX2BkV2.CGCJaHsiIM;
                    int i4 = v89bSX2BkV3.CGCJaHsiIM;
                    int i5 = (i3 >> 16) & 255;
                    int i6 = (i3 >> 8) & 255;
                    return Math.max(0, Math.min(255, SpeIa36AK.DPcYq08IPM((((i4 & 255) - r1) * f) + (i3 & 255)))) | (Math.max(0, Math.min(255, SpeIa36AK.DPcYq08IPM(((((i4 >> 16) & 255) - i5) * f) + i5))) << 16) | (-16777216) | (Math.max(0, Math.min(255, SpeIa36AK.DPcYq08IPM(((((i4 >> 8) & 255) - i6) * f) + i6))) << 8);
                }
            }
        }
        if (str.equals("shadow_color")) {
            return zzmjorsi.GNJJJSAf;
        }
        if (str.equals("border_color")) {
            return zzmjorsi.IIZXRTC;
        }
        return -1;
    }

    public static final float getEffectOverscanX(Xke4AdRM xke4AdRM, float f, float f2) {
        if (xke4AdRM == null || f <= MPkTA3x.ezDzCv6 || f2 <= MPkTA3x.ezDzCv6) {
            return MPkTA3x.ezDzCv6;
        }
        int length = xke4AdRM.f6rOkeW.length();
        if (length != 6 && length != 11) {
            return MPkTA3x.ezDzCv6;
        }
        return (f2 / f) * getEffectOverscanY(xke4AdRM, f, f2);
    }

    public static final float getEffectOverscanY(Xke4AdRM xke4AdRM, float f, float f2) {
        String str;
        int length;
        if (xke4AdRM != null && f > MPkTA3x.ezDzCv6 && f2 > MPkTA3x.ezDzCv6 && ((length = (str = xke4AdRM.f6rOkeW).length()) == 6 || length == 11)) {
            Map map = xke4AdRM.whjgU;
            if (length == 6 && "border".equals(str)) {
                float OoSFfuaRsz = OoSFfuaRsz(map, "position", MPkTA3x.ezDzCv6);
                if (OoSFfuaRsz < 1.5f) {
                    float OoSFfuaRsz2 = OoSFfuaRsz(map, "width", 0.015f);
                    if (OoSFfuaRsz2 > MPkTA3x.ezDzCv6) {
                        return Math.min(0.25f, OoSFfuaRsz2 * (OoSFfuaRsz >= 0.5f ? 0.65f : 1.25f));
                    }
                }
            } else if (length == 11 && "drop_shadow".equals(str)) {
                return Math.min(0.45f, (Math.max(MPkTA3x.ezDzCv6, OoSFfuaRsz(map, "softness", 0.02f)) * 1.25f) + Math.abs(OoSFfuaRsz(map, "distance", 0.04f)) + 0.01f);
            }
        }
        return MPkTA3x.ezDzCv6;
    }

    public static final int getGlobalStyleVersion() {
        return GNJJJSAf.get();
    }

    public static final int getLayerStyleHash(wrznDVW wrzndvw, long j) {
        QigpcTxW UHRdfFZU2;
        if (VjuiSz15.isEmpty() || (UHRdfFZU2 = UHRdfFZU(wrzndvw, j)) == null) {
            return 0;
        }
        int floatToIntBits = UHRdfFZU2.c3kDDFvK3 ? Float.floatToIntBits(UHRdfFZU2.be1UVu8) + ((((19468 + UHRdfFZU2.sJLpDVHI) * 31) + UHRdfFZU2.IIZXRTC) * 31) : 17;
        return UHRdfFZU2.VjuiSz15 ? Float.floatToIntBits(UHRdfFZU2.GKq38MfC) + ((Float.floatToIntBits(UHRdfFZU2.UHRdfFZU) + ((Float.floatToIntBits(UHRdfFZU2.gF9zmS4) + ((Float.floatToIntBits(UHRdfFZU2.CGCJaHsiIM) + (((((floatToIntBits * 31) + 202) * 31) + UHRdfFZU2.GNJJJSAf) * 31)) * 31)) * 31)) * 31) : floatToIntBits;
    }

    public static final zZMjorsI hwGIq43(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return (zZMjorsI) VjuiSz15.get(str);
    }

    public static void iAaOLnv() {
        int incrementAndGet = GNJJJSAf.incrementAndGet();
        try {
            V5wTnZ v5wTnZ = CGCJaHsiIM;
            if (v5wTnZ != null) {
                v5wTnZ.setValue(Integer.valueOf(incrementAndGet));
            }
        } catch (Throwable unused) {
        }
        PreRenderCacheManager.GNJJJSAf();
        oNyrbkj3mb(YsU7tp.f6rOkeW);
        qcMlACWN VjuiSz152 = PreRenderCacheManager.VjuiSz15();
        if (VjuiSz152 == null || VjuiSz152 == YsU7tp.f6rOkeW) {
            return;
        }
        oNyrbkj3mb(VjuiSz152);
    }

    public static final void loadLayerStylesFromProjectJson(Gs0LuPN gs0LuPN) {
        LinkedHashMap linkedHashMap;
        Iterator<String> it;
        int i;
        int i2;
        String str;
        JSONArray jSONArray;
        boolean z;
        ConcurrentHashMap concurrentHashMap = VjuiSz15;
        concurrentHashMap.clear();
        if (gs0LuPN == null || (linkedHashMap = gs0LuPN.f6rOkeW) == null) {
            return;
        }
        try {
            Object obj = linkedHashMap.get("layerStylesJson");
            if ((obj instanceof String) && ((CharSequence) obj).length() != 0) {
                JSONObject jSONObject = new JSONObject((String) obj);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    JSONObject optJSONObject = jSONObject.optJSONObject(next);
                    if (optJSONObject != null) {
                        zZMjorsI zzmjorsi = new zZMjorsI();
                        int i3 = 0;
                        zzmjorsi.VjuiSz15 = optJSONObject.optBoolean("shEn", false);
                        zzmjorsi.GNJJJSAf = optJSONObject.optInt("shCol", -16777216) | (-16777216);
                        zzmjorsi.CGCJaHsiIM = (float) optJSONObject.optDouble("shSz", 15.0d);
                        zzmjorsi.gF9zmS4 = (float) optJSONObject.optDouble("shAl", 0.0d);
                        zzmjorsi.UHRdfFZU = (float) optJSONObject.optDouble("shX", 12.0d);
                        zzmjorsi.GKq38MfC = (float) optJSONObject.optDouble("shY", 12.0d);
                        zzmjorsi.c3kDDFvK3 = optJSONObject.optBoolean("bdEn", false);
                        int i4 = 2;
                        zzmjorsi.sJLpDVHI = Math.max(0, Math.min(2, optJSONObject.optInt("bdPos", 0)));
                        zzmjorsi.IIZXRTC = optJSONObject.optInt("bdCol", -16777216) | (-16777216);
                        zzmjorsi.be1UVu8 = (float) optJSONObject.optDouble("bdSz", 0.0d);
                        JSONObject optJSONObject2 = optJSONObject.optJSONObject("tracks");
                        if (optJSONObject2 != null) {
                            Iterator<String> keys2 = optJSONObject2.keys();
                            while (keys2.hasNext()) {
                                String next2 = keys2.next();
                                JSONArray optJSONArray = optJSONObject2.optJSONArray(next2);
                                if (optJSONArray != null && optJSONArray.length() != 0) {
                                    boolean rebHBOT7M = rebHBOT7M(next2);
                                    ArrayList arrayList = new ArrayList(optJSONArray.length());
                                    int length = optJSONArray.length();
                                    int i5 = i3;
                                    while (i5 < length) {
                                        JSONArray optJSONArray2 = optJSONArray.optJSONArray(i5);
                                        if (optJSONArray2 == null || optJSONArray2.length() < i4) {
                                            it = keys2;
                                            i = length;
                                            i2 = i5;
                                            str = next2;
                                            jSONArray = optJSONArray;
                                            z = rebHBOT7M;
                                        } else {
                                            String str2 = next2;
                                            i = length;
                                            i2 = i5;
                                            long max = Math.max(0L, optJSONArray2.optLong(0, 0L));
                                            if (rebHBOT7M) {
                                                arrayList.add(new V89bSX2BkV(optJSONArray2.optInt(1, -16777216), max));
                                                it = keys2;
                                                jSONArray = optJSONArray;
                                                z = rebHBOT7M;
                                                str = str2;
                                            } else {
                                                it = keys2;
                                                jSONArray = optJSONArray;
                                                z = rebHBOT7M;
                                                str = str2;
                                                arrayList.add(new V89bSX2BkV(max, VjuiSz15(str, (float) optJSONArray2.optDouble(1, 0.0d))));
                                                i5 = i2 + 1;
                                                keys2 = it;
                                                next2 = str;
                                                optJSONArray = jSONArray;
                                                rebHBOT7M = z;
                                                length = i;
                                                i4 = 2;
                                            }
                                        }
                                        i5 = i2 + 1;
                                        keys2 = it;
                                        next2 = str;
                                        optJSONArray = jSONArray;
                                        rebHBOT7M = z;
                                        length = i;
                                        i4 = 2;
                                    }
                                    Iterator<String> it2 = keys2;
                                    String str3 = next2;
                                    if (!arrayList.isEmpty()) {
                                        Collections.sort(arrayList, c3kDDFvK3);
                                        zzmjorsi.PQeTSVc.put(str3, arrayList);
                                    }
                                    i3 = 0;
                                    i4 = 2;
                                    keys2 = it2;
                                }
                            }
                        }
                        concurrentHashMap.put(next, zzmjorsi);
                    }
                }
                GNJJJSAf.incrementAndGet();
            }
        } catch (Throwable unused) {
        }
    }

    public static final int mergeRenderRevision(int i) {
        return GNJJJSAf.get() + i;
    }

    public static void oNyrbkj3mb(qcMlACWN qcmlacwn) {
        if (qcmlacwn == null) {
            return;
        }
        try {
            Yh9SB1 yh9SB1 = qcmlacwn.wZgCypW;
            if (yh9SB1 != null) {
                yh9SB1.K9OlLG++;
                tw5kSC8X tw5ksc8x = yh9SB1.ezDzCv6;
                if (tw5ksc8x != null) {
                    tw5ksc8x.ul9uLJUM();
                }
            }
            OeH2scV0n oeH2scV0n = qcmlacwn.whjgU;
            if (oeH2scV0n != null) {
                oeH2scV0n.f6rOkeW();
            }
        } catch (Throwable unused) {
        }
    }

    public static void oS1pctgTVU(zZMjorsI zzmjorsi, String str, long j) {
        int c3kDDFvK32;
        LinkedHashMap linkedHashMap = zzmjorsi.PQeTSVc;
        List list = (List) linkedHashMap.get(str);
        if (list != null && (c3kDDFvK32 = c3kDDFvK3(list, j)) >= 0) {
            list.remove(c3kDDFvK32);
            if (list.isEmpty()) {
                linkedHashMap.remove(str);
            }
        }
    }

    public static final void rGbTXx59A(String str, String str2, float f, long j, boolean z) {
        if (str.length() == 0) {
            return;
        }
        float VjuiSz152 = VjuiSz15(str2, f);
        zZMjorsI PQeTSVc = PQeTSVc(str);
        synchronized (PQeTSVc) {
            try {
                RgszFzzQd(PQeTSVc, str2, VjuiSz152);
                if (z) {
                    if (DtCPkAhvHS.Zzys6L4(str2, "shadow_")) {
                        PQeTSVc.VjuiSz15 = true;
                        if (!"shadow_alpha".equals(str2) && PQeTSVc.gF9zmS4 <= 0.01f) {
                            PQeTSVc.gF9zmS4 = 75.0f;
                        }
                    } else if (DtCPkAhvHS.Zzys6L4(str2, "border_")) {
                        PQeTSVc.c3kDDFvK3 = true;
                        if (!"border_size".equals(str2) && PQeTSVc.be1UVu8 <= 0.01f) {
                            PQeTSVc.be1UVu8 = 18.0f;
                        }
                    }
                }
                List list = (List) PQeTSVc.PQeTSVc.get(str2);
                if (list != null && !list.isEmpty()) {
                    f7PKgqLlb0(list, j, VjuiSz152);
                }
            } finally {
            }
        }
        iAaOLnv();
    }

    public static boolean rebHBOT7M(String str) {
        return "shadow_color".equals(str) || "border_color".equals(str);
    }

    public static final void sJLpDVHI(String str) {
        GKq38MfC = str;
        int i = GNJJJSAf.get();
        try {
            V5wTnZ v5wTnZ = CGCJaHsiIM;
            if (v5wTnZ != null) {
                v5wTnZ.setValue(Integer.valueOf(i));
            }
        } catch (Throwable unused) {
        }
    }

    public static final void setActiveEditorContext(String str, long j, boolean z) {
        if (str != null && str.length() != 0) {
            if (!SpeIa36AK.GNJJJSAf(str, gF9zmS4)) {
                GKq38MfC = null;
            }
            gF9zmS4 = str;
        }
        if (j >= 0) {
            UHRdfFZU = j;
        }
    }

    public static boolean w0KhwPmH4(zZMjorsI zzmjorsi, String str) {
        List list = (List) zzmjorsi.PQeTSVc.get(str);
        return !(list == null || list.isEmpty());
    }

    public static final String wMfnL4Ss(String str) {
        if (str != null && str.length() != 0) {
            return str;
        }
        ArrayList DPcYq08IPM = MotionBlurLayerManager.DPcYq08IPM();
        if (!DPcYq08IPM.isEmpty()) {
            String str2 = (String) DPcYq08IPM.get(0);
            if (str2.length() > 0) {
                gF9zmS4 = str2;
                return str2;
            }
        }
        return gF9zmS4;
    }

    public static final void writeLayerStylesToProjectJson(Gs0LuPN gs0LuPN) {
        if (gs0LuPN != null) {
            ConcurrentHashMap concurrentHashMap = VjuiSz15;
            if (concurrentHashMap.isEmpty()) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    String str = (String) entry.getKey();
                    zZMjorsI zzmjorsi = (zZMjorsI) entry.getValue();
                    synchronized (zzmjorsi) {
                        try {
                            if (!zzmjorsi.VjuiSz15) {
                                if (!zzmjorsi.c3kDDFvK3) {
                                    if (zzmjorsi.gF9zmS4 <= 0.01f) {
                                        if (zzmjorsi.be1UVu8 <= 0.01f) {
                                            if (!zzmjorsi.PQeTSVc.isEmpty()) {
                                            }
                                        }
                                    }
                                }
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("shEn", zzmjorsi.VjuiSz15);
                            jSONObject2.put("shCol", zzmjorsi.GNJJJSAf);
                            jSONObject2.put("shSz", zzmjorsi.CGCJaHsiIM);
                            jSONObject2.put("shAl", zzmjorsi.gF9zmS4);
                            jSONObject2.put("shX", zzmjorsi.UHRdfFZU);
                            jSONObject2.put("shY", zzmjorsi.GKq38MfC);
                            jSONObject2.put("bdEn", zzmjorsi.c3kDDFvK3);
                            jSONObject2.put("bdPos", zzmjorsi.sJLpDVHI);
                            jSONObject2.put("bdCol", zzmjorsi.IIZXRTC);
                            jSONObject2.put("bdSz", zzmjorsi.be1UVu8);
                            if (!zzmjorsi.PQeTSVc.isEmpty()) {
                                JSONObject jSONObject3 = new JSONObject();
                                Iterator it = zzmjorsi.PQeTSVc.entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry entry2 = (Map.Entry) it.next();
                                    String str2 = (String) entry2.getKey();
                                    List list = (List) entry2.getValue();
                                    if (!list.isEmpty()) {
                                        JSONArray jSONArray = new JSONArray();
                                        boolean rebHBOT7M = rebHBOT7M(str2);
                                        int size = list.size();
                                        int i = 0;
                                        while (i < size) {
                                            V89bSX2BkV v89bSX2BkV = (V89bSX2BkV) list.get(i);
                                            JSONArray jSONArray2 = new JSONArray();
                                            Iterator it2 = it;
                                            List list2 = list;
                                            jSONArray2.put(v89bSX2BkV.VjuiSz15);
                                            if (rebHBOT7M) {
                                                jSONArray2.put(v89bSX2BkV.CGCJaHsiIM);
                                            } else {
                                                jSONArray2.put(v89bSX2BkV.GNJJJSAf);
                                            }
                                            jSONArray.put(jSONArray2);
                                            i++;
                                            it = it2;
                                            list = list2;
                                        }
                                        jSONObject3.put(str2, jSONArray);
                                        it = it;
                                    }
                                }
                                jSONObject2.put("tracks", jSONObject3);
                            }
                            jSONObject.put(str, jSONObject2);
                        } finally {
                        }
                    }
                }
                if (jSONObject.length() > 0) {
                    gs0LuPN.v1apS(jSONObject.toString(), "layerStylesJson");
                }
            } catch (Throwable unused) {
            }
        }
    }
}
