package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class KHmGwwjzt {
    public final u4[] HFMOOd6dn;
    public final String[] UgSSdblux;
    public final ufeb9o[] ezDzCv6;
    public final int f6rOkeW;
    public final long[] l844Z;
    public final int[] ul9uLJUM;
    public final Uri[] whjgU;

    static {
        String str = to0.f6rOkeW;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
    }

    public KHmGwwjzt(int i, int[] iArr, ufeb9o[] ufeb9oVarArr, long[] jArr, String[] strArr, u4[] u4VarArr) {
        Uri uri;
        int length = iArr.length;
        int length2 = ufeb9oVarArr.length;
        int i2 = 0;
        PoseTrack_ATPsxy9L.IexGxNR(length == length2);
        PoseTrack_ATPsxy9L.IexGxNR(length == u4VarArr.length);
        this.f6rOkeW = i;
        this.ul9uLJUM = iArr;
        this.ezDzCv6 = ufeb9oVarArr;
        this.l844Z = jArr;
        this.whjgU = new Uri[length2];
        while (true) {
            Uri[] uriArr = this.whjgU;
            if (i2 >= uriArr.length) {
                this.UgSSdblux = strArr;
                this.HFMOOd6dn = u4VarArr;
                return;
            }
            ufeb9o ufeb9oVar = ufeb9oVarArr[i2];
            if (ufeb9oVar == null) {
                uri = null;
            } else {
                hu1BIISQ hu1biisq = ufeb9oVar.whjgU;
                hu1biisq.getClass();
                uri = hu1biisq.f6rOkeW;
            }
            uriArr[i2] = uri;
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && KHmGwwjzt.class == obj.getClass()) {
            KHmGwwjzt kHmGwwjzt = (KHmGwwjzt) obj;
            if (this.f6rOkeW == kHmGwwjzt.f6rOkeW && Arrays.equals(this.ezDzCv6, kHmGwwjzt.ezDzCv6) && Arrays.equals(this.ul9uLJUM, kHmGwwjzt.ul9uLJUM) && Arrays.equals(this.l844Z, kHmGwwjzt.l844Z) && Arrays.equals(this.UgSSdblux, kHmGwwjzt.UgSSdblux) && Arrays.equals(this.HFMOOd6dn, kHmGwwjzt.HFMOOd6dn)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.HFMOOd6dn) + ((((Arrays.hashCode(this.l844Z) + ((Arrays.hashCode(this.ul9uLJUM) + ((Arrays.hashCode(this.ezDzCv6) + (((this.f6rOkeW * 31) - 1) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.UgSSdblux)) * 31)) * 31;
    }
}
