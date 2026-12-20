package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class oEHRlpc {
    public static boolean UgSSdblux;
    public static final WOEy44YKY ezDzCv6;
    public static final oEHRlpc f6rOkeW = new oEHRlpc();
    public static boolean l844Z;
    public static final IIKfq5vsI ul9uLJUM;
    public static final bW8tfPp whjgU;

    static {
        bW8tfPp l844Z2 = GLRender_Nah0nt.l844Z(iSrlW8ZYG.ADIKda);
        whjgU = l844Z2;
        ezDzCv6 = new WOEy44YKY(l844Z2);
        ul9uLJUM = new IIKfq5vsI();
    }

    public static boolean UgSSdblux() {
        return l844Z && !UgSSdblux;
    }

    public static Object ezDzCv6(Context context, ArrayList arrayList, ZoQjxgQI zoQjxgQI) {
        if (!UgSSdblux()) {
            return Boolean.FALSE;
        }
        bW8tfPp bw8tfpp = whjgU;
        bw8tfpp.getClass();
        bw8tfpp.AAWjF6fH(null, arrayList);
        String qLct9R1Ik = EffectDef_Vc02bE4.qLct9R1Ik(System.currentTimeMillis(), "Library", arrayList);
        NYQxJsd nYQxJsd = c3510L.f6rOkeW;
        return EffectDef_kpF3wsvz.K54fJgGL(Mw1GEbyG.QVd7WzeM, new Graphics_Xh2PCzxk(context, qLct9R1Ik, (Skjdi) null, 24), zoQjxgQI);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0089 A[Catch: all -> 0x00aa, TryCatch #1 {all -> 0x00aa, blocks: (B:25:0x006c, B:26:0x0083, B:28:0x0089, B:30:0x0098, B:32:0x00ad, B:35:0x00b1), top: B:24:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object HFMOOd6dn(Context context, String str, String str2, ZoQjxgQI zoQjxgQI) {
        NFdoOU nFdoOU;
        Object obj;
        int i;
        cHVQD chvqd;
        Context context2;
        String str3;
        String str4;
        int i2;
        Mutex mutex;
        Mutex mutex2;
        try {
            if (zoQjxgQI instanceof NFdoOU) {
                nFdoOU = (NFdoOU) zoQjxgQI;
                int i3 = nFdoOU.K9OlLG;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    nFdoOU.K9OlLG = i3 - Integer.MIN_VALUE;
                    obj = nFdoOU.LyrUgTu;
                    i = nFdoOU.K9OlLG;
                    chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        context2 = context;
                        nFdoOU.ADIKda = context2;
                        str3 = str;
                        nFdoOU.AAWjF6fH = str3;
                        str4 = str2;
                        nFdoOU.QVd7WzeM = str4;
                        IIKfq5vsI iIKfq5vsI = ul9uLJUM;
                        nFdoOU.ETXmI = iIKfq5vsI;
                        i2 = 0;
                        nFdoOU.yzolvGg = 0;
                        nFdoOU.K9OlLG = 1;
                        if (iIKfq5vsI.l844Z(nFdoOU) != chvqd) {
                            mutex = iIKfq5vsI;
                        }
                        return chvqd;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mutex2 = nFdoOU.ETXmI;
                        try {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            ((IIKfq5vsI) mutex2).pCMOplmOO(null);
                            return bool;
                        } catch (Throwable th) {
                            th = th;
                            ((IIKfq5vsI) mutex2).pCMOplmOO(null);
                            throw th;
                        }
                    }
                    int i4 = nFdoOU.yzolvGg;
                    mutex = nFdoOU.ETXmI;
                    str4 = nFdoOU.QVd7WzeM;
                    String str5 = nFdoOU.AAWjF6fH;
                    Context context3 = nFdoOU.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    context2 = context3;
                    i2 = i4;
                    str3 = str5;
                    Iterable<INj0gv> iterable = (Iterable) whjgU.getValue();
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(iterable, 10));
                    for (INj0gv iNj0gv : iterable) {
                        if (iNj0gv.f6rOkeW.equals(str3)) {
                            ArrayList arrayList2 = dVzkvP7Oj.f6rOkeW;
                            iNj0gv = INj0gv.f6rOkeW(iNj0gv, null, dVzkvP7Oj.f6rOkeW(str4, iNj0gv.whjgU), 0L, 1021);
                        }
                        arrayList.add(iNj0gv);
                    }
                    nFdoOU.ADIKda = null;
                    nFdoOU.AAWjF6fH = null;
                    nFdoOU.QVd7WzeM = null;
                    nFdoOU.ETXmI = mutex;
                    nFdoOU.yzolvGg = i2;
                    nFdoOU.K9OlLG = 2;
                    obj = ezDzCv6(context2, arrayList, nFdoOU);
                    if (obj != chvqd) {
                        mutex2 = mutex;
                        Boolean bool2 = (Boolean) obj;
                        bool2.getClass();
                        ((IIKfq5vsI) mutex2).pCMOplmOO(null);
                        return bool2;
                    }
                    return chvqd;
                }
            }
            Iterable<INj0gv> iterable2 = (Iterable) whjgU.getValue();
            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(iterable2, 10));
            while (r8.hasNext()) {
            }
            nFdoOU.ADIKda = null;
            nFdoOU.AAWjF6fH = null;
            nFdoOU.QVd7WzeM = null;
            nFdoOU.ETXmI = mutex;
            nFdoOU.yzolvGg = i2;
            nFdoOU.K9OlLG = 2;
            obj = ezDzCv6(context2, arrayList3, nFdoOU);
            if (obj != chvqd) {
            }
            return chvqd;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            ((IIKfq5vsI) mutex2).pCMOplmOO(null);
            throw th;
        }
        nFdoOU = new NFdoOU(this, zoQjxgQI);
        obj = nFdoOU.LyrUgTu;
        i = nFdoOU.K9OlLG;
        chvqd = cHVQD.ADIKda;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x005b, code lost:
    
        if (r11.l844Z(r0) == r4) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079 A[Catch: all -> 0x008e, TryCatch #0 {all -> 0x008e, blocks: (B:25:0x005e, B:26:0x0073, B:28:0x0079, B:31:0x008a, B:36:0x0093), top: B:24:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r13v3, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(Context context, INj0gv iNj0gv, ZoQjxgQI zoQjxgQI) {
        OYC6O oyc6o;
        int i;
        cHVQD chvqd;
        IIKfq5vsI iIKfq5vsI;
        int i2;
        Mutex mutex;
        Throwable th;
        Object ezDzCv62;
        try {
            if (zoQjxgQI instanceof OYC6O) {
                oyc6o = (OYC6O) zoQjxgQI;
                int i3 = oyc6o.wZgCypW;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    oyc6o.wZgCypW = i3 - Integer.MIN_VALUE;
                    Object obj = oyc6o.yzolvGg;
                    i = oyc6o.wZgCypW;
                    chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        oyc6o.ADIKda = context;
                        oyc6o.AAWjF6fH = iNj0gv;
                        iIKfq5vsI = ul9uLJUM;
                        oyc6o.QVd7WzeM = iIKfq5vsI;
                        i2 = 0;
                        oyc6o.ETXmI = 0;
                        oyc6o.wZgCypW = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex = oyc6o.QVd7WzeM;
                            try {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                Boolean bool = (Boolean) obj;
                                bool.getClass();
                                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                return bool;
                            } catch (Throwable th2) {
                                th = th2;
                                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                throw th;
                            }
                        }
                        int i4 = oyc6o.ETXmI;
                        ?? r13 = oyc6o.QVd7WzeM;
                        INj0gv iNj0gv2 = oyc6o.AAWjF6fH;
                        Context context2 = oyc6o.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        iIKfq5vsI = r13;
                        iNj0gv = iNj0gv2;
                        i2 = i4;
                        context = context2;
                    }
                    List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(iNj0gv);
                    Iterable iterable = (Iterable) whjgU.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : iterable) {
                        if (!((INj0gv) obj2).f6rOkeW.equals(iNj0gv.f6rOkeW)) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList, LjzdkTaiR);
                    oyc6o.ADIKda = null;
                    oyc6o.AAWjF6fH = null;
                    oyc6o.QVd7WzeM = iIKfq5vsI;
                    oyc6o.ETXmI = i2;
                    oyc6o.wZgCypW = 2;
                    ezDzCv62 = ezDzCv6(context, UwABhz, oyc6o);
                    if (ezDzCv62 != chvqd) {
                        mutex = iIKfq5vsI;
                        obj = ezDzCv62;
                        Boolean bool2 = (Boolean) obj;
                        bool2.getClass();
                        ((IIKfq5vsI) mutex).pCMOplmOO(null);
                        return bool2;
                    }
                    return chvqd;
                }
            }
            List LjzdkTaiR2 = Timeline_xc1.LjzdkTaiR(iNj0gv);
            Iterable iterable2 = (Iterable) whjgU.getValue();
            ArrayList arrayList2 = new ArrayList();
            while (r5.hasNext()) {
            }
            ArrayList UwABhz2 = BVWVeKmIb.UwABhz(arrayList2, LjzdkTaiR2);
            oyc6o.ADIKda = null;
            oyc6o.AAWjF6fH = null;
            oyc6o.QVd7WzeM = iIKfq5vsI;
            oyc6o.ETXmI = i2;
            oyc6o.wZgCypW = 2;
            ezDzCv62 = ezDzCv6(context, UwABhz2, oyc6o);
            if (ezDzCv62 != chvqd) {
            }
            return chvqd;
        } catch (Throwable th3) {
            mutex = iIKfq5vsI;
            th = th3;
            ((IIKfq5vsI) mutex).pCMOplmOO(null);
            throw th;
        }
        oyc6o = new OYC6O(this, zoQjxgQI);
        Object obj3 = oyc6o.yzolvGg;
        i = oyc6o.wZgCypW;
        chvqd = cHVQD.ADIKda;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d1 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:16:0x00cb, B:18:0x00d1, B:19:0x00d3, B:32:0x00a2, B:34:0x00a6, B:44:0x0079, B:46:0x0083), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:16:0x00cb, B:18:0x00d1, B:19:0x00d3, B:32:0x00a2, B:34:0x00a6, B:44:0x0079, B:46:0x0083), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083 A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:16:0x00cb, B:18:0x00d1, B:19:0x00d3, B:32:0x00a2, B:34:0x00a6, B:44:0x0079, B:46:0x0083), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v14, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r8v7, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l844Z(Context context, ZoQjxgQI zoQjxgQI) {
        wUppE wuppe;
        ?? r15;
        IIKfq5vsI iIKfq5vsI;
        int i;
        int i2;
        Context context2;
        int i3;
        IIKfq5vsI iIKfq5vsI2;
        List list;
        List list2;
        Object obj;
        IIKfq5vsI iIKfq5vsI3;
        Object obj2;
        try {
            if (zoQjxgQI instanceof wUppE) {
                wuppe = (wUppE) zoQjxgQI;
                int i4 = wuppe.K9OlLG;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    wuppe.K9OlLG = i4 - Integer.MIN_VALUE;
                    Object obj3 = wuppe.LyrUgTu;
                    r15 = wuppe.K9OlLG;
                    int i5 = 3;
                    int i6 = 2;
                    boolean Ads_z = false;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    Skjdi skjdi = null;
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (r15 != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj3);
                        if (l844Z) {
                            return rHta768t;
                        }
                        wuppe.ADIKda = context;
                        IIKfq5vsI iIKfq5vsI4 = ul9uLJUM;
                        wuppe.AAWjF6fH = iIKfq5vsI4;
                        wuppe.ETXmI = 0;
                        wuppe.K9OlLG = 1;
                        if (iIKfq5vsI4.l844Z(wuppe) != chvqd) {
                            iIKfq5vsI = iIKfq5vsI4;
                            i = 0;
                        }
                        return chvqd;
                    }
                    if (r15 != 1) {
                        if (r15 != 2) {
                            if (r15 != 3) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            list2 = wuppe.QVd7WzeM;
                            Object obj4 = wuppe.AAWjF6fH;
                            UI_s6jImW7A.rGxYDgGQl(obj3);
                            obj2 = obj4;
                            if (obj3 == null) {
                                Ads_z = true;
                                r15 = obj2;
                                UgSSdblux = Ads_z;
                                bW8tfPp bw8tfpp = whjgU;
                                if (list2 == null) {
                                    list2 = iSrlW8ZYG.ADIKda;
                                }
                                bw8tfpp.getClass();
                                bw8tfpp.AAWjF6fH(null, list2);
                                l844Z = true;
                                iIKfq5vsI3 = r15;
                                iIKfq5vsI3.pCMOplmOO(null);
                                return rHta768t;
                            }
                            list = list2;
                            obj = obj2;
                            list2 = list;
                            r15 = obj;
                            UgSSdblux = Ads_z;
                            bW8tfPp bw8tfpp2 = whjgU;
                            if (list2 == null) {
                            }
                            bw8tfpp2.getClass();
                            bw8tfpp2.AAWjF6fH(null, list2);
                            l844Z = true;
                            iIKfq5vsI3 = r15;
                            iIKfq5vsI3.pCMOplmOO(null);
                            return rHta768t;
                        }
                        i3 = wuppe.yzolvGg;
                        int i7 = wuppe.ETXmI;
                        ?? r8 = wuppe.AAWjF6fH;
                        context2 = wuppe.ADIKda;
                        try {
                            UI_s6jImW7A.rGxYDgGQl(obj3);
                            i2 = i7;
                            iIKfq5vsI2 = r8;
                            list = (List) obj3;
                            obj = iIKfq5vsI2;
                            if (list == null) {
                                NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                                Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                                tfBHJ tfbhj = new tfBHJ(context2, skjdi, i6);
                                wuppe.ADIKda = null;
                                wuppe.AAWjF6fH = iIKfq5vsI2;
                                wuppe.QVd7WzeM = list;
                                wuppe.ETXmI = i2;
                                wuppe.yzolvGg = i3;
                                wuppe.K9OlLG = 3;
                                Object K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, tfbhj, wuppe);
                                if (K54fJgGL != chvqd) {
                                    list2 = list;
                                    obj3 = K54fJgGL;
                                    obj2 = iIKfq5vsI2;
                                    if (obj3 == null) {
                                    }
                                }
                                return chvqd;
                            }
                            list2 = list;
                            r15 = obj;
                            UgSSdblux = Ads_z;
                            bW8tfPp bw8tfpp22 = whjgU;
                            if (list2 == null) {
                            }
                            bw8tfpp22.getClass();
                            bw8tfpp22.AAWjF6fH(null, list2);
                            l844Z = true;
                            iIKfq5vsI3 = r15;
                            iIKfq5vsI3.pCMOplmOO(null);
                            return rHta768t;
                        } catch (Throwable th) {
                            th = th;
                            r15 = r8;
                            ((IIKfq5vsI) r15).pCMOplmOO(null);
                            throw th;
                        }
                    }
                    int Ads_i8 = wuppe.ETXmI;
                    ?? r152 = wuppe.AAWjF6fH;
                    Context context3 = wuppe.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj3);
                    i = Ads_i8;
                    context = context3;
                    iIKfq5vsI = r152;
                    iIKfq5vsI3 = iIKfq5vsI;
                    if (!l844Z) {
                        NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                        Mw1GEbyG mw1GEbyG2 = Mw1GEbyG.QVd7WzeM;
                        tfBHJ tfbhj2 = new tfBHJ(context, skjdi, i5);
                        wuppe.ADIKda = context;
                        wuppe.AAWjF6fH = iIKfq5vsI;
                        wuppe.ETXmI = i;
                        wuppe.yzolvGg = 0;
                        wuppe.K9OlLG = 2;
                        Object K54fJgGL2 = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG2, tfbhj2, wuppe);
                        if (K54fJgGL2 == chvqd) {
                            return chvqd;
                        }
                        i2 = i;
                        obj3 = K54fJgGL2;
                        context2 = context;
                        i3 = 0;
                        iIKfq5vsI2 = iIKfq5vsI;
                        list = (List) obj3;
                        obj = iIKfq5vsI2;
                        if (list == null) {
                        }
                        list2 = list;
                        r15 = obj;
                        UgSSdblux = Ads_z;
                        bW8tfPp bw8tfpp222 = whjgU;
                        if (list2 == null) {
                        }
                        bw8tfpp222.getClass();
                        bw8tfpp222.AAWjF6fH(null, list2);
                        l844Z = true;
                        iIKfq5vsI3 = r15;
                    }
                    iIKfq5vsI3.pCMOplmOO(null);
                    return rHta768t;
                }
            }
            if (r15 != 0) {
            }
            iIKfq5vsI3 = iIKfq5vsI;
            if (!l844Z) {
            }
            iIKfq5vsI3.pCMOplmOO(null);
            return rHta768t;
        } catch (Throwable th2) {
            th = th2;
        }
        wuppe = new wUppE(this, zoQjxgQI);
        Object obj32 = wuppe.LyrUgTu;
        r15 = wuppe.K9OlLG;
        int UI_i52 = 3;
        int i62 = 2;
        boolean z2 = false;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        Skjdi skjdi2 = null;
        cHVQD chvqd2 = cHVQD.ADIKda;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x005b, code lost:
    
        if (r10.l844Z(r0) == r4) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:25:0x005e, B:26:0x0075, B:28:0x007b, B:32:0x008c, B:35:0x0095), top: B:24:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r12v2, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object pCMOplmOO(Context context, INj0gv iNj0gv, ZoQjxgQI zoQjxgQI) {
        TfIoqMjA tfIoqMjA;
        int i;
        cHVQD chvqd;
        IIKfq5vsI iIKfq5vsI;
        int i2;
        Mutex mutex;
        Throwable th;
        Object ezDzCv62;
        try {
            if (zoQjxgQI instanceof TfIoqMjA) {
                tfIoqMjA = (TfIoqMjA) zoQjxgQI;
                int i3 = tfIoqMjA.wZgCypW;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    tfIoqMjA.wZgCypW = i3 - Integer.MIN_VALUE;
                    Object obj = tfIoqMjA.yzolvGg;
                    i = tfIoqMjA.wZgCypW;
                    chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        tfIoqMjA.ADIKda = context;
                        tfIoqMjA.AAWjF6fH = iNj0gv;
                        iIKfq5vsI = ul9uLJUM;
                        tfIoqMjA.QVd7WzeM = iIKfq5vsI;
                        i2 = 0;
                        tfIoqMjA.ETXmI = 0;
                        tfIoqMjA.wZgCypW = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex = tfIoqMjA.QVd7WzeM;
                            try {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                Boolean bool = (Boolean) obj;
                                bool.getClass();
                                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                return bool;
                            } catch (Throwable th2) {
                                th = th2;
                                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                throw th;
                            }
                        }
                        int i4 = tfIoqMjA.ETXmI;
                        ?? r12 = tfIoqMjA.QVd7WzeM;
                        INj0gv iNj0gv2 = tfIoqMjA.AAWjF6fH;
                        Context context2 = tfIoqMjA.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        iIKfq5vsI = r12;
                        iNj0gv = iNj0gv2;
                        i2 = i4;
                        context = context2;
                    }
                    Iterable<INj0gv> iterable = (Iterable) whjgU.getValue();
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(iterable, 10));
                    for (INj0gv iNj0gv3 : iterable) {
                        if (iNj0gv3.f6rOkeW.equals(iNj0gv.f6rOkeW)) {
                            iNj0gv3 = iNj0gv;
                        }
                        arrayList.add(iNj0gv3);
                    }
                    tfIoqMjA.ADIKda = null;
                    tfIoqMjA.AAWjF6fH = null;
                    tfIoqMjA.QVd7WzeM = iIKfq5vsI;
                    tfIoqMjA.ETXmI = i2;
                    tfIoqMjA.wZgCypW = 2;
                    ezDzCv62 = ezDzCv6(context, arrayList, tfIoqMjA);
                    if (ezDzCv62 != chvqd) {
                        mutex = iIKfq5vsI;
                        obj = ezDzCv62;
                        Boolean bool2 = (Boolean) obj;
                        bool2.getClass();
                        ((IIKfq5vsI) mutex).pCMOplmOO(null);
                        return bool2;
                    }
                    return chvqd;
                }
            }
            Iterable<INj0gv> iterable2 = (Iterable) whjgU.getValue();
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(iterable2, 10));
            while (r2.hasNext()) {
            }
            tfIoqMjA.ADIKda = null;
            tfIoqMjA.AAWjF6fH = null;
            tfIoqMjA.QVd7WzeM = iIKfq5vsI;
            tfIoqMjA.ETXmI = i2;
            tfIoqMjA.wZgCypW = 2;
            ezDzCv62 = ezDzCv6(context, arrayList2, tfIoqMjA);
            if (ezDzCv62 != chvqd) {
            }
            return chvqd;
        } catch (Throwable th3) {
            mutex = iIKfq5vsI;
            th = th3;
            ((IIKfq5vsI) mutex).pCMOplmOO(null);
            throw th;
        }
        tfIoqMjA = new TfIoqMjA(this, zoQjxgQI);
        Object obj2 = tfIoqMjA.yzolvGg;
        i = tfIoqMjA.wZgCypW;
        chvqd = cHVQD.ADIKda;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x005b, code lost:
    
        if (r9.l844Z(r0) == r4) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075 A[Catch: all -> 0x0088, TryCatch #0 {all -> 0x0088, blocks: (B:25:0x005e, B:26:0x006f, B:28:0x0075, B:31:0x0084, B:36:0x008d), top: B:24:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r11v2, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM(Context context, String str, ZoQjxgQI zoQjxgQI) {
        DSKlb dSKlb;
        int i;
        cHVQD chvqd;
        IIKfq5vsI iIKfq5vsI;
        int i2;
        Mutex mutex;
        Throwable th;
        Object ezDzCv62;
        try {
            if (zoQjxgQI instanceof DSKlb) {
                dSKlb = (DSKlb) zoQjxgQI;
                int i3 = dSKlb.wZgCypW;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    dSKlb.wZgCypW = i3 - Integer.MIN_VALUE;
                    Object obj = dSKlb.yzolvGg;
                    i = dSKlb.wZgCypW;
                    chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        dSKlb.ADIKda = context;
                        dSKlb.AAWjF6fH = str;
                        iIKfq5vsI = ul9uLJUM;
                        dSKlb.QVd7WzeM = iIKfq5vsI;
                        i2 = 0;
                        dSKlb.ETXmI = 0;
                        dSKlb.wZgCypW = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex = dSKlb.QVd7WzeM;
                            try {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                Boolean bool = (Boolean) obj;
                                bool.getClass();
                                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                return bool;
                            } catch (Throwable th2) {
                                th = th2;
                                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                throw th;
                            }
                        }
                        int i4 = dSKlb.ETXmI;
                        ?? r11 = dSKlb.QVd7WzeM;
                        String str2 = dSKlb.AAWjF6fH;
                        Context context2 = dSKlb.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        iIKfq5vsI = r11;
                        str = str2;
                        i2 = i4;
                        context = context2;
                    }
                    Iterable iterable = (Iterable) whjgU.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : iterable) {
                        if (!((INj0gv) obj2).f6rOkeW.equals(str)) {
                            arrayList.add(obj2);
                        }
                    }
                    dSKlb.ADIKda = null;
                    dSKlb.AAWjF6fH = null;
                    dSKlb.QVd7WzeM = iIKfq5vsI;
                    dSKlb.ETXmI = i2;
                    dSKlb.wZgCypW = 2;
                    ezDzCv62 = ezDzCv6(context, arrayList, dSKlb);
                    if (ezDzCv62 != chvqd) {
                        mutex = iIKfq5vsI;
                        obj = ezDzCv62;
                        Boolean bool2 = (Boolean) obj;
                        bool2.getClass();
                        ((IIKfq5vsI) mutex).pCMOplmOO(null);
                        return bool2;
                    }
                    return chvqd;
                }
            }
            Iterable iterable2 = (Iterable) whjgU.getValue();
            ArrayList arrayList2 = new ArrayList();
            while (r2.hasNext()) {
            }
            dSKlb.ADIKda = null;
            dSKlb.AAWjF6fH = null;
            dSKlb.QVd7WzeM = iIKfq5vsI;
            dSKlb.ETXmI = i2;
            dSKlb.wZgCypW = 2;
            ezDzCv62 = ezDzCv6(context, arrayList2, dSKlb);
            if (ezDzCv62 != chvqd) {
            }
            return chvqd;
        } catch (Throwable th3) {
            mutex = iIKfq5vsI;
            th = th3;
            ((IIKfq5vsI) mutex).pCMOplmOO(null);
            throw th;
        }
        dSKlb = new DSKlb(this, zoQjxgQI);
        Object obj3 = dSKlb.yzolvGg;
        i = dSKlb.wZgCypW;
        chvqd = cHVQD.ADIKda;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0150 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:12:0x0032, B:13:0x0148, B:15:0x0150, B:16:0x0156), top: B:11:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086 A[Catch: all -> 0x009b, LOOP:0: B:30:0x0080->B:32:0x0086, LOOP_END, TryCatch #1 {all -> 0x009b, blocks: (B:29:0x006d, B:30:0x0080, B:32:0x0086, B:34:0x009f, B:36:0x00b1, B:40:0x00f8, B:42:0x00da, B:44:0x00ef, B:46:0x00f4, B:49:0x0124), top: B:28:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1 A[Catch: all -> 0x009b, TryCatch #1 {all -> 0x009b, blocks: (B:29:0x006d, B:30:0x0080, B:32:0x0086, B:34:0x009f, B:36:0x00b1, B:40:0x00f8, B:42:0x00da, B:44:0x00ef, B:46:0x00f4, B:49:0x0124), top: B:28:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object whjgU(Context context, ArrayList arrayList, ZoQjxgQI zoQjxgQI) {
        WwAWi wwAWi;
        Object obj;
        int i;
        cHVQD chvqd;
        Context context2;
        ArrayList arrayList2;
        Mutex mutex;
        int i2;
        Mutex mutex2;
        Iterator it;
        int size;
        int i3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        bW8tfPp bw8tfpp = whjgU;
        try {
            if (zoQjxgQI instanceof WwAWi) {
                wwAWi = (WwAWi) zoQjxgQI;
                int i4 = wwAWi.K9OlLG;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    wwAWi.K9OlLG = i4 - Integer.MIN_VALUE;
                    obj = wwAWi.LyrUgTu;
                    i = wwAWi.K9OlLG;
                    chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        context2 = context;
                        wwAWi.ADIKda = context2;
                        arrayList2 = arrayList;
                        wwAWi.AAWjF6fH = arrayList2;
                        IIKfq5vsI iIKfq5vsI = ul9uLJUM;
                        wwAWi.QVd7WzeM = iIKfq5vsI;
                        wwAWi.yzolvGg = 0;
                        wwAWi.K9OlLG = 1;
                        if (iIKfq5vsI.l844Z(wwAWi) != chvqd) {
                            mutex = iIKfq5vsI;
                            i2 = 0;
                        }
                        return chvqd;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        arrayList3 = wwAWi.ETXmI;
                        mutex2 = wwAWi.QVd7WzeM;
                        try {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            Integer num = new Integer(!((Boolean) obj).booleanValue() ? arrayList3.size() : 0);
                            ((IIKfq5vsI) mutex2).pCMOplmOO(null);
                            return num;
                        } catch (Throwable th) {
                            th = th;
                            ((IIKfq5vsI) mutex2).pCMOplmOO(null);
                            throw th;
                        }
                    }
                    int i5 = wwAWi.yzolvGg;
                    mutex = wwAWi.QVd7WzeM;
                    ArrayList arrayList6 = wwAWi.AAWjF6fH;
                    Context context3 = wwAWi.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    i2 = i5;
                    arrayList2 = arrayList6;
                    context2 = context3;
                    long currentTimeMillis = System.currentTimeMillis();
                    Iterable iterable = (Iterable) bw8tfpp.getValue();
                    HashSet hashSet = new HashSet();
                    it = iterable.iterator();
                    while (it.hasNext()) {
                        String lowerCase = ((INj0gv) it.next()).whjgU.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        hashSet.add(lowerCase);
                    }
                    ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                    size = arrayList2.size();
                    i3 = 0;
                    while (i3 < size) {
                        int i6 = i3 + 1;
                        INj0gv iNj0gv = (INj0gv) arrayList2.get(i3);
                        String str = iNj0gv.whjgU;
                        bW8tfPp bw8tfpp2 = bw8tfpp;
                        String lowerCase2 = str.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        if (hashSet.contains(lowerCase2)) {
                            arrayList4 = arrayList2;
                            int i7 = 2;
                            while (true) {
                                arrayList5 = arrayList7;
                                String lowerCase3 = x81uH1X.QVd7WzeM(str, " (", i7, ")").toLowerCase(Locale.ROOT);
                                lowerCase3.getClass();
                                if (!hashSet.contains(lowerCase3)) {
                                    break;
                                }
                                i7++;
                                arrayList7 = arrayList5;
                            }
                            str = x81uH1X.QVd7WzeM(str, " (", i7, ")");
                        } else {
                            arrayList4 = arrayList2;
                            arrayList5 = arrayList7;
                        }
                        String lowerCase4 = str.toLowerCase(Locale.ROOT);
                        lowerCase4.getClass();
                        hashSet.add(lowerCase4);
                        ArrayList arrayList8 = arrayList5;
                        arrayList8.add(INj0gv.f6rOkeW(iNj0gv, EffectDef_yk.UhKhm3qDn(), str, currentTimeMillis, 956));
                        hashSet = hashSet;
                        arrayList7 = arrayList8;
                        size = size;
                        i3 = i6;
                        bw8tfpp = bw8tfpp2;
                        arrayList2 = arrayList4;
                    }
                    ArrayList arrayList9 = arrayList7;
                    ArrayList UwABhz = BVWVeKmIb.UwABhz((Iterable) bw8tfpp.getValue(), arrayList9);
                    wwAWi.ADIKda = null;
                    wwAWi.AAWjF6fH = null;
                    wwAWi.QVd7WzeM = mutex;
                    wwAWi.ETXmI = arrayList9;
                    wwAWi.yzolvGg = i2;
                    wwAWi.K9OlLG = 2;
                    obj = ezDzCv6(context2, UwABhz, wwAWi);
                    if (obj != chvqd) {
                        arrayList3 = arrayList9;
                        mutex2 = mutex;
                        Integer num2 = new Integer(!((Boolean) obj).booleanValue() ? arrayList3.size() : 0);
                        ((IIKfq5vsI) mutex2).pCMOplmOO(null);
                        return num2;
                    }
                    return chvqd;
                }
            }
            long currentTimeMillis2 = System.currentTimeMillis();
            Iterable iterable2 = (Iterable) bw8tfpp.getValue();
            HashSet hashSet2 = new HashSet();
            it = iterable2.iterator();
            while (it.hasNext()) {
            }
            ArrayList arrayList72 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
            size = arrayList2.size();
            i3 = 0;
            while (i3 < size) {
            }
            ArrayList arrayList92 = arrayList72;
            ArrayList UwABhz2 = BVWVeKmIb.UwABhz((Iterable) bw8tfpp.getValue(), arrayList92);
            wwAWi.ADIKda = null;
            wwAWi.AAWjF6fH = null;
            wwAWi.QVd7WzeM = mutex;
            wwAWi.ETXmI = arrayList92;
            wwAWi.yzolvGg = i2;
            wwAWi.K9OlLG = 2;
            obj = ezDzCv6(context2, UwABhz2, wwAWi);
            if (obj != chvqd) {
            }
            return chvqd;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            ((IIKfq5vsI) mutex2).pCMOplmOO(null);
            throw th;
        }
        wwAWi = new WwAWi(this, zoQjxgQI);
        obj = wwAWi.LyrUgTu;
        i = wwAWi.K9OlLG;
        chvqd = cHVQD.ADIKda;
        if (i != 0) {
        }
    }
}
