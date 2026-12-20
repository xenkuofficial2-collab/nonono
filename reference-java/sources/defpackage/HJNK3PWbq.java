package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class HJNK3PWbq {
    public static volatile k1OH0Z l844Z;
    public final r6cqR2q ezDzCv6;
    public final Lavgh f6rOkeW;
    public final MLInfer_uJAF4F ul9uLJUM;
    public final Lavgh whjgU;

    public HJNK3PWbq(Lavgh lavgh, Lavgh lavgh2, r6cqR2q r6cqr2q, MLInfer_uJAF4F ujaf4f, Graphics_hp hpVar) {
        this.f6rOkeW = lavgh;
        this.whjgU = lavgh2;
        this.ezDzCv6 = r6cqr2q;
        this.ul9uLJUM = ujaf4f;
        ((Executor) hpVar.AAWjF6fH).execute(new Graphics_lLZOWzJQI(24, hpVar));
    }

    public static HJNK3PWbq f6rOkeW() {
        k1OH0Z k1oh0z = l844Z;
        if (k1oh0z != null) {
            return (HJNK3PWbq) k1oh0z.LyrUgTu.get();
        }
        Analytics_xd5R7wH.UgSSdblux("Not initialized!");
        return null;
    }

    public static void whjgU(Context context) {
        if (l844Z == null) {
            synchronized (HJNK3PWbq.class) {
                try {
                    if (l844Z == null) {
                        FOORCj fOORCj = new FOORCj();
                        context.getClass();
                        fOORCj.ADIKda = context;
                        l844Z = fOORCj.f6rOkeW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final CiLQJL ezDzCv6(XPtua xPtua) {
        byte[] bytes;
        Set unmodifiableSet = xPtua instanceof XPtua ? Collections.unmodifiableSet(XPtua.ul9uLJUM) : Collections.singleton(new kXHpHa("proto"));
        GLRender_lv1 f6rOkeW = nq7dCf.f6rOkeW();
        xPtua.getClass();
        f6rOkeW.AAWjF6fH = "cct";
        String str = xPtua.f6rOkeW;
        String str2 = xPtua.whjgU;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = H6OWkXZ5h.rj2oTU("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        f6rOkeW.QVd7WzeM = bytes;
        return new CiLQJL(unmodifiableSet, f6rOkeW.pCMOplmOO(), this);
    }
}
