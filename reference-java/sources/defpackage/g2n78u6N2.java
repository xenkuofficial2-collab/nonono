package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes2.dex */
public final class g2n78u6N2 {
    public static volatile List ul9uLJUM = iSrlW8ZYG.ADIKda;
    public final LinkedHashMap ezDzCv6;
    public final PoseTrack_gUo9vfan f6rOkeW;
    public final List whjgU;

    public g2n78u6N2(PoseTrack_gUo9vfan guo9vfan) {
        guo9vfan.getClass();
        this.f6rOkeW = guo9vfan;
        List list = Model3D_mH4x0fxI.f6rOkeW;
        List l844Z = Model3D_mH4x0fxI.l844Z(guo9vfan);
        this.whjgU = l844Z;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(l844Z, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv < 16 ? 16 : ABtCvv);
        for (Object obj : l844Z) {
            linkedHashMap.put(((byduVZTB) obj).f6rOkeW, obj);
        }
        this.ezDzCv6 = linkedHashMap;
    }
}
