package defpackage;

import java.Ads_io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class S2zNE {
    public static final gUgBW1mY f6rOkeW = new gUgBW1mY(7);
    public static final LinkedHashMap whjgU = new LinkedHashMap();
    public static final HashSet ezDzCv6 = new HashSet();
    public static final HashMap ul9uLJUM = new HashMap();

    public static void UgSSdblux(String str, ePIJk3pl epijk3pl) {
        str.getClass();
        gUgBW1mY gugbw1my = f6rOkeW;
        gugbw1my.DeqBrqJkz();
        HashMap hashMap = ul9uLJUM;
        try {
            if (epijk3pl == null) {
                hashMap.remove(str);
            } else {
                hashMap.put(str, epijk3pl);
            }
            gugbw1my.A05T2PMh();
        } catch (Throwable th) {
            gugbw1my.A05T2PMh();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00f6 A[Catch: all -> 0x00fa, TRY_ENTER, TryCatch #2 {all -> 0x00fa, blocks: (B:32:0x00f6, B:36:0x00fc), top: B:30:0x00f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fc A[Catch: all -> 0x00fa, TRY_LEAVE, TryCatch #2 {all -> 0x00fa, blocks: (B:32:0x00f6, B:36:0x00fc), top: B:30:0x00f4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ePIJk3pl ezDzCv6(String str) {
        Object qTFpCLH;
        Object qTFpCLH2;
        ePIJk3pl epijk3pl;
        To5tjQ to5tjQ;
        int i;
        HashSet hashSet = ezDzCv6;
        if (str == null) {
            return null;
        }
        gUgBW1mY gugbw1my = f6rOkeW;
        gugbw1my.DeqBrqJkz();
        try {
            LinkedHashMap linkedHashMap = whjgU;
            ePIJk3pl epijk3pl2 = (ePIJk3pl) linkedHashMap.remove(str);
            if (epijk3pl2 != null) {
                linkedHashMap.put(str, epijk3pl2);
                return epijk3pl2;
            }
            if (hashSet.contains(str)) {
                return null;
            }
            try {
                File file = new File(str);
                if (!file.isFile()) {
                    file = null;
                }
                qTFpCLH = file != null ? GQ54eJClC.hnbcH(file) : null;
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = null;
            }
            byte[] bArr = (byte[]) qTFpCLH;
            try {
                if (bArr != null) {
                    try {
                        to5tjQ = new To5tjQ(bArr, 2, (byte) 0);
                    } catch (Throwable th2) {
                        qTFpCLH2 = new DataModel_QTFpCLH(th2);
                    }
                    if (to5tjQ.ul9uLJUM() == 1262899789 && to5tjQ.ul9uLJUM() == 1) {
                        int ul9uLJUM2 = to5tjQ.ul9uLJUM();
                        int ul9uLJUM3 = to5tjQ.ul9uLJUM();
                        int ul9uLJUM4 = to5tjQ.ul9uLJUM();
                        if (ul9uLJUM2 > 0 && ul9uLJUM3 > 0 && ul9uLJUM4 >= 0 && ul9uLJUM2 * ul9uLJUM3 <= 16000000) {
                            long[] jArr = new long[ul9uLJUM4];
                            byte[][] bArr2 = new byte[ul9uLJUM4][];
                            for (int i2 = 0; i2 < ul9uLJUM4; i2++) {
                                jArr[i2] = (to5tjQ.ul9uLJUM() & 4294967295L) | (to5tjQ.ul9uLJUM() << 32);
                                int ul9uLJUM5 = to5tjQ.ul9uLJUM();
                                if (ul9uLJUM5 >= 0) {
                                    int i3 = to5tjQ.QVd7WzeM;
                                    int i4 = i3 + ul9uLJUM5;
                                    byte[] bArr3 = to5tjQ.AAWjF6fH;
                                    if (i4 <= bArr3.length) {
                                        byte[] rinpGNjq6 = vgE25n5N.rinpGNjq6(bArr3, i3, i4);
                                        to5tjQ.QVd7WzeM += ul9uLJUM5;
                                        bArr2[i2] = rinpGNjq6;
                                    }
                                }
                                throw new IndexOutOfBoundsException();
                            }
                            byte[][] bArr4 = new byte[ul9uLJUM4][];
                            for (i = 0; i < ul9uLJUM4; i++) {
                                byte[] bArr5 = bArr2[i];
                                bArr5.getClass();
                                bArr4[i] = bArr5;
                            }
                            qTFpCLH2 = new ePIJk3pl(ul9uLJUM2, ul9uLJUM3, jArr, bArr4);
                            epijk3pl = (ePIJk3pl) (qTFpCLH2 instanceof DataModel_QTFpCLH ? null : qTFpCLH2);
                            gugbw1my.DeqBrqJkz();
                            if (epijk3pl != null) {
                                hashSet.add(str);
                            } else {
                                l844Z(str, epijk3pl);
                            }
                            return epijk3pl;
                        }
                    }
                }
                if (epijk3pl != null) {
                }
                return epijk3pl;
            } finally {
            }
            epijk3pl = null;
            gugbw1my.DeqBrqJkz();
        } finally {
            gugbw1my.A05T2PMh();
        }
    }

    public static long f6rOkeW(ePIJk3pl epijk3pl) {
        long length = (epijk3pl.ezDzCv6.length * 12) + 20;
        long j = 0;
        for (int i = 0; i < epijk3pl.ul9uLJUM.length; i++) {
            j += r8[i].length;
        }
        return length + j;
    }

    public static void l844Z(String str, ePIJk3pl epijk3pl) {
        LinkedHashMap linkedHashMap = whjgU;
        linkedHashMap.remove(str);
        linkedHashMap.put(str, epijk3pl);
        Collection<ePIJk3pl> values = linkedHashMap.values();
        values.getClass();
        long j = 0;
        for (ePIJk3pl epijk3pl2 : values) {
            epijk3pl2.getClass();
            j += f6rOkeW(epijk3pl2);
        }
        while (linkedHashMap.size() > 2 && j > 100663296) {
            Set keySet = linkedHashMap.keySet();
            keySet.getClass();
            Object remove = linkedHashMap.remove(BVWVeKmIb.vMWSEP5G(keySet));
            remove.getClass();
            j -= f6rOkeW((ePIJk3pl) remove);
        }
    }

    public static ePIJk3pl ul9uLJUM(String str, String str2) {
        gUgBW1mY gugbw1my = f6rOkeW;
        gugbw1my.DeqBrqJkz();
        try {
            ePIJk3pl epijk3pl = (ePIJk3pl) ul9uLJUM.get(str);
            if (epijk3pl != null) {
                return epijk3pl;
            }
            gugbw1my.A05T2PMh();
            return ezDzCv6(str2);
        } finally {
            gugbw1my.A05T2PMh();
        }
    }

    public static String whjgU(String str, String str2) {
        str.getClass();
        str2.getClass();
        return str + "/" + str2;
    }
}
