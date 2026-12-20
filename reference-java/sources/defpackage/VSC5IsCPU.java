package defpackage;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public final class VSC5IsCPU {
    public final String f6rOkeW;
    public final UI_ld9AgrP2i whjgU;

    public VSC5IsCPU(Set set, UI_ld9AgrP2i ld9agrp2i) {
        this.f6rOkeW = f6rOkeW(set);
        this.whjgU = ld9agrp2i;
    }

    public static String f6rOkeW(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            mwBAfJ mwbafj = (mwBAfJ) it.next();
            sb.append(mwbafj.f6rOkeW);
            sb.append('/');
            sb.append(mwbafj.whjgU);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }
}
