package com.alluka.keyflawx.playback;

import defpackage.CIEeezFy;
import defpackage.DtCPkAhvHS;
import defpackage.G5BExk;
import defpackage.Gs0LuPN;
import defpackage.JSgGb7;
import defpackage.KOyQsxOS;
import defpackage.MPkTA3x;
import defpackage.My7Calf;
import defpackage.NdaDDcD;
import defpackage.OeH2scV0n;
import defpackage.Qcmk62;
import defpackage.SpeIa36AK;
import defpackage.YEM40JkT;
import defpackage.Yh9SB1;
import defpackage.bcOBOeMNL;
import defpackage.btPX4QfKz;
import defpackage.dHa60aAs;
import defpackage.de0C1i;
import defpackage.fr1;
import defpackage.ixiNe;
import defpackage.j7erPF;
import defpackage.jAL4kp1Rj;
import defpackage.ku1nCC8J;
import defpackage.l9NrQ9;
import defpackage.lntaN;
import defpackage.m9fuUr;
import defpackage.qcMlACWN;
import defpackage.s7imT48h;
import defpackage.sBdI1DoRUZ;
import defpackage.vOY1MgJ;
import defpackage.wrznDVW;
import defpackage.xm;
import defpackage.xuhRWx0Hg;
import defpackage.yluye;
import defpackage.zcdOOfBAFa;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class MotionBlurLayerManager {
    public static WeakReference CGCJaHsiIM = null;
    public static WeakReference GNJJJSAf = null;
    public static WeakReference VjuiSz15 = null;
    public static volatile float gF9zmS4 = 180.0f;
    public static volatile dHa60aAs sJLpDVHI;
    public static final ConcurrentHashMap UHRdfFZU = new ConcurrentHashMap();
    public static final Object GKq38MfC = new Object();
    public static final WeakHashMap c3kDDFvK3 = new WeakHashMap();

    public static final boolean CGCJaHsiIM() {
        xuhRWx0Hg xuhrwx0hg;
        l9NrQ9 l9nrq9;
        ArrayList DPcYq08IPM = DPcYq08IPM();
        if (!DPcYq08IPM.isEmpty()) {
            try {
                WeakReference weakReference = GNJJJSAf;
                Set set = null;
                Object obj = (weakReference == null || (l9nrq9 = (l9NrQ9) weakReference.get()) == null) ? null : l9nrq9.yzolvGg;
                jAL4kp1Rj jal4kp1rj = obj instanceof jAL4kp1Rj ? (jAL4kp1Rj) obj : null;
                if (jal4kp1rj != null) {
                    if (DPcYq08IPM.isEmpty()) {
                        return true;
                    }
                    int size = DPcYq08IPM.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = DPcYq08IPM.get(i);
                        i++;
                        if (!SpeIa36AK.GNJJJSAf(jal4kp1rj.get((String) obj2), Boolean.TRUE)) {
                        }
                    }
                    return true;
                }
                qcMlACWN VjuiSz152 = PreRenderCacheManager.VjuiSz15();
                if (VjuiSz152 != null && (xuhrwx0hg = VjuiSz152.ezDzCv6) != null) {
                    set = xuhrwx0hg.VqSO4Lt;
                }
                if (set != null) {
                    if (DPcYq08IPM.isEmpty()) {
                        return true;
                    }
                    int size2 = DPcYq08IPM.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = DPcYq08IPM.get(i2);
                        i2++;
                        if (!set.contains((String) obj3)) {
                        }
                    }
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static final ArrayList DPcYq08IPM() {
        l9NrQ9 l9nrq9;
        List VqSO4Lt;
        ArrayList arrayList = new ArrayList();
        try {
            WeakReference weakReference = GNJJJSAf;
            if (weakReference != null && (l9nrq9 = (l9NrQ9) weakReference.get()) != null) {
                Object obj = l9nrq9.QVd7WzeM;
                bcOBOeMNL bcoboemnl = obj instanceof bcOBOeMNL ? (bcOBOeMNL) obj : null;
                if (bcoboemnl != null) {
                    Object obj2 = l9nrq9.AAWjF6fH;
                    ku1nCC8J ku1ncc8j = obj2 instanceof ku1nCC8J ? (ku1nCC8J) obj2 : null;
                    if (ku1ncc8j != null && (VqSO4Lt = G5BExk.VqSO4Lt(bcoboemnl, ku1ncc8j)) != null) {
                        for (Object obj3 : VqSO4Lt) {
                            if ((obj3 instanceof String) && ((CharSequence) obj3).length() > 0 && !arrayList.contains(obj3)) {
                                arrayList.add(obj3);
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public static float G6qHT2S(Object obj, NdaDDcD ndaDDcD) {
        xuhRWx0Hg hwGIq43;
        float f = ndaDDcD != null ? ndaDDcD.GNJJJSAf : 0.0f;
        return (f > MPkTA3x.ezDzCv6 || (hwGIq43 = hwGIq43(obj)) == null) ? f : c3kDDFvK3(hwGIq43.qLct9R1Ik);
    }

    public static final void GEi5BTC() {
        xuhRWx0Hg xuhrwx0hg;
        if (UHRdfFZU.isEmpty()) {
            try {
                qcMlACWN VjuiSz152 = PreRenderCacheManager.VjuiSz15();
                if (VjuiSz152 != null && (xuhrwx0hg = VjuiSz152.ezDzCv6) != null) {
                    xuhrwx0hg.qLct9R1Ik = iAaOLnv();
                }
            } catch (Throwable unused) {
            }
            PreRenderCacheManager.GNJJJSAf();
            return;
        }
        try {
            qcMlACWN VjuiSz153 = PreRenderCacheManager.VjuiSz15();
            xuhRWx0Hg xuhrwx0hg2 = VjuiSz153 != null ? VjuiSz153.ezDzCv6 : null;
            if (VjuiSz153 != null && xuhrwx0hg2 != null) {
                float iAaOLnv = iAaOLnv();
                Set PQeTSVc = PQeTSVc(xuhrwx0hg2.K9OlLG, be1UVu8(xuhrwx0hg2.VqSO4Lt));
                float IIZXRTC = IIZXRTC(PQeTSVc, iAaOLnv);
                xuhrwx0hg2.qLct9R1Ik = IIZXRTC;
                NdaDDcD TmbWSdE = TmbWSdE(VjuiSz153);
                bt1LRXd93(VjuiSz153, iAaOLnv, IIZXRTC, TmbWSdE != null ? TmbWSdE.CGCJaHsiIM : xuhrwx0hg2.rinpGNjq6, PQeTSVc);
                OeH2scV0n oeH2scV0n = VjuiSz153.whjgU;
                if (oeH2scV0n != null) {
                    oeH2scV0n.f6rOkeW();
                }
            }
        } catch (Throwable unused2) {
        }
        PreRenderCacheManager.GNJJJSAf();
    }

    public static final void GKq38MfC(Object obj) {
        if (obj instanceof jAL4kp1Rj) {
            CGCJaHsiIM = new WeakReference(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0028 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:5:0x000a, B:7:0x000e, B:9:0x0016, B:10:0x001a, B:12:0x001e, B:17:0x0028, B:19:0x002e, B:21:0x0035), top: B:4:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002e A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:5:0x000a, B:7:0x000e, B:9:0x0016, B:10:0x001a, B:12:0x001e, B:17:0x0028, B:19:0x002e, B:21:0x0035), top: B:4:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b A[Catch: all -> 0x007b, TryCatch #1 {all -> 0x007b, blocks: (B:25:0x0045, B:27:0x004b, B:29:0x004f, B:31:0x0060, B:40:0x0071, B:36:0x0075, B:46:0x0079), top: B:24:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f A[Catch: all -> 0x007b, TryCatch #1 {all -> 0x007b, blocks: (B:25:0x0045, B:27:0x004b, B:29:0x004f, B:31:0x0060, B:40:0x0071, B:36:0x0075, B:46:0x0079), top: B:24:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void GNJJJSAf(ArrayList arrayList, boolean z) {
        xuhRWx0Hg xuhrwx0hg;
        Object obj;
        boolean z2;
        Map map;
        l9NrQ9 l9nrq9;
        if (arrayList.isEmpty()) {
            return;
        }
        int i = 0;
        try {
            WeakReference weakReference = GNJJJSAf;
            obj = (weakReference == null || (l9nrq9 = (l9NrQ9) weakReference.get()) == null) ? null : l9nrq9.yzolvGg;
        } catch (Throwable unused) {
        }
        try {
            if ((obj instanceof Map) && !(obj instanceof btPX4QfKz)) {
                z2 = true;
                map = !z2 ? (Map) obj : null;
                if (map != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        map.put((String) obj2, Boolean.valueOf(z));
                    }
                }
                qcMlACWN VjuiSz152 = PreRenderCacheManager.VjuiSz15();
                xuhrwx0hg = VjuiSz152 != null ? VjuiSz152.ezDzCv6 : null;
                if (xuhrwx0hg == null) {
                    HashSet hashSet = new HashSet(be1UVu8(xuhrwx0hg.VqSO4Lt));
                    int size2 = arrayList.size();
                    while (i < size2) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        String str = (String) obj3;
                        if (str.length() != 0) {
                            if (z) {
                                hashSet.add(str);
                            } else {
                                hashSet.remove(str);
                            }
                        }
                    }
                    xuhrwx0hg.VqSO4Lt = hashSet;
                    return;
                }
                return;
            }
            qcMlACWN VjuiSz1522 = PreRenderCacheManager.VjuiSz15();
            if (VjuiSz1522 != null) {
            }
            if (xuhrwx0hg == null) {
            }
        } catch (Throwable unused2) {
            return;
        }
        z2 = false;
        if (!z2) {
        }
        if (map != null) {
        }
    }

    public static float IIZXRTC(Set set, float f) {
        float c3kDDFvK32 = c3kDDFvK3(f);
        if (set == null || set.isEmpty()) {
            return c3kDDFvK32;
        }
        Iterator it = set.iterator();
        float f2 = MPkTA3x.ezDzCv6;
        while (it.hasNext()) {
            String str = (String) it.next();
            Float f3 = (str == null || str.length() == 0) ? null : (Float) UHRdfFZU.get(str);
            float floatValue = f3 != null ? f3.floatValue() : c3kDDFvK3(c3kDDFvK32);
            if (floatValue > f2) {
                f2 = floatValue;
            }
        }
        return f2;
    }

    public static boolean KFWzVXZUa(float f) {
        return (Float.isNaN(f) || Float.isInfinite(f)) ? false : true;
    }

    public static final boolean OoSFfuaRsz(String str) {
        xuhRWx0Hg xuhrwx0hg;
        l9NrQ9 l9nrq9;
        if (str == null) {
            return false;
        }
        Set set = null;
        try {
            WeakReference weakReference = CGCJaHsiIM;
            jAL4kp1Rj jal4kp1rj = weakReference != null ? (jAL4kp1Rj) weakReference.get() : null;
            if (jal4kp1rj != null) {
                return SpeIa36AK.GNJJJSAf(jal4kp1rj.get(str), Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
        try {
            WeakReference weakReference2 = GNJJJSAf;
            Object obj = (weakReference2 == null || (l9nrq9 = (l9NrQ9) weakReference2.get()) == null) ? null : l9nrq9.yzolvGg;
            jAL4kp1Rj jal4kp1rj2 = obj instanceof jAL4kp1Rj ? (jAL4kp1Rj) obj : null;
            if (jal4kp1rj2 != null) {
                return SpeIa36AK.GNJJJSAf(jal4kp1rj2.get(str), Boolean.TRUE);
            }
        } catch (Throwable unused2) {
        }
        try {
            qcMlACWN VjuiSz152 = PreRenderCacheManager.VjuiSz15();
            if (VjuiSz152 != null && (xuhrwx0hg = VjuiSz152.ezDzCv6) != null) {
                set = xuhrwx0hg.VqSO4Lt;
            }
            if (set != null) {
                return set.contains(str);
            }
            return false;
        } catch (Throwable unused3) {
            return false;
        }
    }

    public static Set PQeTSVc(List list, Set set) {
        if (set.isEmpty()) {
            return My7Calf.VjuiSz15;
        }
        if (list != null && !list.isEmpty()) {
            try {
                Set jFnKp = vOY1MgJ.jFnKp(list, set);
                if (jFnKp != null && !jFnKp.isEmpty()) {
                    return be1UVu8(jFnKp);
                }
            } catch (Throwable unused) {
            }
        }
        return set;
    }

    public static float Pklcmu2(float f, float f2, float f3, float f4) {
        if (!KFWzVXZUa(f) || !KFWzVXZUa(f2) || !KFWzVXZUa(f3)) {
            return MPkTA3x.ezDzCv6;
        }
        float f5 = (((f2 - f3) * f4) - ((f - f3) * f4)) * 0.5f;
        return KFWzVXZUa(f5) ? f5 : MPkTA3x.ezDzCv6;
    }

    public static void RgszFzzQd(Object obj, long j, long j2, Map map) {
        xuhRWx0Hg hwGIq43 = hwGIq43(obj);
        Object obj2 = hwGIq43 == null ? obj : hwGIq43;
        if (obj2 == null) {
            return;
        }
        NdaDDcD TmbWSdE = TmbWSdE(obj2);
        if (TmbWSdE != null) {
            TmbWSdE.CGCJaHsiIM = j;
            TmbWSdE.UHRdfFZU = true;
            if (j2 > 0) {
                TmbWSdE.GKq38MfC = j2;
            }
            if (map != null) {
                TmbWSdE.c3kDDFvK3 = map;
                return;
            }
            return;
        }
        NdaDDcD bt1LRXd93 = bt1LRXd93(obj2, MPkTA3x.ezDzCv6, MPkTA3x.ezDzCv6, j, null);
        if (bt1LRXd93 != null) {
            if (j2 > 0) {
                bt1LRXd93.GKq38MfC = j2;
            }
            if (map != null) {
                bt1LRXd93.c3kDDFvK3 = map;
            }
        }
    }

    public static NdaDDcD TmbWSdE(Object obj) {
        NdaDDcD ndaDDcD;
        xuhRWx0Hg hwGIq43 = hwGIq43(obj);
        if (hwGIq43 != null) {
            obj = hwGIq43;
        }
        if (obj == null) {
            return null;
        }
        dHa60aAs dha60aas = sJLpDVHI;
        if (dha60aas != null && dha60aas.VjuiSz15 == obj) {
            return (NdaDDcD) dha60aas.GNJJJSAf;
        }
        synchronized (GKq38MfC) {
            ndaDDcD = (NdaDDcD) c3kDDFvK3.get(obj);
            if (ndaDDcD != null) {
                sJLpDVHI = new dHa60aAs(obj, ndaDDcD);
            }
        }
        return ndaDDcD;
    }

    public static final void UHRdfFZU(l9NrQ9 l9nrq9) {
        if (l9nrq9 == null || l9nrq9.ADIKda != 17) {
            return;
        }
        GNJJJSAf = new WeakReference(l9nrq9);
    }

    public static boolean UycxZ1sk(m9fuUr m9fuur, m9fuUr m9fuur2) {
        if (!KFWzVXZUa(m9fuur.f6rOkeW) || !KFWzVXZUa(m9fuur.whjgU) || !KFWzVXZUa(m9fuur.ADIKda) || !KFWzVXZUa(m9fuur.ezDzCv6) || !KFWzVXZUa(m9fuur.ul9uLJUM) || !KFWzVXZUa(m9fuur.AAWjF6fH) || !KFWzVXZUa(m9fuur.QVd7WzeM) || !KFWzVXZUa(m9fuur.l844Z) || !KFWzVXZUa(m9fuur2.f6rOkeW) || !KFWzVXZUa(m9fuur2.whjgU) || !KFWzVXZUa(m9fuur2.ADIKda) || !KFWzVXZUa(m9fuur2.ezDzCv6) || !KFWzVXZUa(m9fuur2.ul9uLJUM) || !KFWzVXZUa(m9fuur2.AAWjF6fH) || !KFWzVXZUa(m9fuur2.QVd7WzeM) || !KFWzVXZUa(m9fuur2.l844Z)) {
            return true;
        }
        float f = m9fuur.ezDzCv6;
        float f2 = m9fuur2.ezDzCv6;
        if (f * f2 <= MPkTA3x.ezDzCv6 && (f != MPkTA3x.ezDzCv6 || f2 != MPkTA3x.ezDzCv6)) {
            return true;
        }
        float f3 = m9fuur.ul9uLJUM;
        float f4 = m9fuur2.ul9uLJUM;
        if ((f3 * f4 <= MPkTA3x.ezDzCv6 && (f3 != MPkTA3x.ezDzCv6 || f4 != MPkTA3x.ezDzCv6)) || Math.abs(m9fuur2.AAWjF6fH - m9fuur.AAWjF6fH) > 165.0f || Math.abs(m9fuur2.QVd7WzeM - m9fuur.QVd7WzeM) > 165.0f || Math.abs(m9fuur2.l844Z - m9fuur.l844Z) > 165.0f) {
            return true;
        }
        if (Math.abs(m9fuur.QVd7WzeM) > 75.0f || Math.abs(m9fuur2.QVd7WzeM) > 75.0f) {
            return (m9fuur.AAWjF6fH == m9fuur2.AAWjF6fH && m9fuur.QVd7WzeM == m9fuur2.QVd7WzeM && m9fuur.l844Z == m9fuur2.l844Z) ? false : true;
        }
        return false;
    }

    public static boolean VjuiSz15(String str, Float f) {
        if (str == null || str.length() == 0) {
            return false;
        }
        ConcurrentHashMap concurrentHashMap = UHRdfFZU;
        if (f == null) {
            concurrentHashMap.remove(str);
            return true;
        }
        concurrentHashMap.put(str, Float.valueOf(c3kDDFvK3(f.floatValue())));
        return true;
    }

    public static final void Zzys6L4(float f) {
        j7erPF j7erpf;
        float c3kDDFvK32 = c3kDDFvK3(f);
        gF9zmS4 = c3kDDFvK32;
        try {
            WeakReference weakReference = VjuiSz15;
            if (weakReference != null && (j7erpf = (j7erPF) weakReference.get()) != null) {
                j7erpf.ADIKda(c3kDDFvK32);
            }
        } catch (Throwable unused) {
        }
        GEi5BTC();
    }

    public static float b41aE3Xw6x(Object obj, NdaDDcD ndaDDcD) {
        if (ndaDDcD != null && (ndaDDcD.VjuiSz15 > MPkTA3x.ezDzCv6 || ndaDDcD.GNJJJSAf > MPkTA3x.ezDzCv6)) {
            return ndaDDcD.VjuiSz15;
        }
        xuhRWx0Hg hwGIq43 = hwGIq43(obj);
        return hwGIq43 != null ? c3kDDFvK3(hwGIq43.qLct9R1Ik) : iAaOLnv();
    }

    public static Set be1UVu8(Set set) {
        if (set == null || set.isEmpty()) {
            return My7Calf.VjuiSz15;
        }
        HashSet hashSet = new HashSet(set.size());
        for (Object obj : set) {
            if (obj instanceof String) {
                hashSet.add(obj);
            }
        }
        return hashSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        r6 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0026, code lost:
    
        if (r2 > 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        if (r2 > 0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float beginPreviewFrameShutter(Object obj, float f, Set set, long j) {
        Map map;
        Map map2;
        long j2;
        xuhRWx0Hg hwGIq43 = hwGIq43(obj);
        if (hwGIq43 == null || (map2 = hwGIq43.bZnQgG) == null) {
            if (hwGIq43 == null) {
                map = null;
                if (hwGIq43 != null) {
                    j2 = hwGIq43.Kw4VCW3;
                }
                if (hwGIq43 != null) {
                    j2 = hwGIq43.oi1me3gJ;
                }
                long j3 = 0;
                if (!UHRdfFZU.isEmpty()) {
                    RgszFzzQd(obj, j, j3, map);
                    return f;
                }
                float c3kDDFvK32 = c3kDDFvK3(f);
                Set be1UVu8 = be1UVu8(set);
                if (be1UVu8.isEmpty()) {
                    NdaDDcD bt1LRXd93 = bt1LRXd93(obj, c3kDDFvK32, c3kDDFvK32, j, be1UVu8);
                    if (bt1LRXd93 != null) {
                        bt1LRXd93.c3kDDFvK3 = map;
                        if (j3 > 0) {
                            bt1LRXd93.GKq38MfC = j3;
                        }
                    }
                    return c3kDDFvK32;
                }
                Set PQeTSVc = PQeTSVc(hwGIq43 != null ? hwGIq43.K9OlLG : null, be1UVu8);
                float IIZXRTC = IIZXRTC(PQeTSVc, c3kDDFvK32);
                NdaDDcD bt1LRXd932 = bt1LRXd93(obj, c3kDDFvK32, IIZXRTC, j, PQeTSVc);
                if (bt1LRXd932 != null) {
                    bt1LRXd932.c3kDDFvK3 = map;
                    if (j3 > 0) {
                        bt1LRXd932.GKq38MfC = j3;
                    }
                }
                return IIZXRTC;
            }
            map2 = hwGIq43.CaRhJh1;
        }
        map = map2;
        if (hwGIq43 != null) {
        }
        if (hwGIq43 != null) {
        }
        long j32 = 0;
        if (!UHRdfFZU.isEmpty()) {
        }
    }

    public static NdaDDcD bt1LRXd93(Object obj, float f, float f2, long j, Set set) {
        NdaDDcD ndaDDcD;
        xuhRWx0Hg hwGIq43 = hwGIq43(obj);
        if (hwGIq43 != null) {
            obj = hwGIq43;
        }
        if (obj == null) {
            return null;
        }
        synchronized (GKq38MfC) {
            try {
                WeakHashMap weakHashMap = c3kDDFvK3;
                ndaDDcD = (NdaDDcD) weakHashMap.get(obj);
                if (ndaDDcD == null) {
                    ndaDDcD = new NdaDDcD();
                    ndaDDcD.VjuiSz15 = f;
                    ndaDDcD.GNJJJSAf = f2;
                    ndaDDcD.CGCJaHsiIM = j;
                    ndaDDcD.gF9zmS4 = set;
                    ndaDDcD.UHRdfFZU = true;
                    ndaDDcD.PQeTSVc = 1.0f;
                    ndaDDcD.TmbWSdE = Long.MIN_VALUE;
                    weakHashMap.put(obj, ndaDDcD);
                } else {
                    ndaDDcD.VjuiSz15 = f;
                    ndaDDcD.GNJJJSAf = f2;
                    ndaDDcD.CGCJaHsiIM = j;
                    ndaDDcD.UHRdfFZU = true;
                    if (set != null) {
                        ndaDDcD.gF9zmS4 = set;
                    }
                    ndaDDcD.IIZXRTC = null;
                    ndaDDcD.be1UVu8 = MPkTA3x.ezDzCv6;
                    ndaDDcD.PQeTSVc = 1.0f;
                    ndaDDcD.hwGIq43 = null;
                    ndaDDcD.w0KhwPmH4 = null;
                    ndaDDcD.rebHBOT7M = null;
                }
                sJLpDVHI = new dHa60aAs(obj, ndaDDcD);
            } catch (Throwable th) {
                throw th;
            }
        }
        return ndaDDcD;
    }

    public static final float c3kDDFvK3(float f) {
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            return 180.0f;
        }
        return YEM40JkT.gF9zmS4(f, MPkTA3x.ezDzCv6, 720.0f);
    }

    public static final void captureShutterState(j7erPF j7erpf) {
        if (j7erpf != null) {
            VjuiSz15 = new WeakReference(j7erpf);
            try {
                gF9zmS4 = c3kDDFvK3(j7erpf.HFMOOd6dn());
            } catch (Throwable unused) {
            }
        }
    }

    public static float f7PKgqLlb0(float f, float f2, float f3) {
        if (KFWzVXZUa(f) && KFWzVXZUa(f2) && KFWzVXZUa(f3)) {
            float f4 = f - ((f2 - f) * f3);
            if (KFWzVXZUa(f4)) {
                return f4;
            }
        }
        return f;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(31:(2:28|29)|(2:33|(25:37|38|(1:273)|(2:43|(7:45|46|47|48|49|50|(2:55|(8:(1:62)(1:259)|63|64|65|66|(1:68)(2:231|(2:233|(1:235)(5:236|(1:238)(1:244)|239|(1:241)(1:243)|242))(2:245|(1:247)(5:248|(1:250)(1:256)|251|(1:253)(1:255)|254)))|69|(3:225|(1:229)|230)(2:73|(4:75|(5:78|(1:80)(1:148)|(1:147)(4:82|83|(1:85)(1:146)|(1:145)(4:87|88|(1:90)(1:144)|(5:95|96|(4:99|(2:104|105)(6:107|108|(1:110)(1:136)|111|(1:113)(1:135)|(2:119|120)(7:121|(1:123)(1:132)|124|(1:126)(1:131)|(1:128)|129|130))|106|97)|138|139)))|142|76)|149|150)(2:151|(2:(1:154)|155)(5:156|(6:159|(2:218|219)(7:163|(1:216)(1:167)|(1:169)(1:215)|170|171|(6:173|174|(1:176)(1:213)|177|(1:179)(1:212)|(2:209|210)(4:182|(1:184)(1:207)|185|(5:(1:191)(1:202)|192|(1:194)(1:201)|(1:196)|197)(3:203|204|205)))(1:214)|200)|198|199|200|157)|221|(1:223)|224))))(1:59))(1:54)))(1:268)|261|(1:263)(3:264|265|(1:267))|46|47|48|49|50|(1:52)|55|(1:57)|(0)(0)|63|64|65|66|(0)(0)|69|(1:71)|225|(2:227|229)|230))|274|(1:279)(1:278)|38|(1:40)|269|271|273|(0)(0)|261|(0)(0)|46|47|48|49|50|(0)|55|(0)|(0)(0)|63|64|65|66|(0)(0)|69|(0)|225|(0)|230) */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0186, code lost:
    
        r2 = r30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x011e A[Catch: all -> 0x0187, TryCatch #1 {all -> 0x0187, blocks: (B:48:0x00c8, B:68:0x011a, B:231:0x011e, B:233:0x0126, B:235:0x012c, B:238:0x0133, B:239:0x0142, B:242:0x0153, B:243:0x014e, B:245:0x0156, B:247:0x015c, B:250:0x0163, B:251:0x0172, B:254:0x0183, B:255:0x017e), top: B:47:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x00bb A[Catch: all -> 0x00fd, TRY_LEAVE, TryCatch #2 {all -> 0x00fd, blocks: (B:29:0x0069, B:31:0x006f, B:33:0x0073, B:37:0x007d, B:40:0x0096, B:43:0x00a5, B:45:0x00ad, B:50:0x00e2, B:52:0x00e8, B:55:0x00ef, B:57:0x00f5, B:59:0x00fb, B:261:0x00b4, B:264:0x00bb, B:269:0x009a, B:271:0x009e, B:274:0x0082, B:279:0x008d), top: B:28:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a5 A[Catch: all -> 0x00fd, TryCatch #2 {all -> 0x00fd, blocks: (B:29:0x0069, B:31:0x006f, B:33:0x0073, B:37:0x007d, B:40:0x0096, B:43:0x00a5, B:45:0x00ad, B:50:0x00e2, B:52:0x00e8, B:55:0x00ef, B:57:0x00f5, B:59:0x00fb, B:261:0x00b4, B:264:0x00bb, B:269:0x009a, B:271:0x009e, B:274:0x0082, B:279:0x008d), top: B:28:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e8 A[Catch: all -> 0x00fd, TryCatch #2 {all -> 0x00fd, blocks: (B:29:0x0069, B:31:0x006f, B:33:0x0073, B:37:0x007d, B:40:0x0096, B:43:0x00a5, B:45:0x00ad, B:50:0x00e2, B:52:0x00e8, B:55:0x00ef, B:57:0x00f5, B:59:0x00fb, B:261:0x00b4, B:264:0x00bb, B:269:0x009a, B:271:0x009e, B:274:0x0082, B:279:0x008d), top: B:28:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f5 A[Catch: all -> 0x00fd, TryCatch #2 {all -> 0x00fd, blocks: (B:29:0x0069, B:31:0x006f, B:33:0x0073, B:37:0x007d, B:40:0x0096, B:43:0x00a5, B:45:0x00ad, B:50:0x00e2, B:52:0x00e8, B:55:0x00ef, B:57:0x00f5, B:59:0x00fb, B:261:0x00b4, B:264:0x00bb, B:269:0x009a, B:271:0x009e, B:274:0x0082, B:279:0x008d), top: B:28:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011a A[Catch: all -> 0x0187, TRY_ENTER, TryCatch #1 {all -> 0x0187, blocks: (B:48:0x00c8, B:68:0x011a, B:231:0x011e, B:233:0x0126, B:235:0x012c, B:238:0x0133, B:239:0x0142, B:242:0x0153, B:243:0x014e, B:245:0x0156, B:247:0x015c, B:250:0x0163, B:251:0x0172, B:254:0x0183, B:255:0x017e), top: B:47:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Map filterAndScaleVelocityMap(Object obj, Map map, Map map2, List list) {
        List list2;
        My7Calf my7Calf;
        NdaDDcD TmbWSdE;
        yluye yluyeVar;
        yluye yluyeVar2;
        NdaDDcD TmbWSdE2;
        long j;
        long j2;
        long j3;
        String w0KhwPmH4;
        String w0KhwPmH42;
        ixiNe ul9uLJUM;
        xuhRWx0Hg hwGIq43 = hwGIq43(obj);
        zcdOOfBAFa zcdoofbafa = zcdOOfBAFa.VjuiSz15;
        Float f = null;
        if (hwGIq43 != null && (yluyeVar = hwGIq43.rGxYDgGQl) != null && (yluyeVar2 = hwGIq43.O6GpiiET) != null && list != null && !list.isEmpty()) {
            Object obj2 = yluyeVar.ADIKda;
            ixiNe ixine = obj2 instanceof ixiNe ? (ixiNe) obj2 : null;
            if (ixine != null) {
                Object obj3 = yluyeVar.AAWjF6fH;
                ixiNe ixine2 = obj3 instanceof ixiNe ? (ixiNe) obj3 : null;
                if (ixine2 != null) {
                    Object obj4 = yluyeVar2.ADIKda;
                    Number number = obj4 instanceof Number ? (Number) obj4 : null;
                    if (number != null) {
                        long longValue = number.longValue();
                        Object obj5 = yluyeVar2.AAWjF6fH;
                        Number number2 = obj5 instanceof Number ? (Number) obj5 : null;
                        if (number2 != null) {
                            long longValue2 = number2.longValue();
                            if (longValue2 > longValue) {
                                try {
                                    TmbWSdE2 = TmbWSdE(obj);
                                } catch (Throwable unused) {
                                }
                                if (TmbWSdE2 != null && TmbWSdE2.UHRdfFZU) {
                                    long j4 = TmbWSdE2.CGCJaHsiIM;
                                    if (longValue <= j4 && j4 <= longValue2) {
                                        j = TmbWSdE2.CGCJaHsiIM;
                                        long j5 = j;
                                        if ((TmbWSdE2 != null || (r3 = TmbWSdE2.c3kDDFvK3) == null) && (r3 = hwGIq43.bZnQgG) == null && (r3 = hwGIq43.CaRhJh1) == null) {
                                            Map map3 = zcdoofbafa;
                                        }
                                        if (TmbWSdE2 == null) {
                                            j2 = 0;
                                            if (TmbWSdE2.GKq38MfC > 0) {
                                                j3 = TmbWSdE2.GKq38MfC;
                                                list2 = list;
                                                w0KhwPmH4 = w0KhwPmH4(list2, map3, longValue, j3);
                                                w0KhwPmH42 = w0KhwPmH4(list, map3, j5, j3);
                                                String w0KhwPmH43 = w0KhwPmH4(list, map3, longValue2, j3);
                                                if (SpeIa36AK.GNJJJSAf(w0KhwPmH4, w0KhwPmH42) || !SpeIa36AK.GNJJJSAf(w0KhwPmH43, w0KhwPmH42)) {
                                                    if (!SpeIa36AK.GNJJJSAf(w0KhwPmH4, w0KhwPmH42) || SpeIa36AK.GNJJJSAf(w0KhwPmH43, w0KhwPmH42)) {
                                                        ul9uLJUM = hwGIq43.ul9uLJUM(list, map2 == null ? zcdoofbafa : map2, j5, j3, map3);
                                                        list2 = list;
                                                        if (ul9uLJUM == null) {
                                                            hwGIq43.rGxYDgGQl = null;
                                                        } else if (SpeIa36AK.GNJJJSAf(w0KhwPmH4, w0KhwPmH42)) {
                                                            if (ul9uLJUM.equals(ixine)) {
                                                                hwGIq43.rGxYDgGQl = null;
                                                            } else {
                                                                ixiNe wMfnL4Ss = wMfnL4Ss(ul9uLJUM, ixine, j5 > longValue ? YEM40JkT.gF9zmS4((longValue2 - j5) / (j5 - longValue), MPkTA3x.ezDzCv6, 2.0f) : 1.0f);
                                                                hwGIq43.rGxYDgGQl = ixine.equals(wMfnL4Ss) ? null : new yluye(ixine, wMfnL4Ss);
                                                            }
                                                        } else if (ul9uLJUM.equals(ixine2)) {
                                                            hwGIq43.rGxYDgGQl = null;
                                                        } else {
                                                            ixiNe wMfnL4Ss2 = wMfnL4Ss(ul9uLJUM, ixine2, longValue2 > j5 ? YEM40JkT.gF9zmS4((j5 - longValue) / (longValue2 - j5), MPkTA3x.ezDzCv6, 2.0f) : 1.0f);
                                                            hwGIq43.rGxYDgGQl = wMfnL4Ss2.equals(ixine2) ? null : new yluye(wMfnL4Ss2, ixine2);
                                                        }
                                                        my7Calf = My7Calf.VjuiSz15;
                                                        if (map != null || map.isEmpty()) {
                                                            if (!UHRdfFZU.isEmpty() && (TmbWSdE = TmbWSdE(obj)) != null) {
                                                                TmbWSdE.sJLpDVHI = my7Calf;
                                                            }
                                                            return map;
                                                        }
                                                        if (UHRdfFZU.isEmpty()) {
                                                            Iterator it = map.entrySet().iterator();
                                                            while (it.hasNext()) {
                                                                Object value = ((Map.Entry) it.next()).getValue();
                                                                yluye yluyeVar3 = value instanceof yluye ? (yluye) value : null;
                                                                if (yluyeVar3 != null) {
                                                                    Object obj6 = yluyeVar3.ADIKda;
                                                                    m9fuUr m9fuur = obj6 instanceof m9fuUr ? (m9fuUr) obj6 : null;
                                                                    if (m9fuur == null) {
                                                                        continue;
                                                                    } else {
                                                                        Object obj7 = yluyeVar3.AAWjF6fH;
                                                                        m9fuUr m9fuur2 = obj7 instanceof m9fuUr ? (m9fuUr) obj7 : null;
                                                                        if (m9fuur2 != null && UycxZ1sk(m9fuur, m9fuur2)) {
                                                                            Map rGbTXx59A = rGbTXx59A(obj, TmbWSdE(obj), map2, list2);
                                                                            LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
                                                                            for (Map.Entry entry : map.entrySet()) {
                                                                                Object key = entry.getKey();
                                                                                Object value2 = entry.getValue();
                                                                                if ((key instanceof String) && (value2 instanceof yluye)) {
                                                                                    yluye yluyeVar4 = (yluye) value2;
                                                                                    Object obj8 = yluyeVar4.ADIKda;
                                                                                    m9fuUr m9fuur3 = obj8 instanceof m9fuUr ? (m9fuUr) obj8 : null;
                                                                                    Object obj9 = yluyeVar4.AAWjF6fH;
                                                                                    m9fuUr m9fuur4 = obj9 instanceof m9fuUr ? (m9fuUr) obj9 : null;
                                                                                    if (m9fuur3 == null || m9fuur4 == null || !UycxZ1sk(m9fuur3, m9fuur4)) {
                                                                                        linkedHashMap.put(key, value2);
                                                                                    } else {
                                                                                        Object obj10 = rGbTXx59A != null ? rGbTXx59A.get(key) : null;
                                                                                        m9fuUr m9fuur5 = obj10 instanceof m9fuUr ? (m9fuUr) obj10 : null;
                                                                                        if (m9fuur5 == null) {
                                                                                            m9fuur5 = fr1.wZgCypW(m9fuur3, m9fuur4, 0.5f);
                                                                                        }
                                                                                        linkedHashMap.put(key, gF9zmS4(m9fuur3, m9fuur4, m9fuur5, 1.0f));
                                                                                    }
                                                                                } else {
                                                                                    linkedHashMap.put(key, value2);
                                                                                }
                                                                            }
                                                                            return linkedHashMap;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            return map;
                                                        }
                                                        NdaDDcD TmbWSdE3 = TmbWSdE(obj);
                                                        float G6qHT2S = G6qHT2S(obj, TmbWSdE3);
                                                        float b41aE3Xw6x = b41aE3Xw6x(obj, TmbWSdE3);
                                                        if (G6qHT2S <= MPkTA3x.ezDzCv6) {
                                                            if (TmbWSdE3 != null) {
                                                                TmbWSdE3.sJLpDVHI = my7Calf;
                                                            }
                                                            return zcdoofbafa;
                                                        }
                                                        Map rGbTXx59A2 = rGbTXx59A(obj, TmbWSdE3, map2, list2);
                                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(map.size());
                                                        HashSet hashSet = new HashSet(map.size());
                                                        for (Map.Entry entry2 : map.entrySet()) {
                                                            Object key2 = entry2.getKey();
                                                            Object value3 = entry2.getValue();
                                                            if ((key2 instanceof String) && (value3 instanceof yluye)) {
                                                                String str = (String) key2;
                                                                Float f2 = (str == null || str.length() == 0) ? f : (Float) UHRdfFZU.get(str);
                                                                float floatValue = f2 != null ? f2.floatValue() : c3kDDFvK3(b41aE3Xw6x);
                                                                if (floatValue > MPkTA3x.ezDzCv6) {
                                                                    hashSet.add(key2);
                                                                    yluye yluyeVar5 = (yluye) value3;
                                                                    Object obj11 = yluyeVar5.ADIKda;
                                                                    m9fuUr m9fuur6 = obj11 instanceof m9fuUr ? (m9fuUr) obj11 : f;
                                                                    Object obj12 = yluyeVar5.AAWjF6fH;
                                                                    m9fuUr m9fuur7 = obj12 instanceof m9fuUr ? (m9fuUr) obj12 : f;
                                                                    if (m9fuur6 == 0 || m9fuur7 == 0) {
                                                                        linkedHashMap2.put(key2, value3);
                                                                    } else {
                                                                        float gF9zmS42 = Math.abs(floatValue - G6qHT2S) < 0.01f ? 1.0f : YEM40JkT.gF9zmS4(floatValue / G6qHT2S, MPkTA3x.ezDzCv6, 1.0f);
                                                                        if (gF9zmS42 < 0.999f || UycxZ1sk(m9fuur6, m9fuur7)) {
                                                                            Object obj13 = rGbTXx59A2 != null ? rGbTXx59A2.get(key2) : f;
                                                                            m9fuUr m9fuur8 = obj13 instanceof m9fuUr ? (m9fuUr) obj13 : null;
                                                                            if (m9fuur8 == null) {
                                                                                m9fuur8 = fr1.wZgCypW(m9fuur6, m9fuur7, 0.5f);
                                                                            }
                                                                            linkedHashMap2.put(key2, gF9zmS4(m9fuur6, m9fuur7, m9fuur8, gF9zmS42));
                                                                        } else {
                                                                            linkedHashMap2.put(key2, value3);
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                linkedHashMap2.put(key2, value3);
                                                            }
                                                            f = null;
                                                        }
                                                        if (TmbWSdE3 != null) {
                                                            TmbWSdE3.sJLpDVHI = hashSet;
                                                        }
                                                        return linkedHashMap2;
                                                    }
                                                    hwGIq43.rGxYDgGQl = null;
                                                }
                                            }
                                        } else {
                                            j2 = 0;
                                        }
                                        j3 = hwGIq43.oi1me3gJ;
                                        if (j3 > j2) {
                                            j3 = hwGIq43.Kw4VCW3;
                                            if (j3 <= j2) {
                                                j3 = Long.MAX_VALUE;
                                            }
                                        }
                                        list2 = list;
                                        w0KhwPmH4 = w0KhwPmH4(list2, map3, longValue, j3);
                                        w0KhwPmH42 = w0KhwPmH4(list, map3, j5, j3);
                                        String w0KhwPmH432 = w0KhwPmH4(list, map3, longValue2, j3);
                                        if (SpeIa36AK.GNJJJSAf(w0KhwPmH4, w0KhwPmH42)) {
                                        }
                                        if (SpeIa36AK.GNJJJSAf(w0KhwPmH4, w0KhwPmH42)) {
                                        }
                                        ul9uLJUM = hwGIq43.ul9uLJUM(list, map2 == null ? zcdoofbafa : map2, j5, j3, map3);
                                        list2 = list;
                                        if (ul9uLJUM == null) {
                                        }
                                        my7Calf = My7Calf.VjuiSz15;
                                        if (map != null) {
                                        }
                                        if (!UHRdfFZU.isEmpty()) {
                                            TmbWSdE.sJLpDVHI = my7Calf;
                                        }
                                        return map;
                                    }
                                }
                                j = hwGIq43.rinpGNjq6;
                                if (longValue > j || j > longValue2) {
                                    j = (longValue + longValue2) / 2;
                                }
                                long j52 = j;
                                if (TmbWSdE2 != null) {
                                }
                                Map map32 = zcdoofbafa;
                                if (TmbWSdE2 == null) {
                                }
                                j3 = hwGIq43.oi1me3gJ;
                                if (j3 > j2) {
                                }
                                list2 = list;
                                w0KhwPmH4 = w0KhwPmH4(list2, map32, longValue, j3);
                                w0KhwPmH42 = w0KhwPmH4(list, map32, j52, j3);
                                String w0KhwPmH4322 = w0KhwPmH4(list, map32, longValue2, j3);
                                if (SpeIa36AK.GNJJJSAf(w0KhwPmH4, w0KhwPmH42)) {
                                }
                                if (SpeIa36AK.GNJJJSAf(w0KhwPmH4, w0KhwPmH42)) {
                                }
                                ul9uLJUM = hwGIq43.ul9uLJUM(list, map2 == null ? zcdoofbafa : map2, j52, j3, map32);
                                list2 = list;
                                if (ul9uLJUM == null) {
                                }
                                my7Calf = My7Calf.VjuiSz15;
                                if (map != null) {
                                }
                                if (!UHRdfFZU.isEmpty()) {
                                }
                                return map;
                            }
                        }
                    }
                }
            }
        }
        list2 = list;
        my7Calf = My7Calf.VjuiSz15;
        if (map != null) {
        }
        if (!UHRdfFZU.isEmpty()) {
        }
        return map;
    }

    public static yluye gF9zmS4(m9fuUr m9fuur, m9fuUr m9fuur2, m9fuUr m9fuur3, float f) {
        float f2;
        float f3;
        float f4;
        float[] fArr;
        float Pklcmu2 = Pklcmu2(m9fuur.f6rOkeW, m9fuur2.f6rOkeW, m9fuur3.f6rOkeW, f);
        float Pklcmu22 = Pklcmu2(m9fuur.whjgU, m9fuur2.whjgU, m9fuur3.whjgU, f);
        float Pklcmu23 = Pklcmu2(m9fuur.ADIKda, m9fuur2.ADIKda, m9fuur3.ADIKda, f);
        float sJLpDVHI2 = sJLpDVHI(Pklcmu2(m9fuur.ezDzCv6, m9fuur2.ezDzCv6, m9fuur3.ezDzCv6, f), m9fuur3.ezDzCv6);
        float sJLpDVHI3 = sJLpDVHI(Pklcmu2(m9fuur.ul9uLJUM, m9fuur2.ul9uLJUM, m9fuur3.ul9uLJUM, f), m9fuur3.ul9uLJUM);
        float f5 = m9fuur.AAWjF6fH;
        float f6 = m9fuur.QVd7WzeM;
        float f7 = m9fuur.l844Z;
        float f8 = m9fuur2.AAWjF6fH;
        float f9 = m9fuur2.QVd7WzeM;
        float f10 = m9fuur2.l844Z;
        float f11 = m9fuur3.AAWjF6fH;
        float f12 = m9fuur3.QVd7WzeM;
        float f13 = m9fuur3.l844Z;
        if (!YEM40JkT.IIZXRTC(f11)) {
            f11 = 0.0f;
        }
        if (!YEM40JkT.IIZXRTC(f12)) {
            f12 = 0.0f;
        }
        if (!YEM40JkT.IIZXRTC(f13)) {
            f13 = 0.0f;
        }
        if (YEM40JkT.IIZXRTC(f5) && YEM40JkT.IIZXRTC(f6) && YEM40JkT.IIZXRTC(f7) && YEM40JkT.IIZXRTC(f8) && YEM40JkT.IIZXRTC(f9) && YEM40JkT.IIZXRTC(f10) && YEM40JkT.IIZXRTC(f) && f > MPkTA3x.ezDzCv6) {
            f2 = Pklcmu23;
            if (f5 == MPkTA3x.ezDzCv6 && f6 == MPkTA3x.ezDzCv6 && f8 == MPkTA3x.ezDzCv6 && f9 == MPkTA3x.ezDzCv6 && f11 == MPkTA3x.ezDzCv6 && f12 == MPkTA3x.ezDzCv6) {
                double d = f;
                double d2 = (((((((f10 - f13) % 360.0d) + 540.0d) % 360.0d) - 180.0d) * d) - ((((((f7 - f13) % 360.0d) + 540.0d) % 360.0d) - 180.0d) * d)) * 0.5d;
                double d3 = 85.0f;
                double d4 = -d3;
                if (d2 < d4) {
                    d2 = d4;
                } else if (d2 > d3) {
                    d2 = d3;
                }
                double d5 = f13;
                fArr = new float[]{MPkTA3x.ezDzCv6, MPkTA3x.ezDzCv6, (float) (d5 - d2), MPkTA3x.ezDzCv6, MPkTA3x.ezDzCv6, (float) (d5 + d2)};
                f3 = sJLpDVHI2;
                f4 = sJLpDVHI3;
            } else {
                f3 = sJLpDVHI2;
                f4 = sJLpDVHI3;
                double d6 = f11;
                double d7 = f12;
                double d8 = f13;
                double[] sJLpDVHI4 = YEM40JkT.sJLpDVHI(d6, d7, d8);
                double[] sJLpDVHI5 = YEM40JkT.sJLpDVHI(f5, f6, f7);
                double[] sJLpDVHI6 = YEM40JkT.sJLpDVHI(f8, f9, f10);
                double[] dArr = {sJLpDVHI4[0], -sJLpDVHI4[1], -sJLpDVHI4[2], -sJLpDVHI4[3]};
                double[] rebHBOT7M = YEM40JkT.rebHBOT7M(YEM40JkT.iAaOLnv(dArr, sJLpDVHI5));
                double[] rebHBOT7M2 = YEM40JkT.rebHBOT7M(YEM40JkT.iAaOLnv(dArr, sJLpDVHI6));
                double d9 = f * 0.5d;
                double d10 = (rebHBOT7M2[0] - rebHBOT7M[0]) * d9;
                double d11 = (rebHBOT7M2[1] - rebHBOT7M[1]) * d9;
                double d12 = (rebHBOT7M2[2] - rebHBOT7M[2]) * d9;
                double radians = Math.toRadians(85.0f);
                double sqrt = Math.sqrt((d12 * d12) + (d11 * d11) + (d10 * d10));
                if (sqrt > radians && sqrt > 1.0E-12d) {
                    double d13 = radians / sqrt;
                    d10 *= d13;
                    d11 *= d13;
                    d12 *= d13;
                }
                double[] iAaOLnv = YEM40JkT.iAaOLnv(sJLpDVHI4, YEM40JkT.TmbWSdE(-d10, -d11, -d12));
                double[] iAaOLnv2 = YEM40JkT.iAaOLnv(sJLpDVHI4, YEM40JkT.TmbWSdE(d10, d11, d12));
                float[] PQeTSVc = YEM40JkT.PQeTSVc(YEM40JkT.DPcYq08IPM(iAaOLnv), d6, d7, d8);
                float[] PQeTSVc2 = YEM40JkT.PQeTSVc(YEM40JkT.DPcYq08IPM(iAaOLnv2), d6, d7, d8);
                fArr = new float[]{PQeTSVc[0], PQeTSVc[1], PQeTSVc[2], PQeTSVc2[0], PQeTSVc2[1], PQeTSVc2[2]};
            }
        } else {
            f2 = Pklcmu23;
            f3 = sJLpDVHI2;
            f4 = sJLpDVHI3;
            fArr = new float[]{f11, f12, f13, f11, f12, f13};
        }
        float f14 = KFWzVXZUa(m9fuur3.UgSSdblux) ? m9fuur3.UgSSdblux : 1.0f;
        float f15 = KFWzVXZUa(m9fuur3.HFMOOd6dn) ? m9fuur3.HFMOOd6dn : 0.0f;
        float f16 = KFWzVXZUa(m9fuur3.pCMOplmOO) ? m9fuur3.pCMOplmOO : 0.0f;
        return new yluye(new m9fuUr(m9fuur3.f6rOkeW - Pklcmu2, m9fuur3.whjgU - Pklcmu22, m9fuur3.ezDzCv6 - f3, m9fuur3.ul9uLJUM - f4, fArr[2], f14, f15, f16, m9fuur3.ADIKda - f2, fArr[0], fArr[1]), new m9fuUr(m9fuur3.f6rOkeW + Pklcmu2, m9fuur3.whjgU + Pklcmu22, m9fuur3.ezDzCv6 + f3, m9fuur3.ul9uLJUM + f4, fArr[5], f14, f15, f16, m9fuur3.ADIKda + f2, fArr[3], fArr[4]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [My7Calf] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.HashSet] */
    public static final float getEffectiveMaxShutter(CIEeezFy cIEeezFy) {
        ?? r2;
        if (cIEeezFy == null) {
            return MPkTA3x.ezDzCv6;
        }
        if (UHRdfFZU.isEmpty()) {
            return cIEeezFy.rj2oTU;
        }
        float c3kDDFvK32 = c3kDDFvK3(cIEeezFy.rj2oTU);
        Map map = cIEeezFy.qLct9R1Ik;
        if (map == null || map.isEmpty()) {
            r2 = My7Calf.VjuiSz15;
        } else {
            r2 = new HashSet(map.size());
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                if (SpeIa36AK.GNJJJSAf(entry.getValue(), Boolean.TRUE) && (key instanceof String)) {
                    r2.add(key);
                }
            }
        }
        return r2.isEmpty() ? c3kDDFvK32 : IIZXRTC(PQeTSVc(cIEeezFy.f6rOkeW, r2), c3kDDFvK32);
    }

    public static final int getLayerShutterConfigHash() {
        ConcurrentHashMap concurrentHashMap = UHRdfFZU;
        if (concurrentHashMap.isEmpty()) {
            return 0;
        }
        int i = 1;
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            String str = (String) entry.getKey();
            float floatValue = ((Number) entry.getValue()).floatValue();
            i = Float.floatToIntBits(floatValue) ^ (str.hashCode() + (i * 31));
        }
        return i;
    }

    public static final float getLayerShutterForRenderer(Object obj, String str) {
        ConcurrentHashMap concurrentHashMap = UHRdfFZU;
        if (concurrentHashMap.isEmpty()) {
            xuhRWx0Hg hwGIq43 = hwGIq43(obj);
            return hwGIq43 != null ? hwGIq43.qLct9R1Ik : G6qHT2S(obj, TmbWSdE(obj));
        }
        if (str == null || oS1pctgTVU(obj, str)) {
            NdaDDcD TmbWSdE = TmbWSdE(obj);
            if (G6qHT2S(obj, TmbWSdE) > MPkTA3x.ezDzCv6) {
                float b41aE3Xw6x = b41aE3Xw6x(obj, TmbWSdE);
                Float f = (str == null || str.length() == 0) ? null : (Float) concurrentHashMap.get(str);
                return f != null ? f.floatValue() : c3kDDFvK3(b41aE3Xw6x);
            }
        }
        return MPkTA3x.ezDzCv6;
    }

    public static xuhRWx0Hg hwGIq43(Object obj) {
        if (obj instanceof xuhRWx0Hg) {
            return (xuhRWx0Hg) obj;
        }
        if (obj instanceof qcMlACWN) {
            return ((qcMlACWN) obj).ezDzCv6;
        }
        if (obj instanceof Yh9SB1) {
            return ((Yh9SB1) obj).whjgU;
        }
        if (obj instanceof JSgGb7) {
            return ((JSgGb7) obj).ezDzCv6;
        }
        if (obj instanceof lntaN) {
            return ((lntaN) obj).ezDzCv6;
        }
        return null;
    }

    public static final float iAaOLnv() {
        try {
            WeakReference weakReference = VjuiSz15;
            j7erPF j7erpf = weakReference != null ? (j7erPF) weakReference.get() : null;
            if (j7erpf != null) {
                float c3kDDFvK32 = c3kDDFvK3(j7erpf.HFMOOd6dn());
                gF9zmS4 = c3kDDFvK32;
                return c3kDDFvK32;
            }
        } catch (Throwable unused) {
        }
        return gF9zmS4;
    }

    public static final void loadLayerShuttersFromProjectJson(Gs0LuPN gs0LuPN) {
        LinkedHashMap linkedHashMap;
        float f;
        ConcurrentHashMap concurrentHashMap = UHRdfFZU;
        concurrentHashMap.clear();
        if (gs0LuPN == null) {
            return;
        }
        try {
            Gs0LuPN wZgCypW = gs0LuPN.wZgCypW("layerShutterAngles");
            if (wZgCypW != null && (linkedHashMap = wZgCypW.f6rOkeW) != null) {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (key instanceof String) {
                        if (value instanceof Number) {
                            f = ((Number) value).floatValue();
                        } else {
                            if (value instanceof String) {
                                String str = (String) value;
                                SpeIa36AK.GKq38MfC(str, "<this>");
                                Float f2 = null;
                                try {
                                    if (KOyQsxOS.UycxZ1sk(str)) {
                                        f2 = Float.valueOf(Float.parseFloat(str));
                                    }
                                } catch (NumberFormatException unused) {
                                }
                                if (f2 != null) {
                                    f = f2.floatValue();
                                }
                            }
                            f = -1.0f;
                        }
                        if (f >= MPkTA3x.ezDzCv6) {
                            concurrentHashMap.put(key, Float.valueOf(c3kDDFvK3(f)));
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public static float oNyrbkj3mb(float f, float f2, float f3) {
        float f4;
        if (KFWzVXZUa(f) && KFWzVXZUa(f2) && KFWzVXZUa(f3)) {
            float f5 = f2 - f;
            if (KFWzVXZUa(f5)) {
                f4 = f5 % 360.0f;
                if (f4 > 180.0f) {
                    f4 -= 360.0f;
                }
                if (f4 < -180.0f) {
                    f4 += 360.0f;
                }
            } else {
                f4 = MPkTA3x.ezDzCv6;
            }
            float gF9zmS42 = f - (YEM40JkT.gF9zmS4(f4, -85.0f, 85.0f) * f3);
            if (KFWzVXZUa(gF9zmS42)) {
                return gF9zmS42;
            }
        }
        return f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003a, code lost:
    
        if (r4.contains(r5) != false) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0041  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.Set] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean oS1pctgTVU(Object obj, String str) {
        boolean z;
        NdaDDcD TmbWSdE;
        xuhRWx0Hg hwGIq43 = hwGIq43(obj);
        boolean z2 = true;
        if (hwGIq43 != null) {
            Map map = hwGIq43.rj2oTU;
            if (map == null || !map.containsKey(str)) {
                Set set = hwGIq43.VqSO4Lt;
                if (set != null) {
                    if (!set.contains(str)) {
                        z = true;
                        TmbWSdE = TmbWSdE(obj);
                        if (TmbWSdE != null) {
                            ?? r3 = TmbWSdE.sJLpDVHI;
                            if (r3 == 0 || !r3.contains(str)) {
                                Set set2 = TmbWSdE.gF9zmS4;
                                if (set2 != null) {
                                }
                            }
                        }
                        z2 = z;
                        if (z2) {
                            return OoSFfuaRsz(str);
                        }
                        return false;
                    }
                }
            }
            return true;
        }
        z = false;
        TmbWSdE = TmbWSdE(obj);
        if (TmbWSdE != null) {
        }
        z2 = z;
        if (z2) {
        }
    }

    public static Map rGbTXx59A(Object obj, NdaDDcD ndaDDcD, Map map, List list) {
        Map map2;
        Map map3 = null;
        if (map != null && !map.isEmpty() && list != null && !list.isEmpty()) {
            if (ndaDDcD != null && ndaDDcD.hwGIq43 == map && ndaDDcD.w0KhwPmH4 == list && ndaDDcD.TmbWSdE == ndaDDcD.CGCJaHsiIM) {
                return ndaDDcD.rebHBOT7M;
            }
            try {
                if (vOY1MgJ.ADIKda(list)) {
                    JSgGb7 nccOKIk2y = obj instanceof qcMlACWN ? ((qcMlACWN) obj).JDp16 : obj instanceof Yh9SB1 ? ((Yh9SB1) obj).nccOKIk2y() : obj instanceof JSgGb7 ? (JSgGb7) obj : null;
                    if (nccOKIk2y != null) {
                        xm Je7HgT = vOY1MgJ.Je7HgT(list, map, nccOKIk2y.DVehOvVpO(list, map, zcdOOfBAFa.VjuiSz15));
                        if ((Je7HgT != null ? Je7HgT.QVd7WzeM : null) instanceof Map) {
                            Object obj2 = Je7HgT.QVd7WzeM;
                            SpeIa36AK.gF9zmS4(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                            map2 = (Map) obj2;
                        } else {
                            if ((Je7HgT != null ? Je7HgT.AAWjF6fH : null) instanceof Map) {
                                Object obj3 = Je7HgT.AAWjF6fH;
                                SpeIa36AK.gF9zmS4(obj3, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                                map2 = (Map) obj3;
                            }
                        }
                        map3 = map2;
                    }
                } else {
                    map3 = map;
                }
            } catch (Throwable unused) {
            }
            if (ndaDDcD != null) {
                ndaDDcD.hwGIq43 = map;
                ndaDDcD.w0KhwPmH4 = list;
                ndaDDcD.TmbWSdE = ndaDDcD.CGCJaHsiIM;
                ndaDDcD.rebHBOT7M = map3;
            }
        }
        return map3;
    }

    public static final String rebHBOT7M(String str) {
        String str2;
        Object value;
        String str3;
        if (str == null || str.length() == 0) {
            return "";
        }
        try {
            WeakReference weakReference = GNJJJSAf;
            l9NrQ9 l9nrq9 = weakReference != null ? (l9NrQ9) weakReference.get() : null;
            Object obj = l9nrq9 != null ? l9nrq9.ETXmI : null;
            de0C1i de0c1i = obj instanceof de0C1i ? (de0C1i) obj : null;
            value = de0c1i != null ? de0c1i.getValue() : null;
        } catch (Throwable unused) {
        }
        if (value instanceof Map) {
            Object obj2 = ((Map) value).get(str);
            wrznDVW wrzndvw = obj2 instanceof wrznDVW ? (wrznDVW) obj2 : null;
            if (wrzndvw != null && (str3 = wrzndvw.whjgU) != null) {
                str2 = DtCPkAhvHS.YlnM712G(str3).toString();
            }
            return (str2 == null || str2.length() == 0) ? str : str2;
        }
        if (value instanceof List) {
            Iterator it = ((List) value).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                wrznDVW wrzndvw2 = next instanceof wrznDVW ? (wrznDVW) next : null;
                if (wrzndvw2 != null && SpeIa36AK.GNJJJSAf(str, wrzndvw2.f6rOkeW)) {
                    String str4 = wrzndvw2.whjgU;
                    str2 = str4 != null ? DtCPkAhvHS.YlnM712G(str4).toString() : null;
                    if (str2 == null || str2.length() == 0) {
                        break;
                    }
                    return str2;
                }
            }
        }
        return str;
    }

    public static float sJLpDVHI(float f, float f2) {
        if (!KFWzVXZUa(f) || !KFWzVXZUa(f2)) {
            return MPkTA3x.ezDzCv6;
        }
        float abs = Math.abs(f2);
        if (abs < 1.0E-4f) {
            return MPkTA3x.ezDzCv6;
        }
        float f3 = abs * 0.45f;
        return YEM40JkT.gF9zmS4(f, -f3, f3);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List scaleMotionBlurSamples(Object obj, String str, List list, long j, long j2) {
        long j3;
        float b41aE3Xw6x;
        ConcurrentHashMap concurrentHashMap = UHRdfFZU;
        if (!concurrentHashMap.isEmpty() && list != null && !list.isEmpty() && j2 > j) {
            NdaDDcD TmbWSdE = TmbWSdE(obj);
            if (TmbWSdE != null) {
                long j4 = TmbWSdE.CGCJaHsiIM;
                if (j <= j4 && j4 <= j2) {
                    j3 = TmbWSdE.CGCJaHsiIM;
                    if (str == null && !oS1pctgTVU(obj, str)) {
                        if (TmbWSdE != null) {
                            TmbWSdE.IIZXRTC = str;
                            TmbWSdE.be1UVu8 = 0.5f;
                            TmbWSdE.PQeTSVc = MPkTA3x.ezDzCv6;
                        }
                        return YEM40JkT.be1UVu8(new s7imT48h(j3, 0.5f));
                    }
                    float G6qHT2S = G6qHT2S(obj, TmbWSdE);
                    b41aE3Xw6x = b41aE3Xw6x(obj, TmbWSdE);
                    if (str != null) {
                        Float f = str.length() == 0 ? null : (Float) concurrentHashMap.get(str);
                        b41aE3Xw6x = f != null ? f.floatValue() : c3kDDFvK3(b41aE3Xw6x);
                    }
                    if (b41aE3Xw6x > MPkTA3x.ezDzCv6) {
                        if (TmbWSdE != null) {
                            TmbWSdE.IIZXRTC = str;
                            TmbWSdE.be1UVu8 = 0.5f;
                            TmbWSdE.PQeTSVc = MPkTA3x.ezDzCv6;
                        }
                        return YEM40JkT.be1UVu8(new s7imT48h(j3, 0.5f));
                    }
                    float f2 = 1.0f;
                    if (G6qHT2S > MPkTA3x.ezDzCv6 && Math.abs(b41aE3Xw6x - G6qHT2S) >= 0.01f) {
                        float gF9zmS42 = YEM40JkT.gF9zmS4(b41aE3Xw6x / G6qHT2S, MPkTA3x.ezDzCv6, 1.0f);
                        double d = j2 - j;
                        float gF9zmS43 = YEM40JkT.gF9zmS4((float) ((j3 - j) / d), MPkTA3x.ezDzCv6, 1.0f);
                        float f3 = gF9zmS42 * 0.5f;
                        float f4 = gF9zmS43 - f3;
                        float f5 = gF9zmS43 + f3;
                        if (f4 < MPkTA3x.ezDzCv6) {
                            f5 = Math.min(1.0f, f5 - f4);
                            f4 = 0.0f;
                        }
                        if (f5 > 1.0f) {
                            f4 = Math.max(MPkTA3x.ezDzCv6, f4 - (f5 - 1.0f));
                            f5 = 1.0f;
                        }
                        float max = Math.max(MPkTA3x.ezDzCv6, f5 - f4);
                        if (TmbWSdE != null) {
                            TmbWSdE.IIZXRTC = str;
                            TmbWSdE.be1UVu8 = f4;
                            TmbWSdE.PQeTSVc = max;
                        }
                        ArrayList arrayList = new ArrayList(list.size());
                        for (Object obj2 : list) {
                            s7imT48h s7imt48h = obj2 instanceof s7imT48h ? (s7imT48h) obj2 : null;
                            if (s7imt48h != null) {
                                float gF9zmS44 = YEM40JkT.gF9zmS4((YEM40JkT.gF9zmS4(s7imt48h.whjgU, MPkTA3x.ezDzCv6, f2) * max) + f4, MPkTA3x.ezDzCv6, f2);
                                arrayList.add(new s7imT48h(Math.max(0L, SpeIa36AK.KFWzVXZUa((gF9zmS44 * d) + j)), gF9zmS44));
                                f2 = 1.0f;
                            }
                        }
                        return arrayList;
                    }
                    if (TmbWSdE != null) {
                        TmbWSdE.IIZXRTC = str;
                        TmbWSdE.be1UVu8 = MPkTA3x.ezDzCv6;
                        TmbWSdE.PQeTSVc = 1.0f;
                    }
                }
            }
            j3 = (j + j2) / 2;
            if (str == null) {
            }
            float G6qHT2S2 = G6qHT2S(obj, TmbWSdE);
            b41aE3Xw6x = b41aE3Xw6x(obj, TmbWSdE);
            if (str != null) {
            }
            if (b41aE3Xw6x > MPkTA3x.ezDzCv6) {
            }
        }
        return list;
    }

    public static final float unscaleSampleFrac(Object obj, wrznDVW wrzndvw, float f) {
        NdaDDcD TmbWSdE;
        if (!UHRdfFZU.isEmpty() && (TmbWSdE = TmbWSdE(obj)) != null) {
            String str = wrzndvw != null ? wrzndvw.f6rOkeW : null;
            if (str != null && str.equals(TmbWSdE.IIZXRTC)) {
                float f2 = TmbWSdE.PQeTSVc;
                if (f2 <= 1.0E-5f) {
                    return 0.5f;
                }
                if (f2 < 0.999f || TmbWSdE.be1UVu8 > 1.0E-5f) {
                    return YEM40JkT.gF9zmS4((f - TmbWSdE.be1UVu8) / f2, MPkTA3x.ezDzCv6, 1.0f);
                }
            }
        }
        return f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        if (r3 > 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0021, code lost:
    
        r2 = r8;
        r5 = r3;
        r3 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002b, code lost:
    
        if (r3 > 0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void updateFrameCenterMs(Object obj, long j) {
        Map map;
        long j2;
        if (obj == null) {
            return;
        }
        xuhRWx0Hg hwGIq43 = hwGIq43(obj);
        if (hwGIq43 == null || (map = hwGIq43.bZnQgG) == null) {
            map = hwGIq43 != null ? hwGIq43.CaRhJh1 : null;
        }
        Map map2 = map;
        if (hwGIq43 != null) {
            j2 = hwGIq43.oi1me3gJ;
        }
        if (hwGIq43 != null) {
            j2 = hwGIq43.Kw4VCW3;
        }
        long j3 = j;
        long j4 = 0;
        Object obj2 = obj;
        RgszFzzQd(obj2, j3, j4, map2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0030, code lost:
    
        if (r10 > 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0039, code lost:
    
        if (r10 > 0) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void updateFrameTiming(Object obj, long j, long j2, Map map) {
        Map map2;
        long j3;
        Object obj2;
        long j4;
        if (obj != null && sBdI1DoRUZ.VjuiSz15()) {
            xuhRWx0Hg hwGIq43 = hwGIq43(obj);
            if (map == null) {
                map = null;
                Map map3 = hwGIq43 != null ? hwGIq43.bZnQgG : null;
                if (map3 != null) {
                    map2 = map3;
                    if (j2 <= 0) {
                        if (hwGIq43 != null) {
                            j2 = hwGIq43.oi1me3gJ;
                        }
                        if (hwGIq43 != null) {
                            j2 = hwGIq43.Kw4VCW3;
                        }
                        j3 = 0;
                        obj2 = obj;
                        j4 = j;
                        RgszFzzQd(obj2, j4, j3, map2);
                    }
                    obj2 = obj;
                    j4 = j;
                    j3 = j2;
                    RgszFzzQd(obj2, j4, j3, map2);
                }
                if (hwGIq43 != null) {
                    map = hwGIq43.CaRhJh1;
                }
            }
            map2 = map;
            if (j2 <= 0) {
            }
            obj2 = obj;
            j4 = j;
            j3 = j2;
            RgszFzzQd(obj2, j4, j3, map2);
        }
    }

    public static String w0KhwPmH4(List list, Map map, long j, long j2) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                return null;
            }
            Object next = it.next();
            wrznDVW wrzndvw = next instanceof wrznDVW ? (wrznDVW) next : null;
            if (wrzndvw != null && (wrzndvw.ul9uLJUM instanceof Qcmk62)) {
                String str = wrzndvw.f6rOkeW;
                if (!SpeIa36AK.GNJJJSAf(map.get(str), Boolean.FALSE) && wrzndvw.K9OlLG(j, j2)) {
                    return str;
                }
            }
        }
    }

    public static ixiNe wMfnL4Ss(ixiNe ixine, ixiNe ixine2, float f) {
        if (ixine.equals(ixine2) || f <= 1.0E-4f) {
            return ixine;
        }
        float f7PKgqLlb0 = f7PKgqLlb0(ixine.f6rOkeW, ixine2.f6rOkeW, f);
        float f7PKgqLlb02 = f7PKgqLlb0(ixine.whjgU, ixine2.whjgU, f);
        float f7PKgqLlb03 = f7PKgqLlb0(ixine.ezDzCv6, ixine2.ezDzCv6, f);
        float oNyrbkj3mb = oNyrbkj3mb(ixine.ul9uLJUM, ixine2.ul9uLJUM, f);
        float oNyrbkj3mb2 = oNyrbkj3mb(ixine.l844Z, ixine2.l844Z, f);
        float oNyrbkj3mb3 = oNyrbkj3mb(ixine.UgSSdblux, ixine2.UgSSdblux, f);
        float f7PKgqLlb04 = f7PKgqLlb0(ixine.HFMOOd6dn, ixine2.HFMOOd6dn, f);
        return new ixiNe(f7PKgqLlb0, f7PKgqLlb02, f7PKgqLlb03, oNyrbkj3mb, oNyrbkj3mb2, oNyrbkj3mb3, f7PKgqLlb04 < 0.01f ? 0.01f : f7PKgqLlb04, ixine.pCMOplmOO);
    }

    public static final void writeLayerShuttersToProjectJson(Gs0LuPN gs0LuPN) {
        if (gs0LuPN != null) {
            ConcurrentHashMap concurrentHashMap = UHRdfFZU;
            if (concurrentHashMap.isEmpty()) {
                return;
            }
            try {
                Gs0LuPN gs0LuPN2 = new Gs0LuPN();
                Iterator it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    gs0LuPN2.LjzdkTaiR((String) ((Map.Entry) it.next()).getKey(), c3kDDFvK3(((Number) r2.getValue()).floatValue()));
                }
                if (gs0LuPN2.f6rOkeW.isEmpty()) {
                    return;
                }
                gs0LuPN.v1apS(gs0LuPN2, "layerShutterAngles");
            } catch (Throwable unused) {
            }
        }
    }
}
