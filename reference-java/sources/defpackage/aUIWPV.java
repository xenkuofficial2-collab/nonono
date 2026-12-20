package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public class aUIWPV implements A9rhusi3U {
    public static final /* synthetic */ AtomicReferenceFieldUpdater K9OlLG;
    public static final /* synthetic */ long LjzdkTaiR;
    public static final /* synthetic */ long O6GpiiET;
    public static final /* synthetic */ AtomicReferenceFieldUpdater VqSO4Lt;
    public static final /* synthetic */ AtomicReferenceFieldUpdater qLct9R1Ik;
    public static final /* synthetic */ long rGxYDgGQl;
    public static final /* synthetic */ long rj2oTU;
    public static final /* synthetic */ long v1apS;
    public static final /* synthetic */ AtomicReferenceFieldUpdater wZgCypW;
    public final int ADIKda;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;
    public static final /* synthetic */ AtomicLongFieldUpdater AAWjF6fH = AtomicLongFieldUpdater.newUpdater(aUIWPV.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater QVd7WzeM = AtomicLongFieldUpdater.newUpdater(aUIWPV.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater ETXmI = AtomicLongFieldUpdater.newUpdater(aUIWPV.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater yzolvGg = AtomicLongFieldUpdater.newUpdater(aUIWPV.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater LyrUgTu = AtomicReferenceFieldUpdater.newUpdater(aUIWPV.class, Object.class, "sendSegment$volatile");

    static {
        Unsafe unsafe = eRfEIjhl.f6rOkeW;
        LjzdkTaiR = unsafe.objectFieldOffset(aUIWPV.class.getDeclaredField("sendSegment$volatile"));
        wZgCypW = AtomicReferenceFieldUpdater.newUpdater(aUIWPV.class, Object.class, "receiveSegment$volatile");
        v1apS = unsafe.objectFieldOffset(aUIWPV.class.getDeclaredField("receiveSegment$volatile"));
        K9OlLG = AtomicReferenceFieldUpdater.newUpdater(aUIWPV.class, Object.class, "bufferEndSegment$volatile");
        rGxYDgGQl = unsafe.objectFieldOffset(aUIWPV.class.getDeclaredField("bufferEndSegment$volatile"));
        VqSO4Lt = AtomicReferenceFieldUpdater.newUpdater(aUIWPV.class, Object.class, "_closeCause$volatile");
        rj2oTU = unsafe.objectFieldOffset(aUIWPV.class.getDeclaredField("_closeCause$volatile"));
        qLct9R1Ik = AtomicReferenceFieldUpdater.newUpdater(aUIWPV.class, Object.class, "closeHandler$volatile");
        O6GpiiET = unsafe.objectFieldOffset(aUIWPV.class.getDeclaredField("closeHandler$volatile"));
    }

    public aUIWPV(int i) {
        this.ADIKda = i;
        if (i < 0) {
            MLInfer_w0AmcI.K9OlLG(lwH0w.ADIKda(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        uuPICx5l uupicx5l = ECAT2t.f6rOkeW;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = ETXmI.get(this);
        uuPICx5l uupicx5l2 = new uuPICx5l(0L, null, this, 3);
        this.sendSegment$volatile = uupicx5l2;
        this.receiveSegment$volatile = uupicx5l2;
        if (wDcZsq()) {
            uupicx5l2 = ECAT2t.f6rOkeW;
            uupicx5l2.getClass();
        }
        this.bufferEndSegment$volatile = uupicx5l2;
        this._closeCause$volatile = ECAT2t.rj2oTU;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0158 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object BeCsUfuE(aUIWPV auiwpv, Object obj, Skjdi skjdi) {
        RHta768t rHta768t;
        cHVQD chvqd;
        Object VqSO4Lt2;
        cHVQD chvqd2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = LyrUgTu;
        atomicReferenceFieldUpdater.getClass();
        uuPICx5l uupicx5l = (uuPICx5l) eRfEIjhl.f6rOkeW.getObjectVolatile(auiwpv, LjzdkTaiR);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = AAWjF6fH;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(auiwpv);
            long j = andIncrement & 1152921504606846975L;
            boolean nccOKIk2y = auiwpv.nccOKIk2y(andIncrement, false);
            int i = ECAT2t.whjgU;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            long j4 = uupicx5l.l844Z;
            cHVQD chvqd3 = cHVQD.ADIKda;
            rHta768t = RHta768t.f6rOkeW;
            if (j4 != j3) {
                uuPICx5l LyrUgTu2 = auiwpv.LyrUgTu(j3, uupicx5l);
                if (LyrUgTu2 != null) {
                    uupicx5l = LyrUgTu2;
                } else if (nccOKIk2y) {
                    Object rDKpR1 = auiwpv.rDKpR1(skjdi, obj);
                    if (rDKpR1 == chvqd3) {
                        return rDKpR1;
                    }
                }
            }
            int ezDzCv6 = ezDzCv6(auiwpv, uupicx5l, i2, obj, j, null, nccOKIk2y);
            if (ezDzCv6 == 0) {
                uupicx5l.whjgU();
                return rHta768t;
            }
            if (ezDzCv6 == 1) {
                break;
            }
            if (ezDzCv6 != 2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = QVd7WzeM;
                if (ezDzCv6 == 3) {
                    PoseTrack_fPHcPXCO A05T2PMh = EffectDef_ts0.A05T2PMh(EffectDef_ahYTF0COw.HyZdy(skjdi));
                    try {
                        int ezDzCv62 = ezDzCv6(auiwpv, uupicx5l, i2, obj, j, A05T2PMh, false);
                        if (ezDzCv62 != 0) {
                            if (ezDzCv62 == 1) {
                                chvqd = chvqd3;
                                A05T2PMh.resumeWith(rHta768t);
                            } else if (ezDzCv62 != 2) {
                                if (ezDzCv62 == 4) {
                                    chvqd = chvqd3;
                                    if (j < atomicLongFieldUpdater2.get(auiwpv)) {
                                        uupicx5l.whjgU();
                                    }
                                } else {
                                    if (ezDzCv62 != 5) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    uupicx5l.whjgU();
                                    uuPICx5l uupicx5l2 = (uuPICx5l) atomicReferenceFieldUpdater.get(auiwpv);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(auiwpv);
                                        long j5 = andIncrement2 & 1152921504606846975L;
                                        boolean nccOKIk2y2 = auiwpv.nccOKIk2y(andIncrement2, false);
                                        int i3 = ECAT2t.whjgU;
                                        long j6 = i3;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater;
                                        long j7 = j5 / j6;
                                        int i4 = (int) (j5 % j6);
                                        chvqd = chvqd3;
                                        if (uupicx5l2.l844Z != j7) {
                                            uuPICx5l LyrUgTu3 = auiwpv.LyrUgTu(j7, uupicx5l2);
                                            if (LyrUgTu3 != null) {
                                                uupicx5l2 = LyrUgTu3;
                                            } else {
                                                if (nccOKIk2y2) {
                                                    break;
                                                }
                                                atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                                chvqd3 = chvqd;
                                            }
                                        }
                                        int ezDzCv63 = ezDzCv6(auiwpv, uupicx5l2, i4, obj, j5, A05T2PMh, nccOKIk2y2);
                                        if (ezDzCv63 == 0) {
                                            uupicx5l2.whjgU();
                                            break;
                                        }
                                        if (ezDzCv63 == 1) {
                                            break;
                                        }
                                        if (ezDzCv63 != 2) {
                                            if (ezDzCv63 == 3) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            if (ezDzCv63 != 4) {
                                                if (ezDzCv63 == 5) {
                                                    uupicx5l2.whjgU();
                                                }
                                                atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                                chvqd3 = chvqd;
                                            } else if (j5 < atomicLongFieldUpdater2.get(auiwpv)) {
                                                uupicx5l2.whjgU();
                                            }
                                        } else if (nccOKIk2y2) {
                                            uupicx5l2.ETXmI();
                                        } else {
                                            A05T2PMh.f6rOkeW(uupicx5l2, i4 + i3);
                                        }
                                    }
                                }
                                whjgU(auiwpv, obj, A05T2PMh);
                            } else {
                                chvqd = chvqd3;
                                A05T2PMh.f6rOkeW(uupicx5l, i2 + i);
                            }
                            VqSO4Lt2 = A05T2PMh.VqSO4Lt();
                            chvqd2 = chvqd;
                            if (VqSO4Lt2 != chvqd2) {
                                VqSO4Lt2 = rHta768t;
                            }
                            if (VqSO4Lt2 != chvqd2) {
                                return VqSO4Lt2;
                            }
                        } else {
                            chvqd = chvqd3;
                            uupicx5l.whjgU();
                        }
                        A05T2PMh.resumeWith(rHta768t);
                        VqSO4Lt2 = A05T2PMh.VqSO4Lt();
                        chvqd2 = chvqd;
                        if (VqSO4Lt2 != chvqd2) {
                        }
                        if (VqSO4Lt2 != chvqd2) {
                            break;
                        }
                    } catch (Throwable th) {
                        A05T2PMh.nccOKIk2y();
                        throw th;
                    }
                } else if (ezDzCv6 == 4) {
                    if (j < atomicLongFieldUpdater2.get(auiwpv)) {
                        uupicx5l.whjgU();
                    }
                    Object rDKpR12 = auiwpv.rDKpR1(skjdi, obj);
                    if (rDKpR12 == chvqd3) {
                        return rDKpR12;
                    }
                } else if (ezDzCv6 == 5) {
                    uupicx5l.whjgU();
                }
            } else if (nccOKIk2y) {
                uupicx5l.ETXmI();
                Object rDKpR13 = auiwpv.rDKpR1(skjdi, obj);
                if (rDKpR13 == chvqd3) {
                    return rDKpR13;
                }
            }
        }
        return rHta768t;
    }

    public static boolean HyZdy(Object obj) {
        if (obj instanceof Neb3bh) {
            return ECAT2t.f6rOkeW((Neb3bh) obj, RHta768t.f6rOkeW, null);
        }
        Analytics_hLre3N.QVd7WzeM(obj, "Unexpected waiter: ");
        return false;
    }

    public static void LjzdkTaiR(aUIWPV auiwpv) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = yzolvGg;
        if ((atomicLongFieldUpdater.addAndGet(auiwpv, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(auiwpv) & 4611686018427387904L) != 0) {
            }
        }
    }

    public static final int ezDzCv6(aUIWPV auiwpv, uuPICx5l uupicx5l, int i, Object obj, long j, Object obj2, boolean Ads_z) {
        uupicx5l.VqSO4Lt(i, obj);
        if (Ads_z) {
            return auiwpv.vnhhF08tq(uupicx5l, i, obj, j, obj2, Ads_z);
        }
        Object wZgCypW2 = uupicx5l.wZgCypW(i);
        if (wZgCypW2 == null) {
            if (auiwpv.UgSSdblux(j)) {
                if (uupicx5l.LyrUgTu(null, i, ECAT2t.ul9uLJUM)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (uupicx5l.LyrUgTu(null, i, obj2)) {
                    return 2;
                }
            }
        } else if (wZgCypW2 instanceof hObgKq) {
            uupicx5l.VqSO4Lt(i, null);
            if (auiwpv.jFnKp(wZgCypW2, obj)) {
                uupicx5l.qLct9R1Ik(i, ECAT2t.ADIKda);
                return 0;
            }
            ba1 ba1Var = ECAT2t.QVd7WzeM;
            if (uupicx5l.pCMOplmOO.getAndSet((i * 2) + 1, ba1Var) == ba1Var) {
                return 5;
            }
            uupicx5l.K9OlLG(i, true);
            return 5;
        }
        return auiwpv.vnhhF08tq(uupicx5l, i, obj, j, obj2, Ads_z);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object j8bBm6Bc(aUIWPV auiwpv, ZoQjxgQI zoQjxgQI) {
        uK2LAt uk2lat;
        int i;
        uuPICx5l uupicx5l;
        if (zoQjxgQI instanceof uK2LAt) {
            uk2lat = (uK2LAt) zoQjxgQI;
            int i2 = uk2lat.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uk2lat.QVd7WzeM = i2 - Integer.MIN_VALUE;
                uK2LAt uk2lat2 = uk2lat;
                Object obj = uk2lat2.ADIKda;
                i = uk2lat2.QVd7WzeM;
                if (i == 0) {
                    if (i == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return ((HE9oo0) obj).f6rOkeW;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                wZgCypW.getClass();
                uuPICx5l uupicx5l2 = (uuPICx5l) eRfEIjhl.f6rOkeW.getObjectVolatile(auiwpv, v1apS);
                while (!auiwpv.efpUr()) {
                    long andIncrement = QVd7WzeM.getAndIncrement(auiwpv);
                    long j = ECAT2t.whjgU;
                    long j2 = andIncrement / j;
                    int i3 = (int) (andIncrement % j);
                    if (uupicx5l2.l844Z != j2) {
                        uuPICx5l yzolvGg2 = auiwpv.yzolvGg(j2, uupicx5l2);
                        if (yzolvGg2 == null) {
                            continue;
                        } else {
                            uupicx5l = yzolvGg2;
                        }
                    } else {
                        uupicx5l = uupicx5l2;
                    }
                    aUIWPV auiwpv2 = auiwpv;
                    Object nxY6Wnl = auiwpv2.nxY6Wnl(uupicx5l, i3, andIncrement, null);
                    if (nxY6Wnl == ECAT2t.yzolvGg) {
                        Analytics_xd5R7wH.UgSSdblux("unexpected");
                        return null;
                    }
                    if (nxY6Wnl != ECAT2t.wZgCypW) {
                        if (nxY6Wnl != ECAT2t.LyrUgTu) {
                            uupicx5l.whjgU();
                            return nxY6Wnl;
                        }
                        uk2lat2.QVd7WzeM = 1;
                        Object Nz1TwXGk = auiwpv2.Nz1TwXGk(uupicx5l, i3, andIncrement, uk2lat2);
                        cHVQD chvqd = cHVQD.ADIKda;
                        return Nz1TwXGk == chvqd ? chvqd : Nz1TwXGk;
                    }
                    if (andIncrement < auiwpv2.O6GpiiET()) {
                        uupicx5l.whjgU();
                    }
                    auiwpv = auiwpv2;
                    uupicx5l2 = uupicx5l;
                }
                return new yRTrTC(auiwpv.wZgCypW());
            }
        }
        uk2lat = new uK2LAt(auiwpv, zoQjxgQI);
        uK2LAt uk2lat22 = uk2lat;
        Object obj2 = uk2lat22.ADIKda;
        i = uk2lat22.QVd7WzeM;
        if (i == 0) {
        }
    }

    public static Object lfEweIeJ(aUIWPV auiwpv, ml5g8EE ml5g8ee) {
        uuPICx5l uupicx5l;
        Throwable th;
        uuPICx5l uupicx5l2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wZgCypW;
        atomicReferenceFieldUpdater.getClass();
        if (auiwpv == null) {
            Analytics_hLre3N.K9OlLG();
            return null;
        }
        uuPICx5l uupicx5l3 = (uuPICx5l) eRfEIjhl.f6rOkeW.getObjectVolatile(auiwpv, v1apS);
        while (!auiwpv.efpUr()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = QVd7WzeM;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(auiwpv);
            long j = ECAT2t.whjgU;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (uupicx5l3.l844Z != j2) {
                uuPICx5l yzolvGg2 = auiwpv.yzolvGg(j2, uupicx5l3);
                if (yzolvGg2 == null) {
                    continue;
                } else {
                    uupicx5l = yzolvGg2;
                }
            } else {
                uupicx5l = uupicx5l3;
            }
            aUIWPV auiwpv2 = auiwpv;
            Object nxY6Wnl = auiwpv2.nxY6Wnl(uupicx5l, i, andIncrement, null);
            ba1 ba1Var = ECAT2t.yzolvGg;
            if (nxY6Wnl == ba1Var) {
                Analytics_xd5R7wH.UgSSdblux("unexpected");
                return null;
            }
            ba1 ba1Var2 = ECAT2t.wZgCypW;
            if (nxY6Wnl == ba1Var2) {
                if (andIncrement < auiwpv2.O6GpiiET()) {
                    uupicx5l.whjgU();
                }
                auiwpv = auiwpv2;
                uupicx5l3 = uupicx5l;
            } else {
                if (nxY6Wnl != ECAT2t.LyrUgTu) {
                    uupicx5l.whjgU();
                    return nxY6Wnl;
                }
                PoseTrack_fPHcPXCO A05T2PMh = EffectDef_ts0.A05T2PMh(EffectDef_ahYTF0COw.HyZdy(ml5g8ee));
                try {
                    Object nxY6Wnl2 = auiwpv2.nxY6Wnl(uupicx5l, i, andIncrement, A05T2PMh);
                    if (nxY6Wnl2 == ba1Var) {
                        A05T2PMh.f6rOkeW(uupicx5l, i);
                    } else {
                        if (nxY6Wnl2 == ba1Var2) {
                            if (andIncrement < auiwpv2.O6GpiiET()) {
                                uupicx5l.whjgU();
                            }
                            uuPICx5l uupicx5l4 = (uuPICx5l) atomicReferenceFieldUpdater.get(auiwpv2);
                            while (true) {
                                if (auiwpv2.efpUr()) {
                                    A05T2PMh.resumeWith(new DataModel_QTFpCLH(auiwpv2.K9OlLG()));
                                    break;
                                }
                                PoseTrack_fPHcPXCO fphcpxco = A05T2PMh;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(auiwpv2);
                                    long j3 = ECAT2t.whjgU;
                                    long j4 = andIncrement2 / j3;
                                    int i2 = (int) (andIncrement2 % j3);
                                    if (uupicx5l4.l844Z != j4) {
                                        try {
                                            uuPICx5l yzolvGg3 = auiwpv2.yzolvGg(j4, uupicx5l4);
                                            if (yzolvGg3 == null) {
                                                A05T2PMh = fphcpxco;
                                            } else {
                                                uupicx5l2 = yzolvGg3;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            A05T2PMh = fphcpxco;
                                            A05T2PMh.nccOKIk2y();
                                            throw th;
                                        }
                                    } else {
                                        uupicx5l2 = uupicx5l4;
                                    }
                                    aUIWPV auiwpv3 = auiwpv2;
                                    nxY6Wnl2 = auiwpv3.nxY6Wnl(uupicx5l2, i2, andIncrement2, fphcpxco);
                                    auiwpv2 = auiwpv3;
                                    uuPICx5l uupicx5l5 = uupicx5l2;
                                    A05T2PMh = fphcpxco;
                                    if (nxY6Wnl2 == ECAT2t.yzolvGg) {
                                        A05T2PMh.f6rOkeW(uupicx5l5, i2);
                                        break;
                                    }
                                    if (nxY6Wnl2 == ECAT2t.wZgCypW) {
                                        if (andIncrement2 < auiwpv2.O6GpiiET()) {
                                            uupicx5l5.whjgU();
                                        }
                                        uupicx5l4 = uupicx5l5;
                                    } else {
                                        if (nxY6Wnl2 == ECAT2t.LyrUgTu) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        uupicx5l5.whjgU();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    A05T2PMh = fphcpxco;
                                    th = th;
                                    A05T2PMh.nccOKIk2y();
                                    throw th;
                                }
                            }
                        } else {
                            uupicx5l.whjgU();
                        }
                        A05T2PMh.YjE2wtb2(nxY6Wnl2, null);
                    }
                    return A05T2PMh.VqSO4Lt();
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        Throwable K9OlLG2 = auiwpv.K9OlLG();
        int i3 = S9sygqj5.f6rOkeW;
        throw K9OlLG2;
    }

    public static final void whjgU(aUIWPV auiwpv, Object obj, PoseTrack_fPHcPXCO fphcpxco) {
        fphcpxco.resumeWith(new DataModel_QTFpCLH(auiwpv.rGxYDgGQl()));
    }

    public final void AAWjF6fH(long j) {
        wZgCypW.getClass();
        uuPICx5l uupicx5l = (uuPICx5l) eRfEIjhl.f6rOkeW.getObjectVolatile(this, v1apS);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = QVd7WzeM;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(this.ADIKda + j2, ETXmI.get(this))) {
                return;
            }
            aUIWPV auiwpv = this;
            if (atomicLongFieldUpdater.compareAndSet(auiwpv, j2, 1 + j2)) {
                long j3 = ECAT2t.whjgU;
                long j4 = j2 / j3;
                int i = (int) (j2 % j3);
                if (uupicx5l.l844Z != j4) {
                    uuPICx5l yzolvGg2 = auiwpv.yzolvGg(j4, uupicx5l);
                    if (yzolvGg2 != null) {
                        uupicx5l = yzolvGg2;
                    }
                }
                uuPICx5l uupicx5l2 = uupicx5l;
                if (auiwpv.nxY6Wnl(uupicx5l2, i, j2, null) != ECAT2t.wZgCypW) {
                    uupicx5l2.whjgU();
                } else if (j2 < auiwpv.O6GpiiET()) {
                    uupicx5l2.whjgU();
                }
                this = auiwpv;
                uupicx5l = uupicx5l2;
            }
            this = auiwpv;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
    
        r1 = (defpackage.uuPICx5l) r1.UgSSdblux();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final uuPICx5l ADIKda(long j) {
        long j2;
        uuPICx5l HFMOOd6dn = HFMOOd6dn();
        if (YjE2wtb2()) {
            uuPICx5l uupicx5l = HFMOOd6dn;
            loop0: do {
                int i = ECAT2t.whjgU - 1;
                while (true) {
                    if (-1 >= i) {
                        break;
                    }
                    j2 = (uupicx5l.l844Z * ECAT2t.whjgU) + i;
                    if (j2 < QVd7WzeM.get(this)) {
                        break loop0;
                    }
                    while (true) {
                        Object wZgCypW2 = uupicx5l.wZgCypW(i);
                        if (wZgCypW2 != null && wZgCypW2 != ECAT2t.l844Z) {
                            if (wZgCypW2 == ECAT2t.ul9uLJUM) {
                                break loop0;
                            }
                        } else {
                            if (uupicx5l.LyrUgTu(wZgCypW2, i, ECAT2t.ETXmI)) {
                                uupicx5l.ETXmI();
                                break;
                            }
                        }
                    }
                    i--;
                }
            } while (uupicx5l != null);
            j2 = -1;
            if (j2 != -1) {
                AAWjF6fH(j2);
            }
        }
        Object obj = null;
        loop3: for (uuPICx5l uupicx5l2 = HFMOOd6dn; uupicx5l2 != null; uupicx5l2 = (uuPICx5l) uupicx5l2.UgSSdblux()) {
            for (int i2 = ECAT2t.whjgU - 1; -1 < i2; i2--) {
                if ((uupicx5l2.l844Z * ECAT2t.whjgU) + i2 < j) {
                    break loop3;
                }
                while (true) {
                    Object wZgCypW3 = uupicx5l2.wZgCypW(i2);
                    if (wZgCypW3 != null && wZgCypW3 != ECAT2t.l844Z) {
                        if (!(wZgCypW3 instanceof QhxRGREh)) {
                            if (!(wZgCypW3 instanceof hObgKq)) {
                                break;
                            }
                            if (uupicx5l2.LyrUgTu(wZgCypW3, i2, ECAT2t.ETXmI)) {
                                obj = EffectDef_P7QN3tBz.BeCsUfuE(obj, wZgCypW3);
                                uupicx5l2.K9OlLG(i2, true);
                                break;
                            }
                        } else {
                            if (uupicx5l2.LyrUgTu(wZgCypW3, i2, ECAT2t.ETXmI)) {
                                obj = EffectDef_P7QN3tBz.BeCsUfuE(obj, ((QhxRGREh) wZgCypW3).f6rOkeW);
                                uupicx5l2.K9OlLG(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (uupicx5l2.LyrUgTu(wZgCypW3, i2, ECAT2t.ETXmI)) {
                            uupicx5l2.ETXmI();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                IexGxNR((hObgKq) obj, true);
                return HFMOOd6dn;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                IexGxNR((hObgKq) arrayList.get(size), true);
            }
        }
        return HFMOOd6dn;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ae, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object DeqBrqJkz(Object obj) {
        uuPICx5l uupicx5l;
        int i;
        aUIWPV auiwpv;
        y71 y71Var = ECAT2t.ul9uLJUM;
        LyrUgTu.getClass();
        uuPICx5l uupicx5l2 = (uuPICx5l) eRfEIjhl.f6rOkeW.getObjectVolatile(this, LjzdkTaiR);
        while (true) {
            long andIncrement = AAWjF6fH.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean nccOKIk2y = this.nccOKIk2y(andIncrement, false);
            int i2 = ECAT2t.whjgU;
            long j2 = i2;
            long j3 = j / j2;
            int i3 = (int) (j % j2);
            if (uupicx5l2.l844Z != j3) {
                uupicx5l = this.LyrUgTu(j3, uupicx5l2);
                if (uupicx5l != null) {
                    auiwpv = this;
                    i = i3;
                } else if (nccOKIk2y) {
                    return new yRTrTC(this.rGxYDgGQl());
                }
            } else {
                uupicx5l = uupicx5l2;
                i = i3;
                auiwpv = this;
            }
            Object obj2 = obj;
            int ezDzCv6 = ezDzCv6(auiwpv, uupicx5l, i, obj2, j, y71Var, nccOKIk2y);
            aUIWPV auiwpv2 = auiwpv;
            uupicx5l2 = uupicx5l;
            RHta768t rHta768t = RHta768t.f6rOkeW;
            if (ezDzCv6 == 0) {
                uupicx5l2.whjgU();
                return rHta768t;
            }
            if (ezDzCv6 == 1) {
                break;
            }
            if (ezDzCv6 != 2) {
                if (ezDzCv6 == 3) {
                    Analytics_xd5R7wH.UgSSdblux("unexpected");
                    return null;
                }
                if (ezDzCv6 == 4) {
                    if (j < QVd7WzeM.get(auiwpv2)) {
                        uupicx5l2.whjgU();
                    }
                    return new yRTrTC(auiwpv2.rGxYDgGQl());
                }
                if (ezDzCv6 == 5) {
                    uupicx5l2.whjgU();
                }
                this = auiwpv2;
                obj = obj2;
            } else {
                if (nccOKIk2y) {
                    uupicx5l2.ETXmI();
                    return new yRTrTC(auiwpv2.rGxYDgGQl());
                }
                hObgKq hobgkq = y71Var instanceof hObgKq ? (hObgKq) y71Var : null;
                if (hobgkq != null) {
                    hobgkq.f6rOkeW(uupicx5l2, i + i2);
                }
                auiwpv2.AAWjF6fH((uupicx5l2.l844Z * j2) + i);
            }
        }
    }

    public final uuPICx5l ETXmI(long j, uuPICx5l uupicx5l, long j2) {
        Object QVd7WzeM2;
        uuPICx5l uupicx5l2 = ECAT2t.f6rOkeW;
        sDqb1 sdqb1 = sDqb1.VqSO4Lt;
        loop0: while (true) {
            QVd7WzeM2 = EffectDef_kg2B870dM.QVd7WzeM(uupicx5l, j, sdqb1);
            if (!EffectDef_kkE67MZZm.qLct9R1Ik(QVd7WzeM2)) {
                LVYjUYW wZgCypW2 = EffectDef_kkE67MZZm.wZgCypW(QVd7WzeM2);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = K9OlLG;
                    atomicReferenceFieldUpdater.getClass();
                    LVYjUYW lVYjUYW = (LVYjUYW) eRfEIjhl.f6rOkeW.getObjectVolatile(this, rGxYDgGQl);
                    if (lVYjUYW.l844Z >= wZgCypW2.l844Z) {
                        break loop0;
                    }
                    if (!wZgCypW2.yzolvGg()) {
                        break;
                    }
                    if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, lVYjUYW, wZgCypW2)) {
                        if (lVYjUYW.ADIKda()) {
                            lVYjUYW.pCMOplmOO();
                        }
                    } else if (wZgCypW2.ADIKda()) {
                        wZgCypW2.pCMOplmOO();
                    }
                }
            } else {
                break;
            }
        }
        if (EffectDef_kkE67MZZm.qLct9R1Ik(QVd7WzeM2)) {
            wG8XtF();
            JDp16(j, uupicx5l);
            LjzdkTaiR(this);
            return null;
        }
        uuPICx5l uupicx5l3 = (uuPICx5l) EffectDef_kkE67MZZm.wZgCypW(QVd7WzeM2);
        long j3 = uupicx5l3.l844Z;
        if (j3 <= j) {
            return uupicx5l3;
        }
        long j4 = j3 * ECAT2t.whjgU;
        if (!ETXmI.compareAndSet(this, j2 + 1, j4)) {
            LjzdkTaiR(this);
            return null;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = yzolvGg;
        if ((atomicLongFieldUpdater.addAndGet(this, j4 - j2) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
            }
        }
        return null;
    }

    public final uuPICx5l HFMOOd6dn() {
        K9OlLG.getClass();
        Unsafe unsafe = eRfEIjhl.f6rOkeW;
        Object objectVolatile = unsafe.getObjectVolatile(this, rGxYDgGQl);
        LyrUgTu.getClass();
        uuPICx5l uupicx5l = (uuPICx5l) unsafe.getObjectVolatile(this, LjzdkTaiR);
        if (uupicx5l.l844Z > ((uuPICx5l) objectVolatile).l844Z) {
            objectVolatile = uupicx5l;
        }
        wZgCypW.getClass();
        uuPICx5l uupicx5l2 = (uuPICx5l) unsafe.getObjectVolatile(this, v1apS);
        if (uupicx5l2.l844Z > ((uuPICx5l) objectVolatile).l844Z) {
            objectVolatile = uupicx5l2;
        }
        Pi0ov pi0ov = (Pi0ov) objectVolatile;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Pi0ov.f6rOkeW;
            Object l844Z = pi0ov.l844Z();
            ba1 ba1Var = EffectDef_kg2B870dM.whjgU;
            if (l844Z == ba1Var) {
                break;
            }
            Pi0ov pi0ov2 = (Pi0ov) l844Z;
            if (pi0ov2 != null) {
                pi0ov = pi0ov2;
            } else if (v9PYFr2V.u7AVZt5(Pi0ov.f6rOkeW, pi0ov, null, ba1Var)) {
                break;
            }
        }
        return (uuPICx5l) pi0ov;
    }

    public final void IexGxNR(hObgKq hobgkq, boolean Ads_z) {
        if (hobgkq instanceof Neb3bh) {
            ((Skjdi) hobgkq).resumeWith(new DataModel_QTFpCLH(Ads_z ? K9OlLG() : rGxYDgGQl()));
            return;
        }
        if (hobgkq instanceof sKDocH) {
            ((sKDocH) hobgkq).ADIKda.resumeWith(new HE9oo0(new yRTrTC(wZgCypW())));
            return;
        }
        if (!(hobgkq instanceof HbTBl)) {
            Analytics_hLre3N.QVd7WzeM(hobgkq, "Unexpected waiter: ");
            return;
        }
        HbTBl hbTBl = (HbTBl) hobgkq;
        PoseTrack_fPHcPXCO fphcpxco = hbTBl.AAWjF6fH;
        fphcpxco.getClass();
        hbTBl.AAWjF6fH = null;
        hbTBl.ADIKda = ECAT2t.ETXmI;
        Throwable wZgCypW2 = hbTBl.QVd7WzeM.wZgCypW();
        if (wZgCypW2 == null) {
            fphcpxco.resumeWith(Boolean.FALSE);
        } else {
            fphcpxco.resumeWith(new DataModel_QTFpCLH(wZgCypW2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void JDp16(long j, uuPICx5l uupicx5l) {
        uuPICx5l uupicx5l2;
        uuPICx5l uupicx5l3;
        while (uupicx5l.l844Z < j && (uupicx5l3 = (uuPICx5l) uupicx5l.ul9uLJUM()) != null) {
            uupicx5l = uupicx5l3;
        }
        while (true) {
            if (!uupicx5l.HFMOOd6dn() || (uupicx5l2 = (uuPICx5l) uupicx5l.ul9uLJUM()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = K9OlLG;
                    atomicReferenceFieldUpdater.getClass();
                    LVYjUYW lVYjUYW = (LVYjUYW) eRfEIjhl.f6rOkeW.getObjectVolatile(this, rGxYDgGQl);
                    if (lVYjUYW.l844Z >= uupicx5l.l844Z) {
                        return;
                    }
                    if (!uupicx5l.yzolvGg()) {
                        break;
                    }
                    if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, lVYjUYW, uupicx5l)) {
                        if (lVYjUYW.ADIKda()) {
                            lVYjUYW.pCMOplmOO();
                            return;
                        }
                        return;
                    } else if (uupicx5l.ADIKda()) {
                        uupicx5l.pCMOplmOO();
                    }
                }
            } else {
                uupicx5l = uupicx5l2;
            }
        }
    }

    public final Throwable K9OlLG() {
        Throwable wZgCypW2 = wZgCypW();
        return wZgCypW2 == null ? new WJGtb7e("Channel was closed") : wZgCypW2;
    }

    public final uuPICx5l LyrUgTu(long j, uuPICx5l uupicx5l) {
        Object QVd7WzeM2;
        aUIWPV auiwpv;
        uuPICx5l uupicx5l2 = ECAT2t.f6rOkeW;
        sDqb1 sdqb1 = sDqb1.VqSO4Lt;
        loop0: while (true) {
            QVd7WzeM2 = EffectDef_kg2B870dM.QVd7WzeM(uupicx5l, j, sdqb1);
            if (!EffectDef_kkE67MZZm.qLct9R1Ik(QVd7WzeM2)) {
                LVYjUYW wZgCypW2 = EffectDef_kkE67MZZm.wZgCypW(QVd7WzeM2);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = LyrUgTu;
                    atomicReferenceFieldUpdater.getClass();
                    LVYjUYW lVYjUYW = (LVYjUYW) eRfEIjhl.f6rOkeW.getObjectVolatile(this, LjzdkTaiR);
                    if (lVYjUYW.l844Z >= wZgCypW2.l844Z) {
                        break loop0;
                    }
                    if (!wZgCypW2.yzolvGg()) {
                        break;
                    }
                    if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, lVYjUYW, wZgCypW2)) {
                        if (lVYjUYW.ADIKda()) {
                            lVYjUYW.pCMOplmOO();
                        }
                    } else if (wZgCypW2.ADIKda()) {
                        wZgCypW2.pCMOplmOO();
                    }
                }
            } else {
                break;
            }
        }
        boolean qLct9R1Ik2 = EffectDef_kkE67MZZm.qLct9R1Ik(QVd7WzeM2);
        AtomicLongFieldUpdater atomicLongFieldUpdater = QVd7WzeM;
        if (qLct9R1Ik2) {
            wG8XtF();
            if (uupicx5l.l844Z * ECAT2t.whjgU < atomicLongFieldUpdater.get(this)) {
                uupicx5l.whjgU();
                return null;
            }
        } else {
            uuPICx5l uupicx5l3 = (uuPICx5l) EffectDef_kkE67MZZm.wZgCypW(QVd7WzeM2);
            long j2 = uupicx5l3.l844Z;
            if (j2 <= j) {
                return uupicx5l3;
            }
            long j3 = ECAT2t.whjgU * j2;
            while (true) {
                long j4 = AAWjF6fH.get(this);
                long j5 = 1152921504606846975L & j4;
                if (j5 >= j3) {
                    auiwpv = this;
                    break;
                }
                auiwpv = this;
                if (AAWjF6fH.compareAndSet(auiwpv, j4, (((int) (j4 >> 60)) << 60) + j5)) {
                    break;
                }
                this = auiwpv;
            }
            if (j2 * ECAT2t.whjgU < atomicLongFieldUpdater.get(auiwpv)) {
                uupicx5l3.whjgU();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Nz1TwXGk(uuPICx5l uupicx5l, int i, long j, ZoQjxgQI zoQjxgQI) {
        XAqyFxuJt xAqyFxuJt;
        int i2;
        HE9oo0 hE9oo0;
        uuPICx5l uupicx5l2;
        if (zoQjxgQI instanceof XAqyFxuJt) {
            xAqyFxuJt = (XAqyFxuJt) zoQjxgQI;
            int i3 = xAqyFxuJt.QVd7WzeM;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                xAqyFxuJt.QVd7WzeM = i3 - Integer.MIN_VALUE;
                Object obj = xAqyFxuJt.ADIKda;
                i2 = xAqyFxuJt.QVd7WzeM;
                if (i2 != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    xAqyFxuJt.QVd7WzeM = 1;
                    PoseTrack_fPHcPXCO A05T2PMh = EffectDef_ts0.A05T2PMh(EffectDef_ahYTF0COw.HyZdy(xAqyFxuJt));
                    try {
                        sKDocH skdoch = new sKDocH(A05T2PMh);
                        Object nxY6Wnl = nxY6Wnl(uupicx5l, i, j, skdoch);
                        if (nxY6Wnl == ECAT2t.yzolvGg) {
                            skdoch.f6rOkeW(uupicx5l, i);
                        } else {
                            if (nxY6Wnl == ECAT2t.wZgCypW) {
                                if (j < O6GpiiET()) {
                                    uupicx5l.whjgU();
                                }
                                uuPICx5l uupicx5l3 = (uuPICx5l) wZgCypW.get(this);
                                while (true) {
                                    if (efpUr()) {
                                        A05T2PMh.resumeWith(new HE9oo0(new yRTrTC(wZgCypW())));
                                        break;
                                    }
                                    long andIncrement = QVd7WzeM.getAndIncrement(this);
                                    long j2 = ECAT2t.whjgU;
                                    long j3 = andIncrement / j2;
                                    int i4 = (int) (andIncrement % j2);
                                    if (uupicx5l3.l844Z != j3) {
                                        uuPICx5l yzolvGg2 = yzolvGg(j3, uupicx5l3);
                                        if (yzolvGg2 != null) {
                                            uupicx5l2 = yzolvGg2;
                                        }
                                    } else {
                                        uupicx5l2 = uupicx5l3;
                                    }
                                    Object nxY6Wnl2 = nxY6Wnl(uupicx5l2, i4, andIncrement, skdoch);
                                    uuPICx5l uupicx5l4 = uupicx5l2;
                                    if (nxY6Wnl2 == ECAT2t.yzolvGg) {
                                        skdoch.f6rOkeW(uupicx5l4, i4);
                                        break;
                                    }
                                    if (nxY6Wnl2 == ECAT2t.wZgCypW) {
                                        if (andIncrement < O6GpiiET()) {
                                            uupicx5l4.whjgU();
                                        }
                                        uupicx5l3 = uupicx5l4;
                                    } else {
                                        if (nxY6Wnl2 == ECAT2t.LyrUgTu) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        uupicx5l4.whjgU();
                                        hE9oo0 = new HE9oo0(nxY6Wnl2);
                                    }
                                }
                            } else {
                                uupicx5l.whjgU();
                                hE9oo0 = new HE9oo0(nxY6Wnl);
                            }
                            A05T2PMh.YjE2wtb2(hE9oo0, null);
                        }
                        obj = A05T2PMh.VqSO4Lt();
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (obj == chvqd) {
                            return chvqd;
                        }
                    } catch (Throwable th) {
                        A05T2PMh.nccOKIk2y();
                        throw th;
                    }
                } else {
                    if (i2 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return ((HE9oo0) obj).f6rOkeW;
            }
        }
        xAqyFxuJt = new XAqyFxuJt(this, zoQjxgQI);
        Object obj2 = xAqyFxuJt.ADIKda;
        i2 = xAqyFxuJt.QVd7WzeM;
        if (i2 != 0) {
        }
        return ((HE9oo0) obj2).f6rOkeW;
    }

    public final long O6GpiiET() {
        return AAWjF6fH.get(this) & 1152921504606846975L;
    }

    public final void QVd7WzeM() {
        aUIWPV auiwpv;
        if (wDcZsq()) {
            return;
        }
        K9OlLG.getClass();
        uuPICx5l uupicx5l = (uuPICx5l) eRfEIjhl.f6rOkeW.getObjectVolatile(this, rGxYDgGQl);
        loop0: while (true) {
            long andIncrement = ETXmI.getAndIncrement(this);
            long j = ECAT2t.whjgU;
            long j2 = andIncrement / j;
            if (this.O6GpiiET() <= andIncrement) {
                if (uupicx5l.l844Z < j2 && uupicx5l.ul9uLJUM() != null) {
                    this.JDp16(j2, uupicx5l);
                }
                LjzdkTaiR(this);
                return;
            }
            auiwpv = this;
            if (uupicx5l.l844Z != j2) {
                uuPICx5l ETXmI2 = auiwpv.ETXmI(j2, uupicx5l, andIncrement);
                if (ETXmI2 == null) {
                    continue;
                    this = auiwpv;
                } else {
                    uupicx5l = ETXmI2;
                }
            }
            int i = (int) (andIncrement % j);
            Object wZgCypW2 = uupicx5l.wZgCypW(i);
            boolean Ads_z = wZgCypW2 instanceof hObgKq;
            AtomicLongFieldUpdater atomicLongFieldUpdater = QVd7WzeM;
            if (!Ads_z || andIncrement < atomicLongFieldUpdater.get(auiwpv) || !uupicx5l.LyrUgTu(wZgCypW2, i, ECAT2t.HFMOOd6dn)) {
                while (true) {
                    Object wZgCypW3 = uupicx5l.wZgCypW(i);
                    if (!(wZgCypW3 instanceof hObgKq)) {
                        if (wZgCypW3 != ECAT2t.AAWjF6fH) {
                            if (wZgCypW3 != null) {
                                if (wZgCypW3 == ECAT2t.ul9uLJUM || wZgCypW3 == ECAT2t.pCMOplmOO || wZgCypW3 == ECAT2t.ADIKda || wZgCypW3 == ECAT2t.QVd7WzeM || wZgCypW3 == ECAT2t.ETXmI) {
                                    break loop0;
                                } else if (wZgCypW3 != ECAT2t.UgSSdblux) {
                                    Analytics_hLre3N.QVd7WzeM(wZgCypW3, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (uupicx5l.LyrUgTu(wZgCypW3, i, ECAT2t.l844Z)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < atomicLongFieldUpdater.get(auiwpv)) {
                        if (uupicx5l.LyrUgTu(wZgCypW3, i, new QhxRGREh((hObgKq) wZgCypW3))) {
                            break loop0;
                        }
                    } else if (uupicx5l.LyrUgTu(wZgCypW3, i, ECAT2t.HFMOOd6dn)) {
                        if (HyZdy(wZgCypW3)) {
                            uupicx5l.qLct9R1Ik(i, ECAT2t.ul9uLJUM);
                            break;
                        } else {
                            uupicx5l.qLct9R1Ik(i, ECAT2t.AAWjF6fH);
                            uupicx5l.ETXmI();
                        }
                    }
                }
                LjzdkTaiR(auiwpv);
            } else if (HyZdy(wZgCypW2)) {
                uupicx5l.qLct9R1Ik(i, ECAT2t.ul9uLJUM);
                break;
            } else {
                uupicx5l.qLct9R1Ik(i, ECAT2t.AAWjF6fH);
                uupicx5l.ETXmI();
                LjzdkTaiR(auiwpv);
            }
            this = auiwpv;
        }
        LjzdkTaiR(auiwpv);
    }

    public final boolean UgSSdblux(long j) {
        return j < ETXmI.get(this) || j < QVd7WzeM.get(this) + ((long) this.ADIKda);
    }

    @Override // defpackage.A9rhusi3U
    public final Object VqSO4Lt(ml5g8EE ml5g8ee) {
        return lfEweIeJ(this, ml5g8ee);
    }

    public boolean YjE2wtb2() {
        return false;
    }

    public final boolean efpUr() {
        return nccOKIk2y(AAWjF6fH.get(this), true);
    }

    @Override // defpackage.A9rhusi3U
    public final void f6rOkeW(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        pCMOplmOO(cancellationException, true);
    }

    @Override // defpackage.A9rhusi3U
    public final HbTBl iterator() {
        return new HbTBl(this);
    }

    public final boolean jFnKp(Object obj, Object obj2) {
        if (obj instanceof sKDocH) {
            return ECAT2t.f6rOkeW(((sKDocH) obj).ADIKda, new HE9oo0(obj2), null);
        }
        if (!(obj instanceof HbTBl)) {
            if (obj instanceof Neb3bh) {
                return ECAT2t.f6rOkeW((Neb3bh) obj, obj2, null);
            }
            Analytics_hLre3N.QVd7WzeM(obj, "Unexpected receiver type: ");
            return false;
        }
        HbTBl hbTBl = (HbTBl) obj;
        PoseTrack_fPHcPXCO fphcpxco = hbTBl.AAWjF6fH;
        fphcpxco.getClass();
        hbTBl.AAWjF6fH = null;
        hbTBl.ADIKda = obj2;
        Boolean bool = Boolean.TRUE;
        hbTBl.QVd7WzeM.getClass();
        return ECAT2t.f6rOkeW(fphcpxco, bool, null);
    }

    public final void kYyJL6z() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objectVolatile;
        do {
            atomicReferenceFieldUpdater = qLct9R1Ik;
            atomicReferenceFieldUpdater.getClass();
            objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, O6GpiiET);
        } while (!v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, objectVolatile == null ? ECAT2t.VqSO4Lt : ECAT2t.qLct9R1Ik));
        if (objectVolatile == null) {
            return;
        }
        GLRender_Nah0nt.QVd7WzeM(1, objectVolatile);
        ((dLG4I) objectVolatile).invoke(wZgCypW());
    }

    @Override // defpackage.A9rhusi3U
    public final Object l844Z() {
        uuPICx5l uupicx5l;
        AtomicLongFieldUpdater atomicLongFieldUpdater = QVd7WzeM;
        long j = atomicLongFieldUpdater.get(this);
        long j2 = AAWjF6fH.get(this);
        if (nccOKIk2y(j2, true)) {
            return new yRTrTC(wZgCypW());
        }
        long j3 = j2 & 1152921504606846975L;
        pwbvDoc pwbvdoc = HE9oo0.whjgU;
        if (j >= j3) {
            return pwbvdoc;
        }
        Object obj = ECAT2t.QVd7WzeM;
        wZgCypW.getClass();
        uuPICx5l uupicx5l2 = (uuPICx5l) eRfEIjhl.f6rOkeW.getObjectVolatile(this, v1apS);
        while (!this.efpUr()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = ECAT2t.whjgU;
            long j5 = andIncrement / j4;
            int i = (int) (andIncrement % j4);
            if (uupicx5l2.l844Z != j5) {
                uuPICx5l yzolvGg2 = this.yzolvGg(j5, uupicx5l2);
                if (yzolvGg2 == null) {
                    continue;
                } else {
                    uupicx5l = yzolvGg2;
                }
            } else {
                uupicx5l = uupicx5l2;
            }
            aUIWPV auiwpv = this;
            Object nxY6Wnl = auiwpv.nxY6Wnl(uupicx5l, i, andIncrement, obj);
            uupicx5l2 = uupicx5l;
            if (nxY6Wnl == ECAT2t.yzolvGg) {
                hObgKq hobgkq = obj instanceof hObgKq ? (hObgKq) obj : null;
                if (hobgkq != null) {
                    hobgkq.f6rOkeW(uupicx5l2, i);
                }
                auiwpv.udFZ2CUi(andIncrement);
                uupicx5l2.ETXmI();
                return pwbvdoc;
            }
            if (nxY6Wnl != ECAT2t.wZgCypW) {
                if (nxY6Wnl != ECAT2t.LyrUgTu) {
                    uupicx5l2.whjgU();
                    return nxY6Wnl;
                }
                Analytics_xd5R7wH.UgSSdblux("unexpected");
                return null;
            }
            if (andIncrement < auiwpv.O6GpiiET()) {
                uupicx5l2.whjgU();
            }
            this = auiwpv;
        }
        return new yRTrTC(this.wZgCypW());
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x00a3, code lost:
    
        r10 = (defpackage.uuPICx5l) r10.UgSSdblux();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean nccOKIk2y(long j, boolean Ads_z) {
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            if (i == 2) {
                ADIKda(j & 1152921504606846975L);
                if (!Ads_z || !v1apS()) {
                }
            } else {
                if (i != 3) {
                    MLInfer_w0AmcI.UgSSdblux(lwH0w.pCMOplmOO(i, "unexpected close status: "));
                    return false;
                }
                uuPICx5l ADIKda = ADIKda(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i2 = ECAT2t.whjgU - 1;
                    while (true) {
                        if (-1 >= i2) {
                            break;
                        }
                        long j2 = (ADIKda.l844Z * ECAT2t.whjgU) + i2;
                        while (true) {
                            Object wZgCypW2 = ADIKda.wZgCypW(i2);
                            if (wZgCypW2 == ECAT2t.ADIKda) {
                                break loop0;
                            }
                            ba1 ba1Var = ECAT2t.ul9uLJUM;
                            AtomicLongFieldUpdater atomicLongFieldUpdater = QVd7WzeM;
                            if (wZgCypW2 == ba1Var) {
                                if (j2 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (ADIKda.LyrUgTu(wZgCypW2, i2, ECAT2t.ETXmI)) {
                                    ADIKda.VqSO4Lt(i2, null);
                                    ADIKda.ETXmI();
                                    break;
                                }
                            } else if (wZgCypW2 != ECAT2t.l844Z && wZgCypW2 != null) {
                                if (!(wZgCypW2 instanceof hObgKq) && !(wZgCypW2 instanceof QhxRGREh)) {
                                    ba1 ba1Var2 = ECAT2t.HFMOOd6dn;
                                    if (wZgCypW2 == ba1Var2 || wZgCypW2 == ECAT2t.UgSSdblux) {
                                        break loop0;
                                    }
                                    if (wZgCypW2 != ba1Var2) {
                                        break;
                                    }
                                } else {
                                    if (j2 < atomicLongFieldUpdater.get(this)) {
                                        break loop0;
                                    }
                                    hObgKq hobgkq = wZgCypW2 instanceof QhxRGREh ? ((QhxRGREh) wZgCypW2).f6rOkeW : (hObgKq) wZgCypW2;
                                    if (ADIKda.LyrUgTu(wZgCypW2, i2, ECAT2t.ETXmI)) {
                                        obj = EffectDef_P7QN3tBz.BeCsUfuE(obj, hobgkq);
                                        ADIKda.VqSO4Lt(i2, null);
                                        ADIKda.ETXmI();
                                        break;
                                    }
                                }
                            } else if (ADIKda.LyrUgTu(wZgCypW2, i2, ECAT2t.ETXmI)) {
                                ADIKda.ETXmI();
                                break;
                            }
                        }
                        i2--;
                    }
                } while (ADIKda != null);
                if (obj != null) {
                    if (obj instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) obj;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            IexGxNR((hObgKq) arrayList.get(size), false);
                        }
                    } else {
                        IexGxNR((hObgKq) obj, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final Object nxY6Wnl(uuPICx5l uupicx5l, int i, long j, Object obj) {
        Object wZgCypW2 = uupicx5l.wZgCypW(i);
        AtomicReferenceArray atomicReferenceArray = uupicx5l.pCMOplmOO;
        AtomicLongFieldUpdater atomicLongFieldUpdater = AAWjF6fH;
        if (wZgCypW2 == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return ECAT2t.LyrUgTu;
                }
                if (uupicx5l.LyrUgTu(wZgCypW2, i, obj)) {
                    QVd7WzeM();
                    return ECAT2t.yzolvGg;
                }
            }
        } else if (wZgCypW2 == ECAT2t.ul9uLJUM && uupicx5l.LyrUgTu(wZgCypW2, i, ECAT2t.ADIKda)) {
            QVd7WzeM();
            Object obj2 = atomicReferenceArray.get(i * 2);
            uupicx5l.VqSO4Lt(i, null);
            return obj2;
        }
        while (true) {
            Object wZgCypW3 = uupicx5l.wZgCypW(i);
            if (wZgCypW3 == null || wZgCypW3 == ECAT2t.l844Z) {
                if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (uupicx5l.LyrUgTu(wZgCypW3, i, ECAT2t.pCMOplmOO)) {
                        QVd7WzeM();
                        return ECAT2t.wZgCypW;
                    }
                } else {
                    if (obj == null) {
                        return ECAT2t.LyrUgTu;
                    }
                    if (uupicx5l.LyrUgTu(wZgCypW3, i, obj)) {
                        QVd7WzeM();
                        return ECAT2t.yzolvGg;
                    }
                }
            } else {
                if (wZgCypW3 != ECAT2t.ul9uLJUM) {
                    ba1 ba1Var = ECAT2t.AAWjF6fH;
                    if (wZgCypW3 != ba1Var && wZgCypW3 != ECAT2t.pCMOplmOO) {
                        if (wZgCypW3 == ECAT2t.ETXmI) {
                            QVd7WzeM();
                            return ECAT2t.wZgCypW;
                        }
                        if (wZgCypW3 != ECAT2t.HFMOOd6dn && uupicx5l.LyrUgTu(wZgCypW3, i, ECAT2t.UgSSdblux)) {
                            boolean Ads_z = wZgCypW3 instanceof QhxRGREh;
                            if (Ads_z) {
                                wZgCypW3 = ((QhxRGREh) wZgCypW3).f6rOkeW;
                            }
                            if (HyZdy(wZgCypW3)) {
                                uupicx5l.qLct9R1Ik(i, ECAT2t.ADIKda);
                                QVd7WzeM();
                                Object obj3 = atomicReferenceArray.get(i * 2);
                                uupicx5l.VqSO4Lt(i, null);
                                return obj3;
                            }
                            uupicx5l.qLct9R1Ik(i, ba1Var);
                            uupicx5l.ETXmI();
                            if (Ads_z) {
                                QVd7WzeM();
                            }
                            return ECAT2t.wZgCypW;
                        }
                    }
                    return ECAT2t.wZgCypW;
                }
                if (uupicx5l.LyrUgTu(wZgCypW3, i, ECAT2t.ADIKda)) {
                    QVd7WzeM();
                    Object obj4 = atomicReferenceArray.get(i * 2);
                    uupicx5l.VqSO4Lt(i, null);
                    return obj4;
                }
            }
        }
    }

    public final boolean pCMOplmOO(Throwable th, boolean Ads_z) {
        aUIWPV auiwpv;
        long j;
        long j2;
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = AAWjF6fH;
        if (Ads_z) {
            while (true) {
                long j4 = atomicLongFieldUpdater.get(this);
                if (((int) (j4 >> 60)) != 0) {
                    break;
                }
                uuPICx5l uupicx5l = ECAT2t.f6rOkeW;
                auiwpv = this;
                if (atomicLongFieldUpdater.compareAndSet(auiwpv, j4, (j4 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                this = auiwpv;
            }
        }
        auiwpv = this;
        boolean u7AVZt5 = v9PYFr2V.u7AVZt5(VqSO4Lt, auiwpv, ECAT2t.rj2oTU, th);
        if (Ads_z) {
            do {
                j3 = atomicLongFieldUpdater.get(auiwpv);
            } while (!atomicLongFieldUpdater.compareAndSet(auiwpv, j3, 3458764513820540928L + (j3 & 1152921504606846975L)));
        } else {
            do {
                j = atomicLongFieldUpdater.get(auiwpv);
                int i = (int) (j >> 60);
                if (i == 0) {
                    j2 = (j & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = (j & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(auiwpv, j, j2));
        }
        auiwpv.wG8XtF();
        if (u7AVZt5) {
            auiwpv.kYyJL6z();
        }
        return u7AVZt5;
    }

    @Override // defpackage.CvKsq
    public Object qLct9R1Ik(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = AAWjF6fH;
        boolean Ads_z = false;
        long j = 1152921504606846975L;
        boolean z2 = nccOKIk2y(atomicLongFieldUpdater.get(this), false) ? false : !UgSSdblux(r1 & 1152921504606846975L);
        pwbvDoc pwbvdoc = HE9oo0.whjgU;
        if (z2) {
            return pwbvdoc;
        }
        y71 y71Var = ECAT2t.AAWjF6fH;
        LyrUgTu.getClass();
        uuPICx5l uupicx5l = (uuPICx5l) eRfEIjhl.f6rOkeW.getObjectVolatile(this, LjzdkTaiR);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = andIncrement & j;
            boolean nccOKIk2y = nccOKIk2y(andIncrement, Ads_z);
            int i = ECAT2t.whjgU;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (uupicx5l.l844Z != j4) {
                uuPICx5l LyrUgTu2 = LyrUgTu(j4, uupicx5l);
                if (LyrUgTu2 != null) {
                    uupicx5l = LyrUgTu2;
                } else {
                    if (nccOKIk2y) {
                        return new yRTrTC(rGxYDgGQl());
                    }
                    Ads_z = false;
                    j = 1152921504606846975L;
                }
            }
            int ezDzCv6 = ezDzCv6(this, uupicx5l, i2, obj, j2, y71Var, nccOKIk2y);
            RHta768t rHta768t = RHta768t.f6rOkeW;
            if (ezDzCv6 == 0) {
                uupicx5l.whjgU();
                return rHta768t;
            }
            if (ezDzCv6 == 1) {
                return rHta768t;
            }
            if (ezDzCv6 == 2) {
                if (nccOKIk2y) {
                    uupicx5l.ETXmI();
                    return new yRTrTC(rGxYDgGQl());
                }
                hObgKq hobgkq = y71Var instanceof hObgKq ? (hObgKq) y71Var : null;
                if (hobgkq != null) {
                    hobgkq.f6rOkeW(uupicx5l, i2 + i);
                }
                uupicx5l.ETXmI();
                return pwbvdoc;
            }
            if (ezDzCv6 == 3) {
                Analytics_xd5R7wH.UgSSdblux("unexpected");
                return null;
            }
            if (ezDzCv6 == 4) {
                if (j2 < QVd7WzeM.get(this)) {
                    uupicx5l.whjgU();
                }
                return new yRTrTC(rGxYDgGQl());
            }
            if (ezDzCv6 == 5) {
                uupicx5l.whjgU();
            }
            Ads_z = false;
            j = 1152921504606846975L;
        }
    }

    public final Object rDKpR1(Skjdi skjdi, Object obj) {
        PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(skjdi));
        fphcpxco.rj2oTU();
        fphcpxco.resumeWith(new DataModel_QTFpCLH(rGxYDgGQl()));
        Object VqSO4Lt2 = fphcpxco.VqSO4Lt();
        return VqSO4Lt2 == cHVQD.ADIKda ? VqSO4Lt2 : RHta768t.f6rOkeW;
    }

    public final Throwable rGxYDgGQl() {
        Throwable wZgCypW2 = wZgCypW();
        return wZgCypW2 == null ? new s7BUR("Channel was closed") : wZgCypW2;
    }

    @Override // defpackage.A9rhusi3U
    public final Object rj2oTU(m1sdIict m1sdiict) {
        return j8bBm6Bc(this, m1sdiict);
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x01a7, code lost:
    
        r15 = r8;
        r3 = (defpackage.uuPICx5l) r3.ul9uLJUM();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01af, code lost:
    
        if (r3 != null) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        int i;
        String str;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (AAWjF6fH.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.ADIKda + ',');
        sb.append("data=[");
        wZgCypW.getClass();
        Unsafe unsafe = eRfEIjhl.f6rOkeW;
        int i3 = 0;
        LyrUgTu.getClass();
        Object objectVolatile = unsafe.getObjectVolatile(this, LjzdkTaiR);
        int i4 = 1;
        K9OlLG.getClass();
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(unsafe.getObjectVolatile(this, v1apS), objectVolatile, unsafe.getObjectVolatile(this, rGxYDgGQl));
        ArrayList arrayList = new ArrayList();
        for (Object obj : w1oFEcp8) {
            if (((uuPICx5l) obj) != ECAT2t.f6rOkeW) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((uuPICx5l) next).l844Z;
            do {
                Object next2 = it.next();
                long j2 = ((uuPICx5l) next2).l844Z;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        uuPICx5l uupicx5l = (uuPICx5l) next;
        long j3 = QVd7WzeM.get(this);
        long O6GpiiET2 = O6GpiiET();
        loop2: while (true) {
            int i5 = ECAT2t.whjgU;
            int i6 = i3;
            while (true) {
                if (i6 >= i5) {
                    break;
                }
                i = i4;
                long j4 = (uupicx5l.l844Z * ECAT2t.whjgU) + i6;
                if (j4 >= O6GpiiET2 && j4 >= j3) {
                    break loop2;
                }
                Object wZgCypW2 = uupicx5l.wZgCypW(i6);
                Object obj2 = uupicx5l.pCMOplmOO.get(i6 * 2);
                if (wZgCypW2 instanceof Neb3bh) {
                    str = (j4 >= j3 || j4 < O6GpiiET2) ? (j4 >= O6GpiiET2 || j4 < j3) ? "cont" : "send" : "receive";
                } else if (wZgCypW2 instanceof sKDocH) {
                    str = "receiveCatching";
                } else if (wZgCypW2 instanceof QhxRGREh) {
                    str = "EB(" + wZgCypW2 + ')';
                } else if (EffectDef_kpF3wsvz.efpUr(wZgCypW2, ECAT2t.UgSSdblux) || EffectDef_kpF3wsvz.efpUr(wZgCypW2, ECAT2t.HFMOOd6dn)) {
                    str = "resuming_sender";
                } else {
                    if (wZgCypW2 != null && !wZgCypW2.equals(ECAT2t.l844Z) && !wZgCypW2.equals(ECAT2t.ADIKda) && !wZgCypW2.equals(ECAT2t.pCMOplmOO) && !wZgCypW2.equals(ECAT2t.QVd7WzeM) && !wZgCypW2.equals(ECAT2t.AAWjF6fH) && !wZgCypW2.equals(ECAT2t.ETXmI)) {
                        str = wZgCypW2.toString();
                    }
                    i6++;
                    i4 = i;
                }
                if (obj2 != null) {
                    sb.append("(" + str + ',' + obj2 + "),");
                } else {
                    sb.append(str + ',');
                }
                i6++;
                i4 = i;
            }
            i4 = i;
            i3 = 0;
        }
        if (FrFCZD.WfEYtijf(sb) == ',') {
            sb.deleteCharAt(sb.length() - i).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    public final void u7AVZt5(lhl4S1Q4 lhl4s1q4) {
        ba1 ba1Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = qLct9R1Ik;
        if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, null, lhl4s1q4)) {
            return;
        }
        do {
            Object objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, O6GpiiET);
            ba1Var = ECAT2t.VqSO4Lt;
            if (objectVolatile != ba1Var) {
                if (objectVolatile == ECAT2t.qLct9R1Ik) {
                    Analytics_xd5R7wH.UgSSdblux("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    Analytics_hLre3N.QVd7WzeM(objectVolatile, "Another handler Net_is already registered: ");
                    return;
                }
            }
        } while (!v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, ba1Var, ECAT2t.qLct9R1Ik));
        lhl4s1q4.invoke(wZgCypW());
    }

    public final void udFZ2CUi(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        aUIWPV auiwpv = this;
        if (auiwpv.wDcZsq()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = ETXmI;
            if (atomicLongFieldUpdater.get(auiwpv) > j) {
                break;
            } else {
                auiwpv = this;
            }
        }
        int i = ECAT2t.ezDzCv6;
        int i2 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = yzolvGg;
            if (i2 < i) {
                long j2 = atomicLongFieldUpdater.get(auiwpv);
                if (j2 == (4611686018427387903L & atomicLongFieldUpdater2.get(auiwpv)) && j2 == atomicLongFieldUpdater.get(auiwpv)) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    long j3 = atomicLongFieldUpdater2.get(auiwpv);
                    if (atomicLongFieldUpdater2.compareAndSet(auiwpv, j3, (j3 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        auiwpv = this;
                    }
                }
                while (true) {
                    long j4 = atomicLongFieldUpdater.get(auiwpv);
                    long j5 = atomicLongFieldUpdater2.get(auiwpv);
                    long j6 = j5 & 4611686018427387903L;
                    boolean Ads_z = (j5 & 4611686018427387904L) != 0;
                    if (j4 == j6 && j4 == atomicLongFieldUpdater.get(auiwpv)) {
                        break;
                    }
                    if (Ads_z) {
                        auiwpv = this;
                    } else {
                        auiwpv = this;
                        atomicLongFieldUpdater2.compareAndSet(auiwpv, j5, 4611686018427387904L + j6);
                    }
                }
                while (true) {
                    long j7 = atomicLongFieldUpdater2.get(auiwpv);
                    if (atomicLongFieldUpdater2.compareAndSet(auiwpv, j7, j7 & 4611686018427387903L)) {
                        return;
                    } else {
                        auiwpv = this;
                    }
                }
            }
        }
    }

    @Override // defpackage.CvKsq
    public Object ul9uLJUM(Skjdi skjdi, Object obj) {
        return BeCsUfuE(this, obj, skjdi);
    }

    public final boolean v1apS() {
        while (true) {
            wZgCypW.getClass();
            Unsafe unsafe = eRfEIjhl.f6rOkeW;
            long j = v1apS;
            uuPICx5l uupicx5l = (uuPICx5l) unsafe.getObjectVolatile(this, j);
            AtomicLongFieldUpdater atomicLongFieldUpdater = QVd7WzeM;
            long j2 = atomicLongFieldUpdater.get(this);
            if (O6GpiiET() <= j2) {
                return false;
            }
            long j3 = ECAT2t.whjgU;
            long j4 = j2 / j3;
            if (uupicx5l.l844Z == j4 || (uupicx5l = yzolvGg(j4, uupicx5l)) != null) {
                uupicx5l.whjgU();
                int i = (int) (j2 % j3);
                while (true) {
                    Object wZgCypW2 = uupicx5l.wZgCypW(i);
                    if (wZgCypW2 == null || wZgCypW2 == ECAT2t.l844Z) {
                        if (uupicx5l.LyrUgTu(wZgCypW2, i, ECAT2t.pCMOplmOO)) {
                            QVd7WzeM();
                            break;
                        }
                    } else {
                        if (wZgCypW2 == ECAT2t.ul9uLJUM) {
                            return true;
                        }
                        if (wZgCypW2 != ECAT2t.AAWjF6fH && wZgCypW2 != ECAT2t.ETXmI && wZgCypW2 != ECAT2t.ADIKda && wZgCypW2 != ECAT2t.pCMOplmOO) {
                            if (wZgCypW2 == ECAT2t.HFMOOd6dn) {
                                return true;
                            }
                            if (wZgCypW2 != ECAT2t.UgSSdblux && j2 == atomicLongFieldUpdater.get(this)) {
                                return true;
                            }
                        }
                    }
                }
                QVd7WzeM.compareAndSet(this, j2, j2 + 1);
            } else if (((uuPICx5l) unsafe.getObjectVolatile(this, j)).l844Z < j4) {
                return false;
            }
        }
    }

    public final int vnhhF08tq(uuPICx5l uupicx5l, int i, Object obj, long j, Object obj2, boolean Ads_z) {
        while (true) {
            Object wZgCypW2 = uupicx5l.wZgCypW(i);
            if (wZgCypW2 == null) {
                if (!UgSSdblux(j) || Ads_z) {
                    if (Ads_z) {
                        if (uupicx5l.LyrUgTu(null, i, ECAT2t.AAWjF6fH)) {
                            uupicx5l.ETXmI();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (uupicx5l.LyrUgTu(null, i, obj2)) {
                            return 2;
                        }
                    }
                } else if (uupicx5l.LyrUgTu(null, i, ECAT2t.ul9uLJUM)) {
                    break;
                }
            } else {
                if (wZgCypW2 != ECAT2t.l844Z) {
                    ba1 ba1Var = ECAT2t.QVd7WzeM;
                    if (wZgCypW2 == ba1Var) {
                        uupicx5l.VqSO4Lt(i, null);
                        return 5;
                    }
                    if (wZgCypW2 == ECAT2t.pCMOplmOO) {
                        uupicx5l.VqSO4Lt(i, null);
                        return 5;
                    }
                    if (wZgCypW2 == ECAT2t.ETXmI) {
                        uupicx5l.VqSO4Lt(i, null);
                        wG8XtF();
                        return 4;
                    }
                    uupicx5l.VqSO4Lt(i, null);
                    if (wZgCypW2 instanceof QhxRGREh) {
                        wZgCypW2 = ((QhxRGREh) wZgCypW2).f6rOkeW;
                    }
                    if (jFnKp(wZgCypW2, obj)) {
                        uupicx5l.qLct9R1Ik(i, ECAT2t.ADIKda);
                        return 0;
                    }
                    if (uupicx5l.pCMOplmOO.getAndSet((i * 2) + 1, ba1Var) != ba1Var) {
                        uupicx5l.K9OlLG(i, true);
                    }
                    return 5;
                }
                if (uupicx5l.LyrUgTu(wZgCypW2, i, ECAT2t.ul9uLJUM)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final boolean wDcZsq() {
        long j = ETXmI.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    public final boolean wG8XtF() {
        return nccOKIk2y(AAWjF6fH.get(this), false);
    }

    public final Throwable wZgCypW() {
        VqSO4Lt.getClass();
        return (Throwable) eRfEIjhl.f6rOkeW.getObjectVolatile(this, rj2oTU);
    }

    public final uuPICx5l yzolvGg(long j, uuPICx5l uupicx5l) {
        Object QVd7WzeM2;
        aUIWPV auiwpv;
        uuPICx5l uupicx5l2 = ECAT2t.f6rOkeW;
        sDqb1 sdqb1 = sDqb1.VqSO4Lt;
        loop0: while (true) {
            QVd7WzeM2 = EffectDef_kg2B870dM.QVd7WzeM(uupicx5l, j, sdqb1);
            if (!EffectDef_kkE67MZZm.qLct9R1Ik(QVd7WzeM2)) {
                LVYjUYW wZgCypW2 = EffectDef_kkE67MZZm.wZgCypW(QVd7WzeM2);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wZgCypW;
                    atomicReferenceFieldUpdater.getClass();
                    LVYjUYW lVYjUYW = (LVYjUYW) eRfEIjhl.f6rOkeW.getObjectVolatile(this, v1apS);
                    if (lVYjUYW.l844Z >= wZgCypW2.l844Z) {
                        break loop0;
                    }
                    if (!wZgCypW2.yzolvGg()) {
                        break;
                    }
                    if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, lVYjUYW, wZgCypW2)) {
                        if (lVYjUYW.ADIKda()) {
                            lVYjUYW.pCMOplmOO();
                        }
                    } else if (wZgCypW2.ADIKda()) {
                        wZgCypW2.pCMOplmOO();
                    }
                }
            } else {
                break;
            }
        }
        if (EffectDef_kkE67MZZm.qLct9R1Ik(QVd7WzeM2)) {
            wG8XtF();
            if (uupicx5l.l844Z * ECAT2t.whjgU < O6GpiiET()) {
                uupicx5l.whjgU();
                return null;
            }
        } else {
            uuPICx5l uupicx5l3 = (uuPICx5l) EffectDef_kkE67MZZm.wZgCypW(QVd7WzeM2);
            long j2 = uupicx5l3.l844Z;
            if (!wDcZsq() && j <= ETXmI.get(this) / ECAT2t.whjgU) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = K9OlLG;
                    atomicReferenceFieldUpdater2.getClass();
                    LVYjUYW lVYjUYW2 = (LVYjUYW) eRfEIjhl.f6rOkeW.getObjectVolatile(this, rGxYDgGQl);
                    if (lVYjUYW2.l844Z >= j2 || !uupicx5l3.yzolvGg()) {
                        break;
                    }
                    if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater2, this, lVYjUYW2, uupicx5l3)) {
                        if (lVYjUYW2.ADIKda()) {
                            lVYjUYW2.pCMOplmOO();
                        }
                    } else if (uupicx5l3.ADIKda()) {
                        uupicx5l3.pCMOplmOO();
                    }
                }
            }
            if (j2 <= j) {
                return uupicx5l3;
            }
            long j3 = j2 * ECAT2t.whjgU;
            while (true) {
                long j4 = QVd7WzeM.get(this);
                if (j4 >= j3) {
                    auiwpv = this;
                    break;
                }
                auiwpv = this;
                if (QVd7WzeM.compareAndSet(auiwpv, j4, j3)) {
                    break;
                }
                this = auiwpv;
            }
            if (j2 * ECAT2t.whjgU < auiwpv.O6GpiiET()) {
                uupicx5l3.whjgU();
            }
        }
        return null;
    }
}
