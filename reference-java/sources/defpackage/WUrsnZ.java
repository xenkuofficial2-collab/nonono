package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class WUrsnZ implements q9tsaq {
    public final long UgSSdblux;
    public final long[] ezDzCv6;
    public final int f6rOkeW;
    public final long[] l844Z;
    public final long[] ul9uLJUM;
    public final int[] whjgU;

    public WUrsnZ(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.whjgU = iArr;
        this.ezDzCv6 = jArr;
        this.ul9uLJUM = jArr2;
        this.l844Z = jArr3;
        int length = iArr.length;
        this.f6rOkeW = length;
        if (length <= 0) {
            this.UgSSdblux = 0L;
        } else {
            int i = length - 1;
            this.UgSSdblux = jArr2[i] + jArr3[i];
        }
    }

    @Override // defpackage.q9tsaq
    public final long f6rOkeW() {
        return this.UgSSdblux;
    }

    public final String toString() {
        String arrays = Arrays.toString(this.whjgU);
        String arrays2 = Arrays.toString(this.ezDzCv6);
        String arrays3 = Arrays.toString(this.l844Z);
        String arrays4 = Arrays.toString(this.ul9uLJUM);
        int i = this.f6rOkeW;
        int length = String.valueOf(i).length();
        int length2 = String.valueOf(arrays).length();
        int length3 = String.valueOf(arrays2).length();
        StringBuilder sb = new StringBuilder(length + 26 + length2 + 10 + length3 + 9 + String.valueOf(arrays3).length() + 14 + String.valueOf(arrays4).length() + 1);
        sb.append("ChunkIndex(length=");
        sb.append(i);
        sb.append(", sizes=");
        sb.append(arrays);
        x81uH1X.O6GpiiET(sb, ", offsets=", arrays2, ", timeUs=", arrays3);
        return lwH0w.LyrUgTu(", durationsUs=", arrays4, ")", sb);
    }

    @Override // defpackage.q9tsaq
    public final boolean ul9uLJUM() {
        return true;
    }

    @Override // defpackage.q9tsaq
    public final SpmWKlq whjgU(long j) {
        long[] jArr = this.l844Z;
        int rj2oTU = to0.rj2oTU(jArr, j, true);
        long j2 = jArr[rj2oTU];
        long[] jArr2 = this.ezDzCv6;
        kxLVIrq kxlvirq = new kxLVIrq(j2, jArr2[rj2oTU]);
        if (j2 >= j || rj2oTU == this.f6rOkeW - 1) {
            return new SpmWKlq(kxlvirq, kxlvirq);
        }
        int i = rj2oTU + 1;
        return new SpmWKlq(kxlvirq, new kxLVIrq(jArr[i], jArr2[i]));
    }
}
