package com.alluka.keyflawx.effects.loader;

import defpackage.DtCPkAhvHS;
import defpackage.M4FSz2N1fE;
import defpackage.RVOPG4v9f;
import defpackage.SpeIa36AK;
import defpackage.YEM40JkT;
import defpackage.YcwJX2lV;
import defpackage.btPX4QfKz;
import defpackage.mkTB6dO;
import defpackage.w818mUF;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public final class SuiteRegistrar {
    public static Map CGCJaHsiIM;
    public static ArrayList GNJJJSAf;
    public static List VjuiSz15;
    public static final HashMap gF9zmS4 = new HashMap();
    public static final HashMap UHRdfFZU = new HashMap();
    public static final Set GKq38MfC = SpeIa36AK.oS1pctgTVU("Custom", "Warna", "Distorsi", "Stilisasi", "Blur", "Simulasi", "Generator", "Gerak");

    public static final synchronized void CGCJaHsiIM(RVOPG4v9f rVOPG4v9f) {
        synchronized (SuiteRegistrar.class) {
            if (rVOPG4v9f != null) {
                try {
                    if (VjuiSz15()) {
                        ArrayList arrayList = GNJJJSAf;
                        if (arrayList == null) {
                            return;
                        }
                        Map map = CGCJaHsiIM;
                        if (map == null) {
                            return;
                        }
                        List list = (List) gF9zmS4.remove(rVOPG4v9f.UHRdfFZU);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                map.remove((String) it.next());
                            }
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                if (next != null) {
                                    String obj = next.toString();
                                    if (!list.isEmpty()) {
                                        Iterator it3 = list.iterator();
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                break;
                                            } else if (DtCPkAhvHS.RgszFzzQd(obj, (String) it3.next())) {
                                                it2.remove();
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        List list2 = VjuiSz15;
                        if (list2 != null) {
                            list2.remove(rVOPG4v9f.GKq38MfC);
                            list2.remove("520 Pro FX");
                            list2.remove("KeyflawX Ultimate 520 Pro FX Suite");
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f1, code lost:
    
        if (com.alluka.keyflawx.effects.loader.SuiteRegistrar.GKq38MfC.contains(r9) == false) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0045 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:8:0x0007, B:11:0x000f, B:15:0x0015, B:19:0x001b, B:23:0x0021, B:25:0x002b, B:28:0x003f, B:30:0x0045, B:31:0x0048, B:33:0x0056, B:35:0x0089, B:37:0x0099, B:42:0x009f, B:44:0x00a9, B:45:0x00e0, B:47:0x00e4, B:50:0x00eb, B:52:0x00f5, B:54:0x00fb, B:56:0x00fe, B:59:0x00b4, B:61:0x00cb, B:65:0x011b, B:69:0x0039), top: B:7:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:8:0x0007, B:11:0x000f, B:15:0x0015, B:19:0x001b, B:23:0x0021, B:25:0x002b, B:28:0x003f, B:30:0x0045, B:31:0x0048, B:33:0x0056, B:35:0x0089, B:37:0x0099, B:42:0x009f, B:44:0x00a9, B:45:0x00e0, B:47:0x00e4, B:50:0x00eb, B:52:0x00f5, B:54:0x00fb, B:56:0x00fe, B:59:0x00b4, B:61:0x00cb, B:65:0x011b, B:69:0x0039), top: B:7:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void GNJJJSAf(RVOPG4v9f rVOPG4v9f) {
        int size;
        int i;
        List list;
        synchronized (SuiteRegistrar.class) {
            if (rVOPG4v9f != null) {
                try {
                    if (VjuiSz15()) {
                        List list2 = VjuiSz15;
                        if (list2 == null) {
                            return;
                        }
                        ArrayList arrayList = GNJJJSAf;
                        if (arrayList == null) {
                            return;
                        }
                        Map map = CGCJaHsiIM;
                        if (map == null) {
                            return;
                        }
                        String str = rVOPG4v9f.GKq38MfC;
                        if (!SpeIa36AK.GNJJJSAf(str, "KeyflawX Ultimate 520 Pro FX Suite")) {
                            if (SpeIa36AK.GNJJJSAf(rVOPG4v9f.UHRdfFZU, "keyflaw_ultimate_520_pro_suite")) {
                            }
                            if (!list2.contains(str)) {
                                list2.add(str);
                            }
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = rVOPG4v9f.gF9zmS4;
                            size = arrayList3.size();
                            i = 0;
                            while (i < size) {
                                Object obj = arrayList3.get(i);
                                i++;
                                M4FSz2N1fE m4FSz2N1fE = (M4FSz2N1fE) obj;
                                String str2 = "suite_" + rVOPG4v9f.UHRdfFZU + '_' + m4FSz2N1fE.CGCJaHsiIM;
                                ArrayList arrayList4 = m4FSz2N1fE.UHRdfFZU;
                                ArrayList arrayList5 = new ArrayList();
                                int size2 = arrayList4.size();
                                int i2 = 0;
                                while (i2 < size2) {
                                    Object obj2 = arrayList4.get(i2);
                                    i2++;
                                    String str3 = str;
                                    Object GNJJJSAf2 = w818mUF.GNJJJSAf((YcwJX2lV) obj2);
                                    if (GNJJJSAf2 != null) {
                                        arrayList5.add(GNJJJSAf2);
                                    }
                                    str = str3;
                                }
                                String str4 = str;
                                if (m4FSz2N1fE.GKq38MfC.isEmpty()) {
                                    list = YEM40JkT.be1UVu8(w818mUF.CGCJaHsiIM(m4FSz2N1fE.GNJJJSAf));
                                } else {
                                    ArrayList arrayList6 = m4FSz2N1fE.GKq38MfC;
                                    SpeIa36AK.GKq38MfC(arrayList6, "<this>");
                                    ArrayList arrayList7 = new ArrayList(arrayList6.size());
                                    int size3 = arrayList6.size();
                                    int i3 = 0;
                                    while (i3 < size3) {
                                        Object obj3 = arrayList6.get(i3);
                                        i3++;
                                        arrayList7.add(w818mUF.CGCJaHsiIM((String) obj3));
                                        arrayList6 = arrayList6;
                                    }
                                    list = arrayList7;
                                }
                                String str5 = m4FSz2N1fE.VjuiSz15;
                                if (str5 != null) {
                                    if (str5.length() == 0) {
                                    }
                                }
                                str5 = str4;
                                if (!list2.contains(str5)) {
                                    list2.add(str5);
                                }
                                Object VjuiSz152 = w818mUF.VjuiSz15(str2, m4FSz2N1fE.gF9zmS4, str5, arrayList5, list);
                                arrayList.add(VjuiSz152);
                                map.put(str2, VjuiSz152);
                                HashMap hashMap = UHRdfFZU;
                                hashMap.put(m4FSz2N1fE.CGCJaHsiIM, m4FSz2N1fE);
                                hashMap.put(str2, m4FSz2N1fE);
                                arrayList2.add(str2);
                                str = str4;
                            }
                            gF9zmS4.put(rVOPG4v9f.UHRdfFZU, arrayList2);
                        }
                        str = "520 Pro FX";
                        rVOPG4v9f.GKq38MfC = "520 Pro FX";
                        if (!list2.contains(str)) {
                        }
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList32 = rVOPG4v9f.gF9zmS4;
                        size = arrayList32.size();
                        i = 0;
                        while (i < size) {
                        }
                        gF9zmS4.put(rVOPG4v9f.UHRdfFZU, arrayList22);
                    }
                } finally {
                }
            }
        }
    }

    public static final synchronized boolean VjuiSz15() {
        boolean z;
        synchronized (SuiteRegistrar.class) {
            if (GNJJJSAf != null && CGCJaHsiIM != null) {
                z = VjuiSz15 != null;
            }
        }
        return z;
    }

    public static final synchronized void onCatalogReady(ArrayList arrayList, Map map, List list) {
        synchronized (SuiteRegistrar.class) {
            try {
                GNJJJSAf = arrayList;
                CGCJaHsiIM = map;
                if (list == null || (list instanceof ArrayList)) {
                    if (list == null || (list instanceof btPX4QfKz)) {
                        list = null;
                    }
                    VjuiSz15 = list;
                } else {
                    ArrayList arrayList2 = new ArrayList(list);
                    VjuiSz15 = arrayList2;
                    w818mUF.GKq38MfC(arrayList2);
                }
                mkTB6dO.IIZXRTC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
