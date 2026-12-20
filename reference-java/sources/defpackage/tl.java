package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class tl {
    public static final KHmGwwjzt ezDzCv6;
    public static final tl whjgU = new tl(new KHmGwwjzt[0]);
    public final KHmGwwjzt[] f6rOkeW;

    static {
        KHmGwwjzt kHmGwwjzt = new KHmGwwjzt(-1, new int[0], new ufeb9o[0], new long[0], new String[0], new u4[0]);
        int[] iArr = kHmGwwjzt.ul9uLJUM;
        int length = iArr.length;
        int max = Math.max(0, length);
        int[] copyOf = Arrays.copyOf(iArr, max);
        Arrays.fill(copyOf, length, max, 0);
        long[] jArr = kHmGwwjzt.l844Z;
        int length2 = jArr.length;
        int max2 = Math.max(0, length2);
        long[] copyOf2 = Arrays.copyOf(jArr, max2);
        Arrays.fill(copyOf2, length2, max2, -9223372036854775807L);
        ufeb9o[] ufeb9oVarArr = (ufeb9o[]) Arrays.copyOf(kHmGwwjzt.ezDzCv6, 0);
        String[] strArr = (String[]) Arrays.copyOf(kHmGwwjzt.UgSSdblux, 0);
        u4[] u4VarArr = kHmGwwjzt.HFMOOd6dn;
        ezDzCv6 = new KHmGwwjzt(0, copyOf, ufeb9oVarArr, copyOf2, strArr, (u4[]) Arrays.copyOf(u4VarArr, Math.max(0, u4VarArr.length)));
        String str = to0.f6rOkeW;
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public tl(KHmGwwjzt[] kHmGwwjztArr) {
        this.f6rOkeW = kHmGwwjztArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && tl.class == obj.getClass() && Arrays.equals(this.f6rOkeW, ((tl) obj).f6rOkeW);
    }

    public final KHmGwwjzt f6rOkeW(int i) {
        return i < 0 ? ezDzCv6 : this.f6rOkeW[i];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f6rOkeW) + 961;
    }

    public final String toString() {
        return lwH0w.ETXmI("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[", "])");
    }
}
