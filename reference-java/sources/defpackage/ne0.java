package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public final class ne0 extends sz0 {
    private static final ne0 zzb;
    private s11 zzd = kj1.yzolvGg;

    static {
        ne0 ne0Var = new ne0();
        zzb = ne0Var;
        sz0.UgSSdblux(ne0.class, ne0Var);
    }

    public static ge0 K9OlLG() {
        return (ge0) zzb.QVd7WzeM();
    }

    public static void VqSO4Lt(ne0 ne0Var, ArrayList arrayList) {
        s11 s11Var = ne0Var.zzd;
        if (!((wj0) s11Var).ADIKda) {
            int size = s11Var.size();
            ne0Var.zzd = s11Var.whjgU(size + size);
        }
        List list = ne0Var.zzd;
        int size2 = arrayList.size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size2);
        } else if (list instanceof kj1) {
            kj1 kj1Var = (kj1) list;
            int i = kj1Var.QVd7WzeM + size2;
            int length = kj1Var.AAWjF6fH.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = np0.UgSSdblux(length, 3, 2, 1, 10);
                    }
                    kj1Var.AAWjF6fH = Arrays.copyOf(kj1Var.AAWjF6fH, length);
                } else {
                    kj1Var.AAWjF6fH = new Object[Math.max(i, 10)];
                }
            }
        }
        int size3 = list.size();
        int size4 = arrayList.size();
        for (int i2 = 0; i2 < size4; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String ADIKda = lwH0w.ADIKda(list.size() - size3, "Element at index ", " Net_is null.");
                int size5 = list.size();
                while (true) {
                    size5--;
                    if (size5 < size3) {
                        Analytics_hLre3N.HFMOOd6dn(ADIKda);
                        return;
                    }
                    list.remove(size5);
                }
            } else {
                list.add(obj);
            }
        }
    }

    @Override // defpackage.sz0
    public final Object AAWjF6fH(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dk1(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", xd0.class});
        }
        if (i2 == 3) {
            return new ne0();
        }
        if (i2 == 4) {
            return new ge0(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
