package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class pa0 {
    public final ConcurrentHashMap f6rOkeW = new ConcurrentHashMap();

    /* JADX WARN: Removed duplicated region for block: B:27:0x007e A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:3:0x0001, B:11:0x0019, B:13:0x0028, B:15:0x002e, B:17:0x0037, B:19:0x003f, B:25:0x0050, B:27:0x007e, B:29:0x0088, B:30:0x0090, B:31:0x0097, B:33:0x009d, B:35:0x00a1, B:37:0x00b6, B:38:0x00bf, B:40:0x00c5, B:43:0x00d3, B:46:0x00d9, B:47:0x00eb, B:49:0x00f1, B:52:0x0103, B:55:0x010b, B:67:0x011c, B:70:0x0124, B:73:0x012a, B:76:0x0133, B:85:0x013c, B:88:0x005f, B:89:0x006e), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void f6rOkeW(long j, long j2, int i) {
        int i2;
        ArrayDeque arrayDeque;
        Long l;
        try {
            qc qcVar = PoseTrack_tc.PHYknYa;
            g5 g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                if (i == 2) {
                    oa0 oa0Var = new oa0(j, 1);
                    ConcurrentHashMap concurrentHashMap = this.f6rOkeW;
                    ArrayDeque arrayDeque2 = (ArrayDeque) concurrentHashMap.get(oa0Var);
                    if (arrayDeque2 != null && !arrayDeque2.isEmpty()) {
                        arrayDeque2.removeFirst();
                        if (arrayDeque2.isEmpty()) {
                            concurrentHashMap.remove(oa0Var);
                        }
                    }
                    i = 2;
                }
                oa0 oa0Var2 = new oa0(j, i);
                if (i != 0) {
                    if (i == 1) {
                        i2 = ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.G5CK4)).intValue();
                    } else if (i == 2) {
                        i2 = ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.yv9I8)).intValue();
                    } else if (i == 3) {
                        i2 = ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.jdDUde7s)).intValue();
                    }
                    if (i2 > 0) {
                        ConcurrentHashMap concurrentHashMap2 = this.f6rOkeW;
                        ArrayDeque arrayDeque3 = (ArrayDeque) concurrentHashMap2.get(oa0Var2);
                        if (arrayDeque3 == null) {
                            arrayDeque3 = new ArrayDeque();
                            concurrentHashMap2.put(oa0Var2, arrayDeque3);
                        }
                        arrayDeque3.addLast(Long.valueOf(j2));
                        while (arrayDeque3.size() > i2) {
                            arrayDeque3.removeFirst();
                        }
                        whjgU();
                        int intValue = ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ZnK0p)).intValue();
                        if (intValue <= 0) {
                            concurrentHashMap2.clear();
                            return;
                        }
                        while (true) {
                            Iterator it = concurrentHashMap2.values().iterator();
                            int i3 = 0;
                            while (it.hasNext()) {
                                i3 += ((ArrayDeque) it.next()).size();
                            }
                            if (i3 <= intValue) {
                                break;
                            }
                            if (!concurrentHashMap2.isEmpty()) {
                                Long l2 = Long.MAX_VALUE;
                                Map.Entry entry = null;
                                for (Map.Entry entry2 : concurrentHashMap2.entrySet()) {
                                    ArrayDeque arrayDeque4 = (ArrayDeque) entry2.getValue();
                                    if (!arrayDeque4.isEmpty() && (l = (Long) arrayDeque4.peekFirst()) != null && l.longValue() < l2.longValue()) {
                                        entry = entry2;
                                        l2 = l;
                                    }
                                }
                                if (entry != null && (arrayDeque = (ArrayDeque) entry.getValue()) != null && !arrayDeque.isEmpty()) {
                                    arrayDeque.removeFirst();
                                    if (arrayDeque.isEmpty()) {
                                        concurrentHashMap2.remove(entry.getKey());
                                    }
                                }
                            }
                        }
                    }
                }
                i2 = 0;
                if (i2 > 0) {
                }
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0015 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void whjgU() {
        long j;
        h32.YjE2wtb2.QVd7WzeM.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        Iterator it = this.f6rOkeW.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            oa0 oa0Var = (oa0) entry.getKey();
            ArrayDeque arrayDeque = (ArrayDeque) entry.getValue();
            int i = oa0Var.whjgU;
            if (i != 0) {
                if (i == 1) {
                    j = ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Bd21E)).longValue();
                } else if (i == 2) {
                    j = ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BzKHLS36z)).longValue();
                } else if (i == 3) {
                    j = ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.xSiwlC)).longValue();
                }
                if (j == 0) {
                    it.remove();
                    j = 0;
                }
                if (j <= 0) {
                    Iterator it2 = arrayDeque.iterator();
                    while (it2.hasNext() && currentTimeMillis - ((Long) it2.next()).longValue() > j) {
                        it2.remove();
                    }
                    if (arrayDeque.isEmpty()) {
                        it.remove();
                    }
                }
            }
            j = 0;
            if (j == 0) {
            }
            if (j <= 0) {
            }
        }
    }
}
