package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class o7 {
    public static final ufeb9o LyrUgTu;
    public static final Object yzolvGg = new Object();
    public long AAWjF6fH;
    public boolean ADIKda;
    public int ETXmI;
    public boolean HFMOOd6dn;
    public int QVd7WzeM;
    public boolean UgSSdblux;
    public long ezDzCv6;
    public long l844Z;
    public PLv4YlV pCMOplmOO;
    public long ul9uLJUM;
    public Object f6rOkeW = yzolvGg;
    public ufeb9o whjgU = LyrUgTu;

    static {
        d41 d41Var = h41.AAWjF6fH;
        l51 l51Var = l51.yzolvGg;
        List list = Collections.EMPTY_LIST;
        l51 l51Var2 = l51.yzolvGg;
        tcP0hqwPP tcp0hqwpp = tcP0hqwPP.f6rOkeW;
        Uri uri = Uri.EMPTY;
        LyrUgTu = new ufeb9o("androidx.media3.common.Timeline", new gji3oE(), uri != null ? new hu1BIISQ(uri, l51Var2) : null, new PLv4YlV(), TzURBIbsr.YjE2wtb2);
        String str = to0.f6rOkeW;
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
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !o7.class.equals(obj.getClass())) {
            return false;
        }
        o7 o7Var = (o7) obj;
        return Objects.equals(this.f6rOkeW, o7Var.f6rOkeW) && Objects.equals(this.whjgU, o7Var.whjgU) && Objects.equals(this.pCMOplmOO, o7Var.pCMOplmOO) && this.ezDzCv6 == o7Var.ezDzCv6 && this.ul9uLJUM == o7Var.ul9uLJUM && this.l844Z == o7Var.l844Z && this.UgSSdblux == o7Var.UgSSdblux && this.HFMOOd6dn == o7Var.HFMOOd6dn && this.ADIKda == o7Var.ADIKda && this.AAWjF6fH == o7Var.AAWjF6fH && this.QVd7WzeM == o7Var.QVd7WzeM && this.ETXmI == o7Var.ETXmI;
    }

    public final void f6rOkeW(ufeb9o ufeb9oVar, boolean Ads_z, boolean z2, PLv4YlV pLv4YlV, long j) {
        this.f6rOkeW = yzolvGg;
        if (ufeb9oVar == null) {
            ufeb9oVar = LyrUgTu;
        }
        this.whjgU = ufeb9oVar;
        this.ezDzCv6 = -9223372036854775807L;
        this.ul9uLJUM = -9223372036854775807L;
        this.l844Z = -9223372036854775807L;
        this.UgSSdblux = Ads_z;
        this.HFMOOd6dn = z2;
        this.pCMOplmOO = pLv4YlV;
        this.AAWjF6fH = j;
        this.QVd7WzeM = 0;
        this.ETXmI = 0;
        this.ADIKda = false;
    }

    public final int hashCode() {
        int hashCode = ((this.f6rOkeW.hashCode() + 217) * 31) + this.whjgU.hashCode();
        PLv4YlV pLv4YlV = this.pCMOplmOO;
        int ul9uLJUM = lwH0w.ul9uLJUM(hashCode, 961, pLv4YlV == null ? 0 : pLv4YlV.hashCode(), 31);
        long j = this.ezDzCv6;
        int i = (ul9uLJUM + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.ul9uLJUM;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.l844Z;
        int i3 = ((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.UgSSdblux ? 1 : 0)) * 31) + (this.HFMOOd6dn ? 1 : 0)) * 31) + (this.ADIKda ? 1 : 0);
        long j4 = this.AAWjF6fH;
        return ((((((i3 * 961) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.QVd7WzeM) * 31) + this.ETXmI) * 31;
    }

    public final boolean whjgU() {
        return this.pCMOplmOO != null;
    }
}
