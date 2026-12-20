package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class OtnpdvDRR {
    public static final List f6rOkeW;

    static {
        eDu4l edu4l = new eDu4l(tIm1TTabZ.wG8XtF, "red");
        eDu4l edu4l2 = new eDu4l(tIm1TTabZ.DeqBrqJkz, "orange");
        long j = tIm1TTabZ.JDp16;
        long j2 = tIm1TTabZ.f6rOkeW;
        f6rOkeW = oq9Xze3p.w1oFEcp8(edu4l, edu4l2, new eDu4l(Timeline_an1.HyZdy(0.26f, j, j2), "yellow"), new eDu4l(tIm1TTabZ.LjzdkTaiR, "green"), new eDu4l(Timeline_an1.HyZdy(0.32f, tIm1TTabZ.IexGxNR, j2), "cyan"), new eDu4l(tIm1TTabZ.j8bBm6Bc, "blue"), new eDu4l(tIm1TTabZ.jFnKp, "purple"), new eDu4l(tIm1TTabZ.vnhhF08tq, "pink"), new eDu4l(tIm1TTabZ.LyrUgTu, "grey"));
    }

    public static FLGa5 f6rOkeW(String str) {
        Object obj;
        if (str != null) {
            Iterator it = f6rOkeW.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((eDu4l) obj).f6rOkeW.equals(str)) {
                    break;
                }
            }
            eDu4l edu4l = (eDu4l) obj;
            if (edu4l != null) {
                return new FLGa5(edu4l.whjgU);
            }
        }
        return null;
    }
}
