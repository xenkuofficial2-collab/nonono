package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public abstract class QThMi1U {
    public static final gUgBW1mY f6rOkeW = new gUgBW1mY(7);
    public static final LinkedHashMap whjgU = new LinkedHashMap();

    public static final void ezDzCv6(ArrayList arrayList, ArrayList arrayList2, float f, int i) {
        arrayList.add(Float.valueOf(f));
        arrayList2.add(Integer.valueOf(i));
    }

    public static int[] f6rOkeW(float f, float f2, int i) {
        if (f <= TimelineKeyframeEngine.ezDzCv6 || Math.abs(f) > Float.MAX_VALUE) {
            f = 0.0f;
        }
        if (f2 <= TimelineKeyframeEngine.ezDzCv6 || Math.abs(f2) > Float.MAX_VALUE) {
            f2 = 0.0f;
        }
        float max = Math.max(f, f2);
        if (max <= TimelineKeyframeEngine.ezDzCv6) {
            return new int[]{1, 1};
        }
        int min = Math.min(8, i);
        int max2 = f >= f2 ? i : Math.max(min, ModelVideoImportPipeline.JYycKj((i * f) / max));
        if (f2 <= f) {
            i = Math.max(min, ModelVideoImportPipeline.JYycKj((i * f2) / max));
        }
        if (max2 < 1) {
            max2 = 1;
        }
        return new int[]{max2, i >= 1 ? i : 1};
    }

    public static float[] whjgU(float f, float f2, float f3, float f4, int i, int i2) {
        if (f2 <= f) {
            return new float[]{f, 0.001f + f};
        }
        int i3 = i + i2 + 4;
        ArrayList arrayList = new ArrayList(i3);
        ArrayList arrayList2 = new ArrayList(i3);
        ezDzCv6(arrayList, arrayList2, f, 2);
        ezDzCv6(arrayList, arrayList2, f2, 2);
        for (int i4 = 1; i4 < i; i4++) {
            ezDzCv6(arrayList, arrayList2, (((f2 - f) * i4) / i) + f, 0);
        }
        float f5 = (f2 - f) / i;
        float max = Math.max(f, f3);
        float min = Math.min(f2, f4);
        float f6 = min - max;
        if (f6 > 0.001f && i2 > 0) {
            if (i2 >= 0) {
                int i5 = 0;
                while (true) {
                    ezDzCv6(arrayList, arrayList2, i5 == i2 ? min : ((i5 * f6) / i2) + max, 1);
                    if (i5 == i2) {
                        break;
                    }
                    i5++;
                }
            }
            f5 = Math.min(f5, f6 / i2);
        }
        List pKfbhz1 = BVWVeKmIb.pKfbhz1(oq9Xze3p.udFZ2CUi(arrayList), new c4uZ0(new PW2dwX(1, arrayList), 5, arrayList2));
        float UI_f7 = f5 * 0.35f;
        ArrayList arrayList3 = new ArrayList(pKfbhz1.size());
        ArrayList arrayList4 = new ArrayList(pKfbhz1.size());
        Iterator it = pKfbhz1.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            Object obj = arrayList.get(intValue);
            obj.getClass();
            float floatValue = ((Number) obj).floatValue();
            Object obj2 = arrayList2.get(intValue);
            obj2.getClass();
            int intValue2 = ((Number) obj2).intValue();
            if (floatValue >= f && floatValue <= f2) {
                if (!arrayList3.isEmpty()) {
                    Object obj3 = arrayList3.get(arrayList3.size() - 1);
                    obj3.getClass();
                    if (floatValue - ((Number) obj3).floatValue() < UI_f7) {
                        if (intValue2 > ((Number) arrayList4.get(arrayList4.size() - 1)).intValue()) {
                            arrayList3.set(arrayList3.size() - 1, Float.valueOf(floatValue));
                            arrayList4.set(arrayList4.size() - 1, Integer.valueOf(intValue2));
                        }
                    }
                }
                arrayList3.add(Float.valueOf(floatValue));
                arrayList4.add(Integer.valueOf(intValue2));
            }
        }
        if (arrayList3.size() < 2) {
            return new float[]{f, f2};
        }
        arrayList3.set(0, Float.valueOf(f));
        arrayList3.set(arrayList3.size() - 1, Float.valueOf(f2));
        return BVWVeKmIb.yAWRFT8N(arrayList3);
    }
}
