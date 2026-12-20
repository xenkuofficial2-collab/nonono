package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes2.dex */
public final class aL9tOwuD {
    public final LinkedHashMap f6rOkeW;

    public aL9tOwuD(int i) {
        switch (i) {
            case 1:
                this.f6rOkeW = new LinkedHashMap();
                break;
            default:
                this.f6rOkeW = new LinkedHashMap();
                break;
        }
    }

    public void f6rOkeW(WUrsnZ wUrsnZ) {
        long[] jArr = wUrsnZ.l844Z;
        if (jArr.length > 0) {
            Long valueOf = Long.valueOf(jArr[0]);
            LinkedHashMap linkedHashMap = this.f6rOkeW;
            if (linkedHashMap.containsKey(valueOf)) {
                return;
            }
            linkedHashMap.put(Long.valueOf(jArr[0]), wUrsnZ);
        }
    }

    public WUrsnZ whjgU() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (WUrsnZ wUrsnZ : this.f6rOkeW.values()) {
            arrayList.add(wUrsnZ.whjgU);
            arrayList2.add(wUrsnZ.ezDzCv6);
            arrayList3.add(wUrsnZ.ul9uLJUM);
            arrayList4.add(wUrsnZ.l844Z);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        PoseTrack_ATPsxy9L.ABtCvv(j, "the total number Ads_of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            int length = iArr4.length;
            System.arraycopy(iArr4, 0, iArr3, i2, length);
            i2 += length;
        }
        return new WUrsnZ(iArr3, EffectDef_sZJ9jWcP.efpUr((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), EffectDef_sZJ9jWcP.efpUr((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), EffectDef_sZJ9jWcP.efpUr((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }
}
