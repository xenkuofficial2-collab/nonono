package androidx.work;

import defpackage.Ca41iXcC1;
import defpackage.gUgBW1mY;
import defpackage.z3SpmYI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class OverwritingInputMerger extends Ca41iXcC1 {
    @Override // defpackage.Ca41iXcC1
    public final z3SpmYI f6rOkeW(ArrayList arrayList) {
        gUgBW1mY gugbw1my = new gUgBW1mY(5);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Map unmodifiableMap = Collections.unmodifiableMap(((z3SpmYI) obj).f6rOkeW);
            unmodifiableMap.getClass();
            linkedHashMap.putAll(unmodifiableMap);
        }
        gugbw1my.ABtCvv(linkedHashMap);
        z3SpmYI z3spmyi = new z3SpmYI((HashMap) gugbw1my.AAWjF6fH);
        z3SpmYI.ezDzCv6(z3spmyi);
        return z3spmyi;
    }
}
