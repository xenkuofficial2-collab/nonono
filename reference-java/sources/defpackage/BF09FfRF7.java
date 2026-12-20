package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class BF09FfRF7 {
    public static final ArrayList f6rOkeW;

    static {
        Da39ps f6rOkeW2 = TjRrM3.f6rOkeW();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(f6rOkeW2, 10));
        Iterator<E> it = f6rOkeW2.iterator();
        while (it.hasNext()) {
            arrayList.add(f6rOkeW((TjRrM3) it.next()));
        }
        f6rOkeW = arrayList;
    }

    public static String f6rOkeW(TjRrM3 tjRrM3) {
        tjRrM3.getClass();
        return lwH0w.ETXmI("shape:", tjRrM3.getId());
    }
}
