package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class e1XgQsvpp {
    public final String ezDzCv6;
    public final FwjSc f6rOkeW;
    public final LinkedHashMap ul9uLJUM;
    public final ArrayList whjgU;

    public e1XgQsvpp(FwjSc fwjSc, ArrayList arrayList, String str) {
        this.f6rOkeW = fwjSc;
        this.whjgU = arrayList;
        this.ezDzCv6 = str;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv < 16 ? 16 : ABtCvv);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            linkedHashMap.put(((ObpsH) obj).f6rOkeW, obj);
        }
        this.ul9uLJUM = linkedHashMap;
    }

    public final boolean f6rOkeW() {
        FwjSc fwjSc = this.f6rOkeW;
        return fwjSc.QVd7WzeM && fwjSc.pCMOplmOO != ARK7g.ETXmI;
    }
}
