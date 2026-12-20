package defpackage;

import java.Ads_io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class x0 {
    public final long HFMOOd6dn;
    public final long UgSSdblux;
    public final String ezDzCv6;
    public long f6rOkeW;
    public final long l844Z;
    public final List pCMOplmOO;
    public final long ul9uLJUM;
    public final String whjgU;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x0(String str, f0 f0Var) {
        this(str, r2, r3, r5, r7, r9, r0);
        String str2 = f0Var.whjgU;
        long j = f0Var.ezDzCv6;
        long j2 = f0Var.ul9uLJUM;
        long j3 = f0Var.l844Z;
        long j4 = f0Var.UgSSdblux;
        List list = f0Var.pCMOplmOO;
        if (list == 0) {
            Map map = f0Var.HFMOOd6dn;
            list = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                list.add(new i0((String) entry.getKey(), (String) entry.getValue()));
            }
        }
    }

    public static x0 f6rOkeW(y0 y0Var) {
        if (HRz2F9a.pCMOplmOO(y0Var) != 538247942) {
            throw new IOException();
        }
        String ETXmI = HRz2F9a.ETXmI(y0Var);
        String ETXmI2 = HRz2F9a.ETXmI(y0Var);
        long AAWjF6fH = HRz2F9a.AAWjF6fH(y0Var);
        long AAWjF6fH2 = HRz2F9a.AAWjF6fH(y0Var);
        long AAWjF6fH3 = HRz2F9a.AAWjF6fH(y0Var);
        long AAWjF6fH4 = HRz2F9a.AAWjF6fH(y0Var);
        int pCMOplmOO = HRz2F9a.pCMOplmOO(y0Var);
        if (pCMOplmOO < 0) {
            Analytics_hLre3N.ETXmI(H6OWkXZ5h.wZgCypW("readHeaderList size=", pCMOplmOO, new StringBuilder(String.valueOf(pCMOplmOO).length() + 20)));
            return null;
        }
        List arrayList = pCMOplmOO == 0 ? Collections.EMPTY_LIST : new ArrayList();
        for (int i = 0; i < pCMOplmOO; i++) {
            arrayList.add(new i0(HRz2F9a.ETXmI(y0Var).intern(), HRz2F9a.ETXmI(y0Var).intern()));
        }
        return new x0(ETXmI, ETXmI2, AAWjF6fH, AAWjF6fH2, AAWjF6fH3, AAWjF6fH4, arrayList);
    }

    public x0(String str, String str2, long j, long j2, long j3, long j4, List list) {
        this.whjgU = str;
        this.ezDzCv6 = true == "".equals(str2) ? null : str2;
        this.ul9uLJUM = j;
        this.l844Z = j2;
        this.UgSSdblux = j3;
        this.HFMOOd6dn = j4;
        this.pCMOplmOO = list;
    }
}
