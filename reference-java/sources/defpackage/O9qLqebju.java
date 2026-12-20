package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class O9qLqebju {
    public static final O9qLqebju f6rOkeW = new O9qLqebju();
    public static final LinkedHashMap whjgU = new LinkedHashMap();
    public static final HashSet ezDzCv6 = new HashSet();

    public static PoseTrack_aw5zCEr f6rOkeW(PoseTrack_gUo9vfan guo9vfan) {
        R7ZJN r7zjn;
        Object obj;
        PoseTrack_enhMgvW enhmgvw = PoseTrack_enhMgvW.f6rOkeW;
        iE1Yf3yp UgSSdblux = PoseTrack_enhMgvW.UgSSdblux(guo9vfan.whjgU);
        Integer num = guo9vfan.qLct9R1Ik.f6rOkeW;
        if (num != null) {
            int intValue = num.intValue();
            Iterator it = guo9vfan.VqSO4Lt.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((R7ZJN) obj).f6rOkeW == intValue) {
                    break;
                }
            }
            r7zjn = (R7ZJN) obj;
        } else {
            r7zjn = null;
        }
        return new PoseTrack_aw5zCEr(UgSSdblux, r7zjn != null ? Integer.valueOf(r7zjn.f6rOkeW) : null, guo9vfan.LyrUgTu, guo9vfan.O6GpiiET, BVWVeKmIb.veVFw0SX(guo9vfan.LjzdkTaiR.keySet()));
    }

    public final synchronized VJErO4 ezDzCv6(PoseTrack_gUo9vfan guo9vfan) {
        VJErO4 vJErO4;
        guo9vfan.getClass();
        vJErO4 = (VJErO4) whjgU.get(f6rOkeW(guo9vfan));
        if (vJErO4 == null) {
            vJErO4 = new VJErO4();
        }
        return vJErO4;
    }

    public final synchronized void whjgU(PoseTrack_gUo9vfan guo9vfan, VJErO4 vJErO4) {
        try {
            guo9vfan.getClass();
            vJErO4.getClass();
            PoseTrack_aw5zCEr f6rOkeW2 = f6rOkeW(guo9vfan);
            whjgU.put(f6rOkeW2, vJErO4);
            if (!(vJErO4.f6rOkeW == e1tzrtY.ADIKda) && ezDzCv6.add(new DataModel_yluye(f6rOkeW2, vJErO4))) {
                Objects.toString(vJErO4.f6rOkeW);
            }
            while (true) {
                LinkedHashMap linkedHashMap = whjgU;
                if (linkedHashMap.size() <= 128) {
                    break;
                }
                Set keySet = linkedHashMap.keySet();
                keySet.getClass();
                linkedHashMap.remove(BVWVeKmIb.vMWSEP5G(keySet));
            }
            HashSet hashSet = ezDzCv6;
            if (hashSet.size() > 256) {
                hashSet.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
