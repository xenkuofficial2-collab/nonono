package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class pck673Gn implements dLG4I {
    public final /* synthetic */ List AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ pck673Gn(List list, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = list;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        List list = this.AAWjF6fH;
        switch (i) {
            case 0:
                return ((Model3D_eCfmV) obj).ul9uLJUM(list);
            case 1:
                return ((Model3D_eCfmV) obj).ul9uLJUM(list);
            case 2:
                wrznDVW wrzndvw = (wrznDVW) obj;
                wrzndvw.getClass();
                return Boolean.valueOf(list.contains(wrzndvw.f6rOkeW));
            case 3:
                return list.get(((Integer) obj).intValue());
            case 4:
                ((Long) obj).getClass();
                return list;
            case 5:
                wrznDVW wrzndvw2 = (wrznDVW) obj;
                wrzndvw2.getClass();
                eCD0vO1o ecd0vo1o = wrzndvw2.VqSO4Lt;
                if (ecd0vo1o == null) {
                    ecd0vo1o = new eCD0vO1o();
                }
                return wrznDVW.whjgU(wrzndvw2, null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, eCD0vO1o.f6rOkeW(ecd0vo1o, BVWVeKmIb.UwABhz(list, ecd0vo1o.f6rOkeW), null, 2), null, null, false, null, 2031615);
            case 6:
                return Float.valueOf(Float.intBitsToFloat((int) (((GXIrryl0) list.get(((Integer) obj).intValue())).f6rOkeW >> 32)));
            case 7:
                return Float.valueOf(Float.intBitsToFloat((int) (((GXIrryl0) list.get(((Integer) obj).intValue())).f6rOkeW & 4294967295L)));
            case 8:
                return Float.valueOf(((Jga6Kqg4) list.get(((Integer) obj).intValue())).f6rOkeW);
            case 9:
                return Float.valueOf(((Jga6Kqg4) list.get(((Integer) obj).intValue())).whjgU);
            case 10:
                int intValue = ((Integer) obj).intValue();
                return Float.valueOf(((Jga6Kqg4) list.get(intValue)).f6rOkeW + ((Jga6Kqg4) list.get(intValue)).ezDzCv6);
            default:
                int intValue2 = ((Integer) obj).intValue();
                return Float.valueOf(((Jga6Kqg4) list.get(intValue2)).whjgU + ((Jga6Kqg4) list.get(intValue2)).ul9uLJUM);
        }
    }
}
