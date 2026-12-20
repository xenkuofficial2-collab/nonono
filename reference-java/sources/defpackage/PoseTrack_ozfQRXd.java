package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class PoseTrack_ozfQRXd {
    public static final sxNddG f6rOkeW = new sxNddG("provider");
    public static final sxNddG whjgU = new sxNddG("provider");
    public static final sxNddG ezDzCv6 = new sxNddG("compositionLocalMap");
    public static final sxNddG ul9uLJUM = new sxNddG("providers");
    public static final sxNddG l844Z = new sxNddG("reference");
    public static final TKHsI1 UgSSdblux = new TKHsI1(1);

    public static final void HFMOOd6dn(yCstJF ycstjf, int i, Object obj) {
        int pCMOplmOO = ycstjf.pCMOplmOO(i);
        Object[] objArr = ycstjf.ezDzCv6;
        Object obj2 = objArr[pCMOplmOO];
        objArr[pCMOplmOO] = FIgRr.f6rOkeW;
        if (obj == obj2) {
            return;
        }
        ezDzCv6("Slot table Net_is out Ads_of sync (expected " + obj + ", got " + obj2 + ')');
    }

    public static final Object UgSSdblux(Object obj, Object obj2, Object obj3) {
        xczX9cO xczx9co = obj instanceof xczX9cO ? (xczX9cO) obj : null;
        if (xczx9co == null) {
            return null;
        }
        Object obj4 = xczx9co.whjgU;
        Object obj5 = xczx9co.f6rOkeW;
        if (EffectDef_kpF3wsvz.efpUr(obj5, obj2) && EffectDef_kpF3wsvz.efpUr(obj4, obj3)) {
            return obj;
        }
        Object UgSSdblux2 = UgSSdblux(obj5, obj2, obj3);
        return UgSSdblux2 == null ? UgSSdblux(obj4, obj2, obj3) : UgSSdblux2;
    }

    public static final void ezDzCv6(String str) {
        throw new IuofUxc2o(H6OWkXZ5h.VqSO4Lt("Compose Runtime internal error. Unexpected or incorrect use Ads_of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void f6rOkeW(int i, List list, int i2) {
        int l844Z2 = l844Z(list, i);
        if (l844Z2 < 0) {
            l844Z2 = -(l844Z2 + 1);
        }
        while (l844Z2 < list.size() && ((txfTIJ) list.get(l844Z2)).whjgU < i2) {
        }
    }

    public static final int l844Z(List list, int i) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int rDKpR1 = EffectDef_kpF3wsvz.rDKpR1(((txfTIJ) list.get(i3)).whjgU, i);
            if (rDKpR1 < 0) {
                i2 = i3 + 1;
            } else {
                if (rDKpR1 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final Void ul9uLJUM(String str) {
        throw new IuofUxc2o(H6OWkXZ5h.VqSO4Lt("Compose Runtime internal error. Unexpected or incorrect use Ads_of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void whjgU(qilMAlM7 qilmalm7, ArrayList arrayList, int i) {
        boolean ETXmI = qilmalm7.ETXmI(i);
        int[] iArr = qilmalm7.whjgU;
        if (ETXmI) {
            arrayList.add(qilmalm7.LyrUgTu(i));
            return;
        }
        int i2 = iArr[(i * 5) + 3] + i;
        for (int i3 = i + 1; i3 < i2; i3 += iArr[(i3 * 5) + 3]) {
            whjgU(qilmalm7, arrayList, i3);
        }
    }
}
