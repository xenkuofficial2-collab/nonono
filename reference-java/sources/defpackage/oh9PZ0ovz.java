package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class oh9PZ0ovz {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8(Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(1.0f), Float.valueOf(2.0f));

    public static List ezDzCv6(long j, long j2, ArrayList arrayList, List list) {
        arrayList.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            long j3 = ((AXn6vn2N) obj).AAWjF6fH;
            if (j3 < j || j3 > j2) {
                arrayList2.add(obj);
            }
        }
        return BVWVeKmIb.pKfbhz1(BVWVeKmIb.UwABhz(arrayList, arrayList2), new sYPHYbc(4));
    }

    public static double[] f6rOkeW(double[] dArr, int i) {
        int length = dArr.length;
        double[] dArr2 = new double[length];
        for (int i2 = 0; i2 < length; i2++) {
            int min = Math.min(i, Math.min(i2, (dArr.length - 1) - i2));
            int i3 = i2 - min;
            int i4 = i2 + min;
            double d = 0.0d;
            if (i3 <= i4) {
                while (true) {
                    d += dArr[i3];
                    if (i3 != i4) {
                        i3++;
                    }
                }
            }
            dArr2[i2] = d / ((min * 2) + 1);
        }
        return dArr2;
    }

    public static List l844Z(int i, List list, int i2) {
        int i3 = 0;
        int OR3ZV9Ue = ModelVideoImportPipeline.OR3ZV9Ue((EffectDef_p54LN8d.Nz1TwXGk(i, 0, 100) / 100.0d) * 0.25d * i2);
        if (OR3ZV9Ue <= 0 || list.size() < 3) {
            return list;
        }
        int size = list.size();
        double[] dArr = new double[size];
        for (int i4 = 0; i4 < size; i4++) {
            dArr[i4] = ((Jq8LklRr) list.get(i4)).whjgU;
        }
        int size2 = list.size();
        double[] dArr2 = new double[size2];
        for (int i5 = 0; i5 < size2; i5++) {
            dArr2[i5] = ((Jq8LklRr) list.get(i5)).ezDzCv6;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            dArr = f6rOkeW(dArr, OR3ZV9Ue);
            dArr2 = f6rOkeW(dArr2, OR3ZV9Ue);
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (Object obj : list) {
            int i7 = i3 + 1;
            if (i3 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            arrayList.add(new Jq8LklRr((float) dArr[i3], (float) dArr2[i3], ((Jq8LklRr) obj).f6rOkeW));
            i3 = i7;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00bd A[LOOP:0: B:9:0x0044->B:28:0x00bd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cc A[EDGE_INSN: B:29:0x00cc->B:34:0x00cc BREAK  A[LOOP:0: B:9:0x0044->B:28:0x00bd], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List ul9uLJUM(int i, ArrayList arrayList) {
        long j;
        int i2 = i;
        ArrayList arrayList2 = arrayList;
        arrayList2.getClass();
        if (arrayList2.isEmpty()) {
            return iSrlW8ZYG.ADIKda;
        }
        long j2 = i2;
        double d = 1000.0d;
        long RJNeFuOXC = ModelVideoImportPipeline.RJNeFuOXC((((Jq8LklRr) BVWVeKmIb.K54fJgGL(arrayList2)).f6rOkeW * j2) / 1000.0d);
        long RJNeFuOXC2 = ModelVideoImportPipeline.RJNeFuOXC((((Jq8LklRr) BVWVeKmIb.Kw4VCW3(arrayList2)).f6rOkeW * j2) / 1000.0d);
        long j3 = 1;
        ArrayList arrayList3 = new ArrayList((int) ((RJNeFuOXC2 - RJNeFuOXC) + 1));
        if (RJNeFuOXC <= RJNeFuOXC2) {
            int i3 = 0;
            while (true) {
                long floor = (long) Math.floor(((RJNeFuOXC * d) / (i2 < 1 ? 1 : i2)) + 0.5d);
                while (i3 < arrayList2.size() - 1) {
                    int i4 = i3 + 1;
                    if (((Jq8LklRr) arrayList2.get(i4)).f6rOkeW > floor) {
                        break;
                    }
                    i3 = i4;
                }
                Jq8LklRr jq8LklRr = (Jq8LklRr) arrayList2.get(i3);
                Jq8LklRr jq8LklRr2 = (Jq8LklRr) BVWVeKmIb.rhcemTaC(arrayList2, i3 + 1);
                if (jq8LklRr2 != null) {
                    long j4 = jq8LklRr.f6rOkeW;
                    if (floor > j4) {
                        j = j3;
                        if (jq8LklRr2.f6rOkeW > j4) {
                            float f = (floor - j4) / (r11 - j4);
                            float f2 = jq8LklRr.whjgU;
                            float whjgU = v9PYFr2V.whjgU(jq8LklRr2.whjgU, f2, f, f2);
                            float f3 = jq8LklRr.ezDzCv6;
                            arrayList3.add(new Jq8LklRr(whjgU, v9PYFr2V.whjgU(jq8LklRr2.ezDzCv6, f3, f, f3), floor));
                            if (RJNeFuOXC == RJNeFuOXC2) {
                                break;
                            }
                            RJNeFuOXC += j;
                            i2 = i;
                            arrayList2 = arrayList;
                            j3 = j;
                            d = 1000.0d;
                        }
                        arrayList3.add(new Jq8LklRr(jq8LklRr.whjgU, jq8LklRr.ezDzCv6, floor));
                        if (RJNeFuOXC == RJNeFuOXC2) {
                        }
                    }
                }
                j = j3;
                arrayList3.add(new Jq8LklRr(jq8LklRr.whjgU, jq8LklRr.ezDzCv6, floor));
                if (RJNeFuOXC == RJNeFuOXC2) {
                }
            }
        }
        return arrayList3;
    }

    public static ArrayList whjgU(List list, boolean Ads_z) {
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Jq8LklRr jq8LklRr = (Jq8LklRr) it.next();
            arrayList.add(new AXn6vn2N(null, jq8LklRr.f6rOkeW, Ads_z ? jq8LklRr.whjgU : jq8LklRr.ezDzCv6, null, null, null, 0, null, null, null, null, 2041));
        }
        return arrayList;
    }
}
