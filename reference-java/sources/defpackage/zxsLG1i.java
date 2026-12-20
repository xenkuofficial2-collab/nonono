package defpackage;

import android.util.SparseArray;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public final class zxsLG1i implements q9tsaq {
    public final long ezDzCv6;
    public final WUrsnZ f6rOkeW;
    public final int ul9uLJUM;
    public final SparseArray whjgU;

    public zxsLG1i(SparseArray sparseArray, long j, int i, long j2, long j3) {
        int i2;
        this.whjgU = sparseArray;
        this.ezDzCv6 = j;
        this.ul9uLJUM = i;
        List list = (List) sparseArray.get(i);
        WUrsnZ wUrsnZ = null;
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            int[] iArr = new int[size];
            long[] jArr = new long[size];
            long[] jArr2 = new long[size];
            long[] jArr3 = new long[size];
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                K7gFBo k7gFBo = (K7gFBo) list.get(i4);
                jArr3[i4] = k7gFBo.ADIKda;
                jArr[i4] = k7gFBo.AAWjF6fH;
            }
            while (true) {
                i2 = size - 1;
                if (i3 >= i2) {
                    break;
                }
                int i5 = i3 + 1;
                iArr[i3] = (int) (jArr[i5] - jArr[i3]);
                jArr2[i3] = jArr3[i5] - jArr3[i3];
                i3 = i5;
            }
            int i6 = i2;
            while (i6 > 0 && jArr3[i6] >= j) {
                i6--;
            }
            iArr[i6] = (int) ((j2 + j3) - jArr[i6]);
            jArr2[i6] = j - jArr3[i6];
            if (i6 < i2) {
                EffectDef_ZbzY8.EdgpIq("Discarding trailing cue points with timestamps greater than total duration.");
                int i7 = i6 + 1;
                iArr = Arrays.copyOf(iArr, i7);
                jArr = Arrays.copyOf(jArr, i7);
                jArr2 = Arrays.copyOf(jArr2, i7);
                jArr3 = Arrays.copyOf(jArr3, i7);
            }
            wUrsnZ = new WUrsnZ(iArr, jArr, jArr2, jArr3);
        }
        this.f6rOkeW = wUrsnZ;
    }

    @Override // defpackage.q9tsaq
    public final long f6rOkeW() {
        return this.ezDzCv6;
    }

    @Override // defpackage.q9tsaq
    public final boolean ul9uLJUM() {
        List list = (List) this.whjgU.get(this.ul9uLJUM);
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // defpackage.q9tsaq
    public final SpmWKlq whjgU(long j) {
        WUrsnZ wUrsnZ = this.f6rOkeW;
        if (wUrsnZ != null) {
            return wUrsnZ.whjgU(j);
        }
        kxLVIrq kxlvirq = kxLVIrq.ezDzCv6;
        return new SpmWKlq(kxlvirq, kxlvirq);
    }
}
