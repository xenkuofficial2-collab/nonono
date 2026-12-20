package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes2.dex */
public final class pv0 {
    public final y80 AAWjF6fH;
    public final GyiDYV3 ADIKda;
    public wu0 HFMOOd6dn;
    public boolean UgSSdblux;
    public final IIKfq5vsI ezDzCv6;
    public final AW1fgN f6rOkeW;
    public final IIKfq5vsI l844Z;
    public boolean pCMOplmOO;
    public final IIKfq5vsI ul9uLJUM;
    public final z30 whjgU;

    public pv0(GyiDYV3 gyiDYV3, yc0 yc0Var, y80 y80Var, to toVar) {
        gyiDYV3.getClass();
        y80Var.getClass();
        this.AAWjF6fH = y80Var;
        this.f6rOkeW = EffectDef_VVuLd.whjgU(new ypHWXh((ExecutorService) yc0Var.AAWjF6fH));
        this.whjgU = new z30();
        this.ezDzCv6 = new IIKfq5vsI();
        this.ul9uLJUM = new IIKfq5vsI();
        this.l844Z = new IIKfq5vsI();
        this.ADIKda = gyiDYV3;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050 A[Catch: all -> 0x0066, TRY_LEAVE, TryCatch #0 {all -> 0x0066, blocks: (B:11:0x004c, B:13:0x0050, B:17:0x0060, B:18:0x0065), top: B:10:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060 A[Catch: all -> 0x0066, TRY_ENTER, TryCatch #0 {all -> 0x0066, blocks: (B:11:0x004c, B:13:0x0050, B:17:0x0060, B:18:0x0065), top: B:10:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object AAWjF6fH(pv0 pv0Var, ZoQjxgQI zoQjxgQI) {
        kv0 kv0Var;
        int i;
        IIKfq5vsI iIKfq5vsI;
        long j;
        wu0 wu0Var;
        pv0Var.getClass();
        try {
            if (zoQjxgQI instanceof kv0) {
                kv0Var = (kv0) zoQjxgQI;
                int i2 = kv0Var.yzolvGg;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    kv0Var.yzolvGg = i2 - Integer.MIN_VALUE;
                    Object obj = kv0Var.QVd7WzeM;
                    i = kv0Var.yzolvGg;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        IIKfq5vsI iIKfq5vsI2 = pv0Var.ezDzCv6;
                        long currentTimeMillis = System.currentTimeMillis();
                        kv0Var.AAWjF6fH = iIKfq5vsI2;
                        kv0Var.ADIKda = currentTimeMillis;
                        kv0Var.yzolvGg = 1;
                        Object l844Z = iIKfq5vsI2.l844Z(kv0Var);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (l844Z == chvqd) {
                            return chvqd;
                        }
                        iIKfq5vsI = iIKfq5vsI2;
                        j = currentTimeMillis;
                    } else {
                        if (i != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j = kv0Var.ADIKda;
                        iIKfq5vsI = kv0Var.AAWjF6fH;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    wu0Var = pv0Var.HFMOOd6dn;
                    if (wu0Var != null) {
                        EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                        throw null;
                    }
                    wu0Var.whjgU();
                    ((xu0) wu0Var.AAWjF6fH).efpUr(j);
                    iIKfq5vsI.pCMOplmOO(null);
                    return RHta768t.f6rOkeW;
                }
            }
            wu0Var = pv0Var.HFMOOd6dn;
            if (wu0Var != null) {
            }
        } catch (Throwable th) {
            iIKfq5vsI.pCMOplmOO(null);
            throw th;
        }
        kv0Var = new kv0(pv0Var, zoQjxgQI);
        Object obj2 = kv0Var.QVd7WzeM;
        i = kv0Var.yzolvGg;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ff A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d A[Catch: all -> 0x0100, TRY_ENTER, TryCatch #0 {all -> 0x0100, blocks: (B:27:0x0087, B:30:0x008d, B:32:0x009b, B:34:0x00b2, B:36:0x00c0, B:38:0x00ce, B:42:0x0102, B:43:0x0105, B:44:0x0106, B:45:0x0109, B:46:0x010a, B:47:0x010d, B:48:0x010e, B:49:0x0111, B:50:0x0112, B:51:0x0115), top: B:26:0x0087 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0112 A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:27:0x0087, B:30:0x008d, B:32:0x009b, B:34:0x00b2, B:36:0x00c0, B:38:0x00ce, B:42:0x0102, B:43:0x0105, B:44:0x0106, B:45:0x0109, B:46:0x010a, B:47:0x010d, B:48:0x010e, B:49:0x0111, B:50:0x0112, B:51:0x0115), top: B:26:0x0087 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0068 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object ADIKda(pv0 pv0Var, ZoQjxgQI zoQjxgQI) {
        nv0 nv0Var;
        int i;
        Mutex mutex;
        long j;
        Object obj;
        wu0 wu0Var;
        xu0 xu0Var;
        IIKfq5vsI iIKfq5vsI = pv0Var.ezDzCv6;
        try {
            if (zoQjxgQI instanceof nv0) {
                nv0Var = (nv0) zoQjxgQI;
                int i2 = nv0Var.yzolvGg;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    nv0Var.yzolvGg = i2 - Integer.MIN_VALUE;
                    Object obj2 = nv0Var.QVd7WzeM;
                    i = nv0Var.yzolvGg;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    Object obj3 = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                        nv0Var.ADIKda = iIKfq5vsI;
                        nv0Var.yzolvGg = 1;
                        if (iIKfq5vsI.l844Z(nv0Var) != obj3) {
                            mutex = iIKfq5vsI;
                        }
                    }
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    UI_s6jImW7A.rGxYDgGQl(obj2);
                                    return obj2;
                                }
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            xu0Var = (xu0) nv0Var.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj2);
                            if (pv0Var.AAWjF6fH.f6rOkeW(xu0Var)) {
                                return rHta768t;
                            }
                            String YjE2wtb2 = xu0Var.YjE2wtb2();
                            YjE2wtb2.getClass();
                            nv0Var.ADIKda = null;
                            nv0Var.yzolvGg = 4;
                            Object QVd7WzeM = pv0Var.QVd7WzeM(YjE2wtb2, nv0Var);
                            return QVd7WzeM == obj3 ? obj3 : QVd7WzeM;
                        }
                        j = nv0Var.AAWjF6fH;
                        Object obj4 = (Mutex) nv0Var.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                        obj = obj4;
                        try {
                            wu0Var = pv0Var.HFMOOd6dn;
                            if (wu0Var != null) {
                                EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                throw null;
                            }
                            long Nz1TwXGk = j - ((xu0) wu0Var.AAWjF6fH).Nz1TwXGk();
                            wu0 wu0Var2 = pv0Var.HFMOOd6dn;
                            if (wu0Var2 == null) {
                                EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                throw null;
                            }
                            long j8bBm6Bc = Nz1TwXGk - ((xu0) wu0Var2.AAWjF6fH).j8bBm6Bc();
                            wu0Var.whjgU();
                            ((xu0) wu0Var.AAWjF6fH).w1oFEcp8(j8bBm6Bc);
                            wu0 wu0Var3 = pv0Var.HFMOOd6dn;
                            if (wu0Var3 == null) {
                                EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                throw null;
                            }
                            wu0Var3.whjgU();
                            ((xu0) wu0Var3.AAWjF6fH).Je7HgT(j);
                            wu0 wu0Var4 = pv0Var.HFMOOd6dn;
                            if (wu0Var4 == null) {
                                EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                throw null;
                            }
                            wu0Var4.whjgU();
                            ((xu0) wu0Var4.AAWjF6fH).EdgpIq();
                            wu0 wu0Var5 = pv0Var.HFMOOd6dn;
                            if (wu0Var5 == null) {
                                EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                throw null;
                            }
                            xu0 xu0Var2 = (xu0) wu0Var5.ezDzCv6();
                            ((IIKfq5vsI) obj).pCMOplmOO(null);
                            nv0Var.ADIKda = xu0Var2;
                            nv0Var.yzolvGg = 3;
                            if (pv0Var.ezDzCv6(nv0Var) != obj3) {
                                xu0Var = xu0Var2;
                                if (pv0Var.AAWjF6fH.f6rOkeW(xu0Var)) {
                                }
                            }
                        } finally {
                        }
                    }
                    mutex = (Mutex) nv0Var.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj2);
                    if (pv0Var.UgSSdblux) {
                        return rHta768t;
                    }
                    pv0Var.UgSSdblux = false;
                    ((IIKfq5vsI) mutex).pCMOplmOO(null);
                    long currentTimeMillis = System.currentTimeMillis();
                    nv0Var.ADIKda = iIKfq5vsI;
                    nv0Var.AAWjF6fH = currentTimeMillis;
                    nv0Var.yzolvGg = 2;
                    if (iIKfq5vsI.l844Z(nv0Var) != obj3) {
                        j = currentTimeMillis;
                        obj = iIKfq5vsI;
                        wu0Var = pv0Var.HFMOOd6dn;
                        if (wu0Var != null) {
                        }
                    }
                }
            }
            if (pv0Var.UgSSdblux) {
            }
        } finally {
        }
        nv0Var = new nv0(pv0Var, zoQjxgQI);
        Object obj22 = nv0Var.QVd7WzeM;
        i = nv0Var.yzolvGg;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        Object obj32 = cHVQD.ADIKda;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x004d, code lost:
    
        if (r1.l844Z(r0) != UI_r6) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0077 A[Catch: all -> 0x00d3, TRY_ENTER, TryCatch #1 {all -> 0x00d3, blocks: (B:12:0x0071, B:15:0x0077, B:17:0x0081, B:19:0x0085, B:21:0x00a7, B:23:0x00b7, B:25:0x00bb, B:26:0x00cf, B:27:0x00d2, B:29:0x00d6, B:30:0x00d9, B:31:0x00da, B:32:0x00dd, B:33:0x00de, B:35:0x00e2, B:37:0x00ec, B:39:0x00f0, B:41:0x0112, B:42:0x0126, B:43:0x0129, B:44:0x012a, B:45:0x012d, B:46:0x012e, B:48:0x0132, B:51:0x0140, B:52:0x0143, B:53:0x0144, B:54:0x0147, B:55:0x0148, B:56:0x014b), top: B:11:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0148 A[Catch: all -> 0x00d3, TryCatch #1 {all -> 0x00d3, blocks: (B:12:0x0071, B:15:0x0077, B:17:0x0081, B:19:0x0085, B:21:0x00a7, B:23:0x00b7, B:25:0x00bb, B:26:0x00cf, B:27:0x00d2, B:29:0x00d6, B:30:0x00d9, B:31:0x00da, B:32:0x00dd, B:33:0x00de, B:35:0x00e2, B:37:0x00ec, B:39:0x00f0, B:41:0x0112, B:42:0x0126, B:43:0x0129, B:44:0x012a, B:45:0x012d, B:46:0x012e, B:48:0x0132, B:51:0x0140, B:52:0x0143, B:53:0x0144, B:54:0x0147, B:55:0x0148, B:56:0x014b), top: B:11:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0053 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object HFMOOd6dn(pv0 pv0Var, ZoQjxgQI zoQjxgQI) {
        ov0 ov0Var;
        int i;
        IIKfq5vsI iIKfq5vsI;
        IIKfq5vsI iIKfq5vsI2;
        long j;
        wu0 wu0Var;
        pv0Var.getClass();
        try {
            if (zoQjxgQI instanceof ov0) {
                ov0Var = (ov0) zoQjxgQI;
                int i2 = ov0Var.yzolvGg;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    ov0Var.yzolvGg = i2 - Integer.MIN_VALUE;
                    Object obj = ov0Var.QVd7WzeM;
                    i = ov0Var.yzolvGg;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        iIKfq5vsI = pv0Var.ul9uLJUM;
                        ov0Var.ADIKda = iIKfq5vsI;
                        ov0Var.yzolvGg = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            j = ov0Var.AAWjF6fH;
                            iIKfq5vsI2 = ov0Var.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            try {
                                wu0Var = pv0Var.HFMOOd6dn;
                                if (wu0Var != null) {
                                    EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                    throw null;
                                }
                                if (((xu0) wu0Var.AAWjF6fH).vnhhF08tq() > 0) {
                                    wu0 wu0Var2 = pv0Var.HFMOOd6dn;
                                    if (wu0Var2 == null) {
                                        EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                        throw null;
                                    }
                                    List unmodifiableList = Collections.unmodifiableList(((xu0) wu0Var2.AAWjF6fH).nxY6Wnl());
                                    unmodifiableList.getClass();
                                    Object Kw4VCW3 = BVWVeKmIb.Kw4VCW3(unmodifiableList);
                                    Kw4VCW3.getClass();
                                    long longValue = j - ((Number) Kw4VCW3).longValue();
                                    wu0 wu0Var3 = pv0Var.HFMOOd6dn;
                                    if (wu0Var3 == null) {
                                        EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                        throw null;
                                    }
                                    wu0Var3.whjgU();
                                    ((xu0) wu0Var3.AAWjF6fH).wG8XtF();
                                    if (longValue < 5000) {
                                        wu0 wu0Var4 = pv0Var.HFMOOd6dn;
                                        if (wu0Var4 == null) {
                                            EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                            throw null;
                                        }
                                        int JDp16 = ((xu0) wu0Var4.AAWjF6fH).JDp16() + 1;
                                        wu0Var4.whjgU();
                                        ((xu0) wu0Var4.AAWjF6fH).UhKhm3qDn(JDp16);
                                    }
                                }
                                wu0 wu0Var5 = pv0Var.HFMOOd6dn;
                                if (wu0Var5 == null) {
                                    EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                    throw null;
                                }
                                if (((xu0) wu0Var5.AAWjF6fH).HyZdy() > 0) {
                                    wu0 wu0Var6 = pv0Var.HFMOOd6dn;
                                    if (wu0Var6 == null) {
                                        EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                        throw null;
                                    }
                                    List unmodifiableList2 = Collections.unmodifiableList(((xu0) wu0Var6.AAWjF6fH).jFnKp());
                                    unmodifiableList2.getClass();
                                    Object Kw4VCW32 = BVWVeKmIb.Kw4VCW3(unmodifiableList2);
                                    Kw4VCW32.getClass();
                                    long longValue2 = j - ((Number) Kw4VCW32).longValue();
                                    wu0 wu0Var7 = pv0Var.HFMOOd6dn;
                                    if (wu0Var7 == null) {
                                        EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                        throw null;
                                    }
                                    long j8bBm6Bc = ((xu0) wu0Var7.AAWjF6fH).j8bBm6Bc() + longValue2;
                                    wu0Var7.whjgU();
                                    ((xu0) wu0Var7.AAWjF6fH).A05T2PMh(j8bBm6Bc);
                                }
                                wu0 wu0Var8 = pv0Var.HFMOOd6dn;
                                if (wu0Var8 == null) {
                                    EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                    throw null;
                                }
                                wu0Var8.whjgU();
                                ((xu0) wu0Var8.AAWjF6fH).nccOKIk2y(j);
                                return rHta768t;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        iIKfq5vsI = ov0Var.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    if (pv0Var.pCMOplmOO) {
                        return rHta768t;
                    }
                    pv0Var.pCMOplmOO = false;
                    iIKfq5vsI.pCMOplmOO(null);
                    IIKfq5vsI iIKfq5vsI3 = pv0Var.ezDzCv6;
                    long currentTimeMillis = System.currentTimeMillis();
                    ov0Var.ADIKda = iIKfq5vsI3;
                    ov0Var.AAWjF6fH = currentTimeMillis;
                    ov0Var.yzolvGg = 2;
                    if (iIKfq5vsI3.l844Z(ov0Var) != chvqd) {
                        iIKfq5vsI2 = iIKfq5vsI3;
                        j = currentTimeMillis;
                        wu0Var = pv0Var.HFMOOd6dn;
                        if (wu0Var != null) {
                        }
                    }
                    return chvqd;
                }
            }
            if (pv0Var.pCMOplmOO) {
            }
        } finally {
            iIKfq5vsI.pCMOplmOO(null);
        }
        ov0Var = new ov0(pv0Var, zoQjxgQI);
        Object obj2 = ov0Var.QVd7WzeM;
        i = ov0Var.yzolvGg;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0098, code lost:
    
        if (r10.whjgU(r4, r0) == r7) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0059, code lost:
    
        if (r1.l844Z(r0) != r7) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083 A[Catch: all -> 0x00ab, TRY_LEAVE, TryCatch #1 {all -> 0x00ab, blocks: (B:24:0x007f, B:26:0x0083, B:29:0x00a5, B:30:0x00aa), top: B:23:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5 A[Catch: all -> 0x00ab, TRY_ENTER, TryCatch #1 {all -> 0x00ab, blocks: (B:24:0x007f, B:26:0x0083, B:29:0x00a5, B:30:0x00aa), top: B:23:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005f A[Catch: all -> 0x0065, TRY_LEAVE, TryCatch #0 {all -> 0x0065, blocks: (B:36:0x005b, B:38:0x005f, B:41:0x0067), top: B:35:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0067 A[Catch: all -> 0x0065, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0065, blocks: (B:36:0x005b, B:38:0x005f, B:41:0x0067), top: B:35:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object UgSSdblux(pv0 pv0Var, ZoQjxgQI zoQjxgQI) {
        hv0 hv0Var;
        int i;
        IIKfq5vsI iIKfq5vsI;
        IIKfq5vsI iIKfq5vsI2;
        long j;
        wu0 wu0Var;
        pv0Var.getClass();
        try {
            if (zoQjxgQI instanceof hv0) {
                hv0Var = (hv0) zoQjxgQI;
                int i2 = hv0Var.yzolvGg;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    hv0Var.yzolvGg = i2 - Integer.MIN_VALUE;
                    Object obj = hv0Var.QVd7WzeM;
                    i = hv0Var.yzolvGg;
                    Object obj2 = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        iIKfq5vsI = pv0Var.ul9uLJUM;
                        hv0Var.ADIKda = iIKfq5vsI;
                        hv0Var.yzolvGg = 1;
                    } else if (i == 1) {
                        iIKfq5vsI = hv0Var.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    } else {
                        if (i != 2) {
                            if (i == 3) {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                hv0Var.yzolvGg = 4;
                                Object ezDzCv6 = pv0Var.ezDzCv6(hv0Var);
                                return ezDzCv6 == obj2 ? obj2 : ezDzCv6;
                            }
                            if (i == 4) {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                return obj;
                            }
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j = hv0Var.AAWjF6fH;
                        iIKfq5vsI2 = hv0Var.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        try {
                            wu0Var = pv0Var.HFMOOd6dn;
                            if (wu0Var != null) {
                                EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                throw null;
                            }
                            wu0Var.whjgU();
                            ((xu0) wu0Var.AAWjF6fH).vm8bbaTX(j);
                            iIKfq5vsI.pCMOplmOO(null);
                            hv0Var.ADIKda = null;
                            hv0Var.yzolvGg = 3;
                        } finally {
                        }
                    }
                    if (!pv0Var.pCMOplmOO) {
                        return RHta768t.f6rOkeW;
                    }
                    pv0Var.pCMOplmOO = true;
                    iIKfq5vsI.pCMOplmOO(null);
                    iIKfq5vsI2 = pv0Var.ezDzCv6;
                    long currentTimeMillis = System.currentTimeMillis();
                    hv0Var.ADIKda = iIKfq5vsI2;
                    hv0Var.AAWjF6fH = currentTimeMillis;
                    hv0Var.yzolvGg = 2;
                    if (iIKfq5vsI2.l844Z(hv0Var) != obj2) {
                        j = currentTimeMillis;
                        wu0Var = pv0Var.HFMOOd6dn;
                        if (wu0Var != null) {
                        }
                    }
                }
            }
            if (!pv0Var.pCMOplmOO) {
            }
        } finally {
        }
        hv0Var = new hv0(pv0Var, zoQjxgQI);
        Object obj3 = hv0Var.QVd7WzeM;
        i = hv0Var.yzolvGg;
        Object obj22 = cHVQD.ADIKda;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a A[Catch: all -> 0x0080, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0080, blocks: (B:11:0x0050, B:17:0x005a), top: B:10:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object l844Z(pv0 pv0Var, String str, ZoQjxgQI zoQjxgQI) {
        jv0 jv0Var;
        int i;
        long currentTimeMillis;
        String str2;
        IIKfq5vsI iIKfq5vsI;
        boolean Ads_z;
        pv0Var.getClass();
        try {
            if (zoQjxgQI instanceof jv0) {
                jv0Var = (jv0) zoQjxgQI;
                int i2 = jv0Var.yzolvGg;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    jv0Var.yzolvGg = i2 - Integer.MIN_VALUE;
                    Object obj = jv0Var.QVd7WzeM;
                    i = jv0Var.yzolvGg;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        IIKfq5vsI iIKfq5vsI2 = pv0Var.ezDzCv6;
                        currentTimeMillis = System.currentTimeMillis();
                        jv0Var.LyrUgTu = str;
                        jv0Var.ADIKda = iIKfq5vsI2;
                        jv0Var.AAWjF6fH = currentTimeMillis;
                        jv0Var.yzolvGg = 1;
                        Object l844Z = iIKfq5vsI2.l844Z(jv0Var);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (l844Z == chvqd) {
                            return chvqd;
                        }
                        str2 = str;
                        iIKfq5vsI = iIKfq5vsI2;
                    } else {
                        if (i != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        currentTimeMillis = jv0Var.AAWjF6fH;
                        iIKfq5vsI = jv0Var.ADIKda;
                        str2 = jv0Var.LyrUgTu;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    Ads_z = pv0Var.UgSSdblux;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    if (!Ads_z) {
                        return rHta768t;
                    }
                    pv0Var.UgSSdblux = true;
                    wu0 wu0Var = (wu0) xu0.udFZ2CUi().VqSO4Lt();
                    pv0Var.HFMOOd6dn = wu0Var;
                    wu0Var.whjgU();
                    ((xu0) wu0Var.AAWjF6fH).NypfFTf(str2);
                    wu0Var.whjgU();
                    ((xu0) wu0Var.AAWjF6fH).VIhQS3(currentTimeMillis);
                    return rHta768t;
                }
            }
            Ads_z = pv0Var.UgSSdblux;
            RHta768t rHta768t2 = RHta768t.f6rOkeW;
            if (!Ads_z) {
            }
        } finally {
            iIKfq5vsI.pCMOplmOO(null);
        }
        jv0Var = new jv0(pv0Var, zoQjxgQI);
        Object obj2 = jv0Var.QVd7WzeM;
        i = jv0Var.yzolvGg;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d A[Catch: all -> 0x00f2, TRY_ENTER, TryCatch #0 {all -> 0x00f2, blocks: (B:27:0x0087, B:30:0x008d, B:32:0x009b, B:34:0x00b2, B:36:0x00c0, B:40:0x00f4, B:41:0x00f7, B:42:0x00f8, B:43:0x00fb, B:44:0x00fc, B:45:0x00ff, B:46:0x0100, B:47:0x0103), top: B:26:0x0087 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0100 A[Catch: all -> 0x00f2, TryCatch #0 {all -> 0x00f2, blocks: (B:27:0x0087, B:30:0x008d, B:32:0x009b, B:34:0x00b2, B:36:0x00c0, B:40:0x00f4, B:41:0x00f7, B:42:0x00f8, B:43:0x00fb, B:44:0x00fc, B:45:0x00ff, B:46:0x0100, B:47:0x0103), top: B:26:0x0087 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0068 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object pCMOplmOO(pv0 pv0Var, ZoQjxgQI zoQjxgQI) {
        lv0 lv0Var;
        int i;
        Mutex mutex;
        long j;
        Object obj;
        wu0 wu0Var;
        xu0 xu0Var;
        IIKfq5vsI iIKfq5vsI = pv0Var.ezDzCv6;
        try {
            if (zoQjxgQI instanceof lv0) {
                lv0Var = (lv0) zoQjxgQI;
                int i2 = lv0Var.yzolvGg;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    lv0Var.yzolvGg = i2 - Integer.MIN_VALUE;
                    Object obj2 = lv0Var.QVd7WzeM;
                    i = lv0Var.yzolvGg;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    Object obj3 = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                        lv0Var.ADIKda = iIKfq5vsI;
                        lv0Var.yzolvGg = 1;
                        if (iIKfq5vsI.l844Z(lv0Var) != obj3) {
                            mutex = iIKfq5vsI;
                        }
                    }
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    UI_s6jImW7A.rGxYDgGQl(obj2);
                                    return obj2;
                                }
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            xu0Var = (xu0) lv0Var.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj2);
                            if (pv0Var.AAWjF6fH.f6rOkeW(xu0Var)) {
                                return rHta768t;
                            }
                            String YjE2wtb2 = xu0Var.YjE2wtb2();
                            YjE2wtb2.getClass();
                            lv0Var.ADIKda = null;
                            lv0Var.yzolvGg = 4;
                            Object QVd7WzeM = pv0Var.QVd7WzeM(YjE2wtb2, lv0Var);
                            return QVd7WzeM == obj3 ? obj3 : QVd7WzeM;
                        }
                        j = lv0Var.AAWjF6fH;
                        Object obj4 = (Mutex) lv0Var.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                        obj = obj4;
                        try {
                            wu0Var = pv0Var.HFMOOd6dn;
                            if (wu0Var != null) {
                                EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                throw null;
                            }
                            long Nz1TwXGk = j - ((xu0) wu0Var.AAWjF6fH).Nz1TwXGk();
                            wu0 wu0Var2 = pv0Var.HFMOOd6dn;
                            if (wu0Var2 == null) {
                                EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                throw null;
                            }
                            long j8bBm6Bc = Nz1TwXGk - ((xu0) wu0Var2.AAWjF6fH).j8bBm6Bc();
                            wu0Var.whjgU();
                            ((xu0) wu0Var.AAWjF6fH).w1oFEcp8(j8bBm6Bc);
                            wu0 wu0Var3 = pv0Var.HFMOOd6dn;
                            if (wu0Var3 == null) {
                                EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                throw null;
                            }
                            wu0Var3.whjgU();
                            ((xu0) wu0Var3.AAWjF6fH).nRQYckxJL(j);
                            wu0 wu0Var4 = pv0Var.HFMOOd6dn;
                            if (wu0Var4 == null) {
                                EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                                throw null;
                            }
                            xu0 xu0Var2 = (xu0) wu0Var4.ezDzCv6();
                            ((IIKfq5vsI) obj).pCMOplmOO(null);
                            lv0Var.ADIKda = xu0Var2;
                            lv0Var.yzolvGg = 3;
                            if (pv0Var.ezDzCv6(lv0Var) != obj3) {
                                xu0Var = xu0Var2;
                                if (pv0Var.AAWjF6fH.f6rOkeW(xu0Var)) {
                                }
                            }
                        } finally {
                        }
                    }
                    mutex = (Mutex) lv0Var.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj2);
                    if (pv0Var.UgSSdblux) {
                        return rHta768t;
                    }
                    pv0Var.UgSSdblux = false;
                    ((IIKfq5vsI) mutex).pCMOplmOO(null);
                    long currentTimeMillis = System.currentTimeMillis();
                    lv0Var.ADIKda = iIKfq5vsI;
                    lv0Var.AAWjF6fH = currentTimeMillis;
                    lv0Var.yzolvGg = 2;
                    if (iIKfq5vsI.l844Z(lv0Var) != obj3) {
                        j = currentTimeMillis;
                        obj = iIKfq5vsI;
                        wu0Var = pv0Var.HFMOOd6dn;
                        if (wu0Var != null) {
                        }
                    }
                }
            }
            if (pv0Var.UgSSdblux) {
            }
        } finally {
        }
        lv0Var = new lv0(pv0Var, zoQjxgQI);
        Object obj22 = lv0Var.QVd7WzeM;
        i = lv0Var.yzolvGg;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        Object obj32 = cHVQD.ADIKda;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0068, code lost:
    
        if (r1 == r8) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Object, pv0] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v18, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object ul9uLJUM(pv0 pv0Var, ZoQjxgQI zoQjxgQI) {
        mv0 mv0Var;
        ?? r3;
        IIKfq5vsI iIKfq5vsI;
        pv0Var.getClass();
        try {
            if (zoQjxgQI instanceof mv0) {
                mv0Var = (mv0) zoQjxgQI;
                int i = mv0Var.ETXmI;
                if ((i & Integer.MIN_VALUE) != 0) {
                    mv0Var.ETXmI = i - Integer.MIN_VALUE;
                    Object obj = mv0Var.AAWjF6fH;
                    r3 = mv0Var.ETXmI;
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (r3 != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        IIKfq5vsI iIKfq5vsI2 = pv0Var.l844Z;
                        mv0Var.ADIKda = iIKfq5vsI2;
                        mv0Var.ETXmI = 1;
                        if (iIKfq5vsI2.l844Z(mv0Var) != chvqd) {
                            iIKfq5vsI = iIKfq5vsI2;
                        }
                    }
                    if (r3 != 1) {
                        if (r3 != 2) {
                            if (r3 == 3) {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                return obj;
                            }
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Mutex mutex = mv0Var.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        r3 = mutex;
                        zu0 zu0Var = (zu0) obj;
                        if (zu0Var == null || zu0Var.nccOKIk2y() == 0) {
                            return RHta768t.f6rOkeW;
                        }
                        for (Map.Entry entry : zu0Var.efpUr().entrySet()) {
                            wu0 wu0Var = (wu0) ((xu0) entry.getValue()).VqSO4Lt();
                            Object value = entry.getValue();
                            value.getClass();
                            xu0 xu0Var = (xu0) value;
                            kn1 jFnKp = xu0Var.jFnKp();
                            Long l = jFnKp != null ? (Long) BVWVeKmIb.NrZbcH(jFnKp) : null;
                            boolean Ads_z = false;
                            boolean z2 = xu0Var.HyZdy() > xu0Var.DeqBrqJkz() && !xu0Var.rDKpR1();
                            if (l != null) {
                                if (xu0Var.IexGxNR() - l.longValue() > 5000) {
                                    Ads_z = true;
                                }
                            }
                            if (z2 || Ads_z) {
                                wu0Var.whjgU();
                                ((xu0) wu0Var.AAWjF6fH).ABtCvv(true);
                            }
                            pv0Var.AAWjF6fH.f6rOkeW((xu0) wu0Var.ezDzCv6());
                        }
                        mv0Var.ADIKda = null;
                        mv0Var.ETXmI = 3;
                        Object f6rOkeW = pv0Var.f6rOkeW(mv0Var);
                        return f6rOkeW == chvqd ? chvqd : f6rOkeW;
                    }
                    ?? r32 = mv0Var.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    iIKfq5vsI = r32;
                    nioH8zx data = pv0Var.ADIKda.getData();
                    mv0Var.ADIKda = iIKfq5vsI;
                    mv0Var.ETXmI = 2;
                    obj = ModelVideoImportPipeline.DeqBrqJkz(data, mv0Var);
                    r3 = iIKfq5vsI;
                }
            }
            if (r3 != 0) {
            }
            nioH8zx data2 = pv0Var.ADIKda.getData();
            mv0Var.ADIKda = iIKfq5vsI;
            mv0Var.ETXmI = 2;
            obj = ModelVideoImportPipeline.DeqBrqJkz(data2, mv0Var);
            r3 = iIKfq5vsI;
        } finally {
            ((IIKfq5vsI) r3).pCMOplmOO(null);
        }
        mv0Var = new mv0(pv0Var, zoQjxgQI);
        Object obj2 = mv0Var.AAWjF6fH;
        r3 = mv0Var.ETXmI;
        cHVQD chvqd2 = cHVQD.ADIKda;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object QVd7WzeM(String str, ZoQjxgQI zoQjxgQI) {
        dv0 dv0Var;
        Object obj;
        int i;
        cHVQD chvqd;
        String str2;
        IIKfq5vsI iIKfq5vsI;
        Throwable th;
        Mutex mutex;
        try {
            if (zoQjxgQI instanceof dv0) {
                dv0Var = (dv0) zoQjxgQI;
                int i2 = dv0Var.yzolvGg;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    dv0Var.yzolvGg = i2 - Integer.MIN_VALUE;
                    obj = dv0Var.QVd7WzeM;
                    i = dv0Var.yzolvGg;
                    Skjdi skjdi = null;
                    chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        dv0Var.ADIKda = str;
                        IIKfq5vsI iIKfq5vsI2 = this.l844Z;
                        dv0Var.AAWjF6fH = iIKfq5vsI2;
                        dv0Var.yzolvGg = 1;
                        if (iIKfq5vsI2.l844Z(dv0Var) != chvqd) {
                            str2 = str;
                            iIKfq5vsI = iIKfq5vsI2;
                        }
                        return chvqd;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mutex = (Mutex) dv0Var.ADIKda;
                        try {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            ((IIKfq5vsI) mutex).pCMOplmOO(null);
                            return RHta768t.f6rOkeW;
                        } catch (Throwable th2) {
                            th = th2;
                            ((IIKfq5vsI) mutex).pCMOplmOO(null);
                            throw th;
                        }
                    }
                    iIKfq5vsI = dv0Var.AAWjF6fH;
                    str2 = (String) dv0Var.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    GyiDYV3 gyiDYV3 = this.ADIKda;
                    IrrSe irrSe = new IrrSe(str2, skjdi, 7);
                    dv0Var.ADIKda = iIKfq5vsI;
                    dv0Var.AAWjF6fH = null;
                    dv0Var.yzolvGg = 2;
                    obj = gyiDYV3.f6rOkeW(irrSe, dv0Var);
                    if (obj != chvqd) {
                        mutex = iIKfq5vsI;
                        ((IIKfq5vsI) mutex).pCMOplmOO(null);
                        return RHta768t.f6rOkeW;
                    }
                    return chvqd;
                }
            }
            GyiDYV3 gyiDYV32 = this.ADIKda;
            IrrSe irrSe2 = new IrrSe(str2, skjdi, 7);
            dv0Var.ADIKda = iIKfq5vsI;
            dv0Var.AAWjF6fH = null;
            dv0Var.yzolvGg = 2;
            obj = gyiDYV32.f6rOkeW(irrSe2, dv0Var);
            if (obj != chvqd) {
            }
            return chvqd;
        } catch (Throwable th3) {
            IIKfq5vsI iIKfq5vsI3 = iIKfq5vsI;
            th = th3;
            mutex = iIKfq5vsI3;
            ((IIKfq5vsI) mutex).pCMOplmOO(null);
            throw th;
        }
        dv0Var = new dv0(this, zoQjxgQI);
        obj = dv0Var.QVd7WzeM;
        i = dv0Var.yzolvGg;
        Skjdi skjdi2 = null;
        chvqd = cHVQD.ADIKda;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0059, code lost:
    
        if (r8 != UI_r6) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005f A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #0 {all -> 0x00a2, blocks: (B:35:0x005b, B:37:0x005f, B:41:0x00a4, B:42:0x00a9), top: B:34:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4 A[Catch: all -> 0x00a2, TRY_ENTER, TryCatch #0 {all -> 0x00a2, blocks: (B:35:0x005b, B:37:0x005f, B:41:0x00a4, B:42:0x00a9), top: B:34:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ezDzCv6(ZoQjxgQI zoQjxgQI) {
        iv0 iv0Var;
        int i;
        Object obj;
        wu0 wu0Var;
        IIKfq5vsI iIKfq5vsI;
        xu0 xu0Var;
        Throwable th;
        Mutex mutex;
        try {
            if (zoQjxgQI instanceof iv0) {
                iv0Var = (iv0) zoQjxgQI;
                int i2 = iv0Var.yzolvGg;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    iv0Var.yzolvGg = i2 - Integer.MIN_VALUE;
                    Object obj2 = iv0Var.QVd7WzeM;
                    i = iv0Var.yzolvGg;
                    Skjdi skjdi = null;
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                        IIKfq5vsI iIKfq5vsI2 = this.ezDzCv6;
                        iv0Var.ADIKda = iIKfq5vsI2;
                        iv0Var.yzolvGg = 1;
                        Object l844Z = iIKfq5vsI2.l844Z(iv0Var);
                        obj = iIKfq5vsI2;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                mutex = (Mutex) iv0Var.ADIKda;
                                try {
                                    UI_s6jImW7A.rGxYDgGQl(obj2);
                                    ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                    return RHta768t.f6rOkeW;
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            iIKfq5vsI = iv0Var.AAWjF6fH;
                            xu0Var = (xu0) iv0Var.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj2);
                            try {
                                GyiDYV3 gyiDYV3 = this.ADIKda;
                                IrrSe irrSe = new IrrSe(xu0Var, skjdi, 8);
                                iv0Var.ADIKda = iIKfq5vsI;
                                iv0Var.AAWjF6fH = null;
                                iv0Var.yzolvGg = 3;
                                obj2 = gyiDYV3.f6rOkeW(irrSe, iv0Var);
                                if (obj2 != chvqd) {
                                    mutex = iIKfq5vsI;
                                    ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                    return RHta768t.f6rOkeW;
                                }
                                return chvqd;
                            } catch (Throwable th3) {
                                th = th3;
                                mutex = iIKfq5vsI;
                                throw th;
                            }
                        }
                        Object obj3 = (Mutex) iv0Var.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                        obj = obj3;
                    }
                    wu0Var = this.HFMOOd6dn;
                    if (wu0Var != null) {
                        EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                        throw null;
                    }
                    xu0 xu0Var2 = (xu0) wu0Var.ezDzCv6();
                    ((IIKfq5vsI) obj).pCMOplmOO(null);
                    iv0Var.ADIKda = xu0Var2;
                    iIKfq5vsI = this.l844Z;
                    iv0Var.AAWjF6fH = iIKfq5vsI;
                    iv0Var.yzolvGg = 2;
                    if (iIKfq5vsI.l844Z(iv0Var) != chvqd) {
                        xu0Var = xu0Var2;
                        GyiDYV3 gyiDYV32 = this.ADIKda;
                        IrrSe irrSe2 = new IrrSe(xu0Var, skjdi, 8);
                        iv0Var.ADIKda = iIKfq5vsI;
                        iv0Var.AAWjF6fH = null;
                        iv0Var.yzolvGg = 3;
                        obj2 = gyiDYV32.f6rOkeW(irrSe2, iv0Var);
                        if (obj2 != chvqd) {
                        }
                    }
                    return chvqd;
                }
            }
            wu0Var = this.HFMOOd6dn;
            if (wu0Var != null) {
            }
        } finally {
            ((IIKfq5vsI) obj).pCMOplmOO(null);
        }
        iv0Var = new iv0(this, zoQjxgQI);
        Object obj22 = iv0Var.QVd7WzeM;
        i = iv0Var.yzolvGg;
        Skjdi skjdi2 = null;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0049, code lost:
    
        if (r8.l844Z(r0) != r5) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r1v3, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(ZoQjxgQI zoQjxgQI) {
        fv0 fv0Var;
        int i;
        cHVQD chvqd;
        IIKfq5vsI iIKfq5vsI;
        Throwable th;
        Mutex mutex;
        Object f6rOkeW;
        try {
            if (zoQjxgQI instanceof fv0) {
                fv0Var = (fv0) zoQjxgQI;
                int i2 = fv0Var.ETXmI;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    fv0Var.ETXmI = i2 - Integer.MIN_VALUE;
                    Object obj = fv0Var.AAWjF6fH;
                    i = fv0Var.ETXmI;
                    int i3 = 2;
                    Skjdi skjdi = null;
                    chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        iIKfq5vsI = this.l844Z;
                        fv0Var.ADIKda = iIKfq5vsI;
                        fv0Var.ETXmI = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex = fv0Var.ADIKda;
                            try {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                return RHta768t.f6rOkeW;
                            } catch (Throwable th2) {
                                th = th2;
                                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                throw th;
                            }
                        }
                        ?? r1 = fv0Var.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        iIKfq5vsI = r1;
                    }
                    GyiDYV3 gyiDYV3 = this.ADIKda;
                    KIdWla kIdWla = new KIdWla(i3, skjdi, 5);
                    fv0Var.ADIKda = iIKfq5vsI;
                    fv0Var.ETXmI = 2;
                    f6rOkeW = gyiDYV3.f6rOkeW(kIdWla, fv0Var);
                    if (f6rOkeW != chvqd) {
                        IIKfq5vsI iIKfq5vsI2 = iIKfq5vsI;
                        obj = f6rOkeW;
                        mutex = iIKfq5vsI2;
                        ((IIKfq5vsI) mutex).pCMOplmOO(null);
                        return RHta768t.f6rOkeW;
                    }
                    return chvqd;
                }
            }
            GyiDYV3 gyiDYV32 = this.ADIKda;
            KIdWla kIdWla2 = new KIdWla(i3, skjdi, 5);
            fv0Var.ADIKda = iIKfq5vsI;
            fv0Var.ETXmI = 2;
            f6rOkeW = gyiDYV32.f6rOkeW(kIdWla2, fv0Var);
            if (f6rOkeW != chvqd) {
            }
            return chvqd;
        } catch (Throwable th3) {
            IIKfq5vsI iIKfq5vsI3 = iIKfq5vsI;
            th = th3;
            mutex = iIKfq5vsI3;
            ((IIKfq5vsI) mutex).pCMOplmOO(null);
            throw th;
        }
        fv0Var = new fv0(this, zoQjxgQI);
        Object obj2 = fv0Var.AAWjF6fH;
        i = fv0Var.ETXmI;
        int i32 = 2;
        Skjdi skjdi2 = null;
        chvqd = cHVQD.ADIKda;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a A[Catch: all -> 0x0074, TRY_ENTER, TryCatch #0 {all -> 0x0074, blocks: (B:11:0x0044, B:14:0x004a, B:16:0x0057, B:20:0x0070, B:21:0x0073, B:22:0x0076, B:23:0x0079), top: B:10:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0076 A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:11:0x0044, B:14:0x004a, B:16:0x0057, B:20:0x0070, B:21:0x0073, B:22:0x0076, B:23:0x0079), top: B:10:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object whjgU(long j, ZoQjxgQI zoQjxgQI) {
        ev0 ev0Var;
        int i;
        IIKfq5vsI iIKfq5vsI;
        wu0 wu0Var;
        try {
            if (zoQjxgQI instanceof ev0) {
                ev0Var = (ev0) zoQjxgQI;
                int i2 = ev0Var.yzolvGg;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    ev0Var.yzolvGg = i2 - Integer.MIN_VALUE;
                    Object obj = ev0Var.QVd7WzeM;
                    i = ev0Var.yzolvGg;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        IIKfq5vsI iIKfq5vsI2 = this.ezDzCv6;
                        ev0Var.AAWjF6fH = iIKfq5vsI2;
                        ev0Var.ADIKda = j;
                        ev0Var.yzolvGg = 1;
                        Object l844Z = iIKfq5vsI2.l844Z(ev0Var);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (l844Z == chvqd) {
                            return chvqd;
                        }
                        iIKfq5vsI = iIKfq5vsI2;
                    } else {
                        if (i != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j = ev0Var.ADIKda;
                        iIKfq5vsI = ev0Var.AAWjF6fH;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    wu0Var = this.HFMOOd6dn;
                    if (wu0Var != null) {
                        EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                        throw null;
                    }
                    long Nz1TwXGk = j - ((xu0) wu0Var.AAWjF6fH).Nz1TwXGk();
                    wu0 wu0Var2 = this.HFMOOd6dn;
                    if (wu0Var2 == null) {
                        EffectDef_kpF3wsvz.IlzY9q("adQualityDataBuilder");
                        throw null;
                    }
                    long j8bBm6Bc = Nz1TwXGk - ((xu0) wu0Var2.AAWjF6fH).j8bBm6Bc();
                    wu0Var.whjgU();
                    ((xu0) wu0Var.AAWjF6fH).w1oFEcp8(j8bBm6Bc);
                    iIKfq5vsI.pCMOplmOO(null);
                    return RHta768t.f6rOkeW;
                }
            }
            wu0Var = this.HFMOOd6dn;
            if (wu0Var != null) {
            }
        } catch (Throwable th) {
            iIKfq5vsI.pCMOplmOO(null);
            throw th;
        }
        ev0Var = new ev0(this, zoQjxgQI);
        Object obj2 = ev0Var.QVd7WzeM;
        i = ev0Var.yzolvGg;
        if (i != 0) {
        }
    }
}
