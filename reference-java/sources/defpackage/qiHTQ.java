package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* loaded from: classes2.dex */
public abstract class qiHTQ {
    public static final SparseArray f6rOkeW = new SparseArray();
    public static final HashMap whjgU;

    static {
        HashMap hashMap = new HashMap();
        whjgU = hashMap;
        hashMap.put(lQsc9bML5.ADIKda, 0);
        hashMap.put(lQsc9bML5.AAWjF6fH, 1);
        hashMap.put(lQsc9bML5.QVd7WzeM, 2);
        for (lQsc9bML5 lqsc9bml5 : hashMap.keySet()) {
            f6rOkeW.append(((Integer) whjgU.get(lqsc9bml5)).intValue(), lqsc9bml5);
        }
    }

    public static int f6rOkeW(lQsc9bML5 lqsc9bml5) {
        Integer num = (Integer) whjgU.get(lqsc9bml5);
        if (num != null) {
            return num.intValue();
        }
        Analytics_hLre3N.UgSSdblux(lqsc9bml5, "PriorityMapping Net_is missing known Priority value ");
        return 0;
    }

    public static lQsc9bML5 whjgU(int i) {
        lQsc9bML5 lqsc9bml5 = (lQsc9bML5) f6rOkeW.get(i);
        if (lqsc9bml5 != null) {
            return lqsc9bml5;
        }
        Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "Unknown Priority for value "));
        return null;
    }
}
