package defpackage;

import android.os.Handler;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class yMqw7iJI implements Iq5AhYq {
    public static final yMqw7iJI ADIKda = new yMqw7iJI();
    public static final ConcurrentHashMap AAWjF6fH = new ConcurrentHashMap();
    public static final JAvXTOIr7 QVd7WzeM = new JAvXTOIr7();
    public static final ConcurrentHashMap ETXmI = new ConcurrentHashMap();
    public static final ConcurrentHashMap yzolvGg = new ConcurrentHashMap();
    public static final ExecutorService LyrUgTu = Executors.newSingleThreadExecutor(new sQ0XsBTfx(1));
    public static final xTCUf4aI wZgCypW = new xTCUf4aI(new ADtrlR9(12));

    public static void ezDzCv6(String str) {
        Object qTFpCLH;
        try {
            qTFpCLH = whjgU(str);
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        WM98S7JRC wm98s7jrc = (WM98S7JRC) qTFpCLH;
        if (wm98s7jrc == null) {
            wm98s7jrc = new WM98S7JRC(0, new short[0]);
        }
        ConcurrentHashMap concurrentHashMap = AAWjF6fH;
        concurrentHashMap.put(str, wm98s7jrc);
        JAvXTOIr7 jAvXTOIr7 = QVd7WzeM;
        synchronized (jAvXTOIr7) {
            try {
                jAvXTOIr7.remove(str);
                jAvXTOIr7.addLast(str);
                Collection values = concurrentHashMap.values();
                values.getClass();
                long j = 0;
                while (values.iterator().hasNext()) {
                    j += ((WM98S7JRC) r1.next()).whjgU.length * 2;
                }
                while (j > 58720256) {
                    JAvXTOIr7 jAvXTOIr72 = QVd7WzeM;
                    if (jAvXTOIr72.QVd7WzeM <= 1) {
                        break;
                    }
                    if (((WM98S7JRC) AAWjF6fH.remove((String) jAvXTOIr72.removeFirst())) != null) {
                        j -= r1.whjgU.length * 2;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        CountDownLatch countDownLatch = (CountDownLatch) ETXmI.remove(str);
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        List list = (List) yzolvGg.remove(str);
        List ChGta = list != null ? BVWVeKmIb.ChGta(list) : null;
        if (ChGta == null) {
            ChGta = iSrlW8ZYG.ADIKda;
        }
        if (ChGta.isEmpty()) {
            return;
        }
        ((Handler) wZgCypW.getValue()).post(new Graphics_lLZOWzJQI(4, ChGta));
    }

    public static void l844Z(String str) {
        JAvXTOIr7 jAvXTOIr7 = QVd7WzeM;
        synchronized (jAvXTOIr7) {
            if (EffectDef_kpF3wsvz.efpUr(jAvXTOIr7.LyrUgTu(), str)) {
                return;
            }
            if (jAvXTOIr7.remove(str)) {
                jAvXTOIr7.addLast(str);
            }
        }
    }

    public static void ul9uLJUM(OeH2scV0n oeH2scV0n, String str) {
        Object putIfAbsent;
        str.getClass();
        if (AAWjF6fH.containsKey(str)) {
            ((Handler) wZgCypW.getValue()).post(new yXJDR7(8, oeH2scV0n));
            return;
        }
        ConcurrentHashMap concurrentHashMap = yzolvGg;
        Object obj = concurrentHashMap.get(str);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(str, (obj = Collections.synchronizedList(new ArrayList())))) != null) {
            obj = putIfAbsent;
        }
        List list = (List) obj;
        list.getClass();
        synchronized (list) {
            if (!list.contains(oeH2scV0n)) {
                list.add(oeH2scV0n);
            }
        }
        if (ETXmI.putIfAbsent(str, new CountDownLatch(1)) != null) {
            return;
        }
        LyrUgTu.execute(new PEXL9m(str, 0));
    }

    public static WM98S7JRC whjgU(String str) {
        final DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
        boolean rDKpR1 = ModelVideoImportPipeline.rDKpR1(str, new WYpAo() { // from class: GqnDxHUsE
            @Override // defpackage.WYpAo
            public final void f6rOkeW(int i, int i2, long j, ShortBuffer shortBuffer) {
                int i3;
                int i4;
                int i5;
                short[] sArr;
                DataModel_EyVXRY eyVXRY2 = DataModel_EyVXRY.this;
                SPN0vbafc sPN0vbafc = (SPN0vbafc) eyVXRY2.ADIKda;
                if (sPN0vbafc == null) {
                    Runtime runtime = Runtime.getRuntime();
                    sPN0vbafc = new SPN0vbafc(i, i2, (int) EffectDef_p54LN8d.BeCsUfuE((runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory())) / 12, 1000000L, 12000000L));
                    eyVXRY2.ADIKda = sPN0vbafc;
                }
                int i6 = sPN0vbafc.ezDzCv6;
                int remaining = shortBuffer.remaining();
                int i7 = sPN0vbafc.whjgU;
                int Ads_i8 = remaining / i7;
                if (Ads_i8 <= 0) {
                    return;
                }
                long j2 = j < 0 ? 0L : j;
                while (true) {
                    i3 = sPN0vbafc.f6rOkeW;
                    i4 = sPN0vbafc.ul9uLJUM;
                    long j3 = ((i3 * j2) / 1000000) / i4;
                    if (j3 > 2147483647L) {
                        j3 = 2147483647L;
                    }
                    if ((Ads_i8 / i4) + ((int) j3) < i6) {
                        break;
                    }
                    int UI_i9 = 0;
                    int i10 = 0;
                    while (true) {
                        i5 = sPN0vbafc.UgSSdblux;
                        sArr = sPN0vbafc.l844Z;
                        if (UI_i9 < i5) {
                            short s = sArr[UI_i9];
                            int i11 = UI_i9 + 1;
                            sArr[i10] = (short) ((s + (i11 < i5 ? sArr[i11] : s)) / 2);
                            UI_i9 += 2;
                            i10++;
                        }
                    }
                    Arrays.fill(sArr, i10, i5, (short) 0);
                    sPN0vbafc.UgSSdblux = i10;
                    sPN0vbafc.ul9uLJUM *= 2;
                }
                long j4 = ((j2 * i3) / 1000000) / i4;
                int i12 = (int) (j4 <= 2147483647L ? j4 : 2147483647L);
                int i13 = (Ads_i8 / i4) + i12 + 1;
                short[] sArr2 = sPN0vbafc.l844Z;
                if (i13 > sArr2.length) {
                    int length = sArr2.length * 2;
                    if (length >= i13) {
                        i13 = length;
                    }
                    if (i13 <= i6) {
                        i6 = i13;
                    }
                    sPN0vbafc.l844Z = Arrays.copyOf(sArr2, i6);
                }
                int i14 = 0;
                while (i14 < Ads_i8 && i12 < sPN0vbafc.l844Z.length) {
                    int i15 = 0;
                    long j5 = 0;
                    while (i15 < sPN0vbafc.ul9uLJUM && i14 < Ads_i8) {
                        int i16 = i14 * i7;
                        int i17 = 0;
                        for (int i18 = 0; i18 < i7; i18++) {
                            i17 += shortBuffer.get(i16 + i18);
                        }
                        j5 += i17;
                        i15++;
                        i14++;
                    }
                    sPN0vbafc.l844Z[i12] = (short) EffectDef_p54LN8d.Nz1TwXGk((int) (j5 / (i15 * i7)), -32768, 32767);
                    i12++;
                }
                if (i12 > sPN0vbafc.UgSSdblux) {
                    sPN0vbafc.UgSSdblux = i12;
                }
            }
        });
        SPN0vbafc sPN0vbafc = (SPN0vbafc) eyVXRY.ADIKda;
        if (!rDKpR1 || sPN0vbafc == null) {
            return new WM98S7JRC(0, new short[0]);
        }
        int i = sPN0vbafc.f6rOkeW / sPN0vbafc.ul9uLJUM;
        int i2 = sPN0vbafc.UgSSdblux;
        short[] sArr = sPN0vbafc.l844Z;
        if (i2 != sArr.length) {
            sArr = Arrays.copyOf(sArr, i2);
        }
        return new WM98S7JRC(i, sArr);
    }

    @Override // defpackage.Iq5AhYq
    public final WM98S7JRC f6rOkeW(String str) {
        str.getClass();
        WM98S7JRC wm98s7jrc = (WM98S7JRC) AAWjF6fH.get(str);
        if (wm98s7jrc == null) {
            return null;
        }
        l844Z(str);
        return wm98s7jrc;
    }
}
