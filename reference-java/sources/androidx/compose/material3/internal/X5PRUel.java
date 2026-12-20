package androidx.compose.material3.internal;

import defpackage.AcbR6;
import defpackage.AkL4EL2G4;
import defpackage.HZG6iE9;
import defpackage.OeH2scV0n;
import defpackage.RHta768t;
import defpackage.Skjdi;
import defpackage.VVuLd;
import defpackage.ZoQjxgQI;
import defpackage.cHVQD;
import defpackage.s6jImW7A;
import defpackage.xPpWBp;
import defpackage.xd5R7wH;
import defpackage.xxxBs8;

/* loaded from: classes.dex */
public abstract class X5PRUel {
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(4:18|19|20|(1:22))|11|12|13))|24|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f6rOkeW(OeH2scV0n oeH2scV0n, HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        AcbR6 acbR6;
        int i;
        if (zoQjxgQI instanceof AcbR6) {
            acbR6 = (AcbR6) zoQjxgQI;
            int i2 = acbR6.AAWjF6fH;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                acbR6.AAWjF6fH = i2 - Integer.MIN_VALUE;
                Object obj = acbR6.ADIKda;
                i = acbR6.AAWjF6fH;
                Skjdi skjdi = null;
                if (i != 0) {
                    s6jImW7A.rGxYDgGQl(obj);
                    AkL4EL2G4 akL4EL2G4 = new AkL4EL2G4(oeH2scV0n, hZG6iE9, skjdi, 2);
                    acbR6.AAWjF6fH = 1;
                    Object AAWjF6fH = VVuLd.AAWjF6fH(akL4EL2G4, acbR6);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (AAWjF6fH == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            }
        }
        acbR6 = new AcbR6(zoQjxgQI);
        Object obj2 = acbR6.ADIKda;
        i = acbR6.AAWjF6fH;
        Skjdi skjdi2 = null;
        if (i != 0) {
        }
        return RHta768t.f6rOkeW;
    }

    public static final xxxBs8 whjgU(xxxBs8 xxxbs8, xPpWBp xppwbp, HZG6iE9 hZG6iE9) {
        return xxxbs8.l844Z(new DraggableAnchorsElement(xppwbp, hZG6iE9));
    }
}
