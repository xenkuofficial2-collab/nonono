package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class r99vT6sc {
    public static final ArrayList f6rOkeW;

    static {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("uMorph", "uMorphLayout");
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, 8);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
        Iterator it = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                f6rOkeW = BVWVeKmIb.UwABhz(arrayList, w1oFEcp8);
                return;
            }
            arrayList.add("uMorph" + vga4y9fVar.nextInt());
        }
    }
}
