package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class EuSnp {
    public final ArrayList f6rOkeW;
    public final ArrayList whjgU;

    public EuSnp(ArrayList arrayList, ArrayList arrayList2) {
        this.f6rOkeW = arrayList;
        this.whjgU = arrayList2;
    }

    public final Float f6rOkeW(int i, int i2) {
        List list = (List) BVWVeKmIb.rhcemTaC(this.whjgU, i);
        String str = list != null ? (String) BVWVeKmIb.rhcemTaC(list, i2 - 1) : null;
        if (str != null) {
            pv pvVar = vjHMP.f6rOkeW;
            String udFZ2CUi = T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(FrFCZD.ICM9sxe(FrFCZD.KGq6Kc274(str).toString(), "%"), " ", ""), " ", "");
            if (udFZ2CUi.length() != 0) {
                int OR3ZV9Ue = FrFCZD.OR3ZV9Ue(udFZ2CUi, ',');
                int OR3ZV9Ue2 = FrFCZD.OR3ZV9Ue(udFZ2CUi, '.');
                if (OR3ZV9Ue >= 0 && OR3ZV9Ue2 >= 0 && OR3ZV9Ue > OR3ZV9Ue2) {
                    udFZ2CUi = T2AXuk0.udFZ2CUi(udFZ2CUi, ".", "").replace(',', '.');
                    udFZ2CUi.getClass();
                } else if (OR3ZV9Ue < 0 || OR3ZV9Ue2 < 0) {
                    if (OR3ZV9Ue >= 0) {
                        int i3 = 0;
                        for (int i4 = 0; i4 < udFZ2CUi.length(); i4++) {
                            if (udFZ2CUi.charAt(i4) == ',') {
                                i3++;
                            }
                        }
                        if (i3 == 1) {
                            udFZ2CUi = udFZ2CUi.replace(',', '.');
                            udFZ2CUi.getClass();
                        }
                    }
                    if (OR3ZV9Ue >= 0) {
                        udFZ2CUi = T2AXuk0.udFZ2CUi(udFZ2CUi, ",", "");
                    }
                } else {
                    udFZ2CUi = T2AXuk0.udFZ2CUi(udFZ2CUi, ",", "");
                }
                Float YjE2wtb2 = HmzFimK.YjE2wtb2(udFZ2CUi);
                if (YjE2wtb2 != null && Math.abs(YjE2wtb2.floatValue()) <= Float.MAX_VALUE) {
                    return YjE2wtb2;
                }
            }
        }
        return null;
    }
}
