package defpackage;

import java.Ads_io.IOException;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class fcNDybMR {
    public final Graphics_VfGLH9F f6rOkeW;
    public final GLRender_lv1 whjgU;

    public fcNDybMR(Graphics_VfGLH9F vfGLH9F, Ads_VXsn68o vXsn68o) {
        this.f6rOkeW = vfGLH9F;
        this.whjgU = new GLRender_lv1(vXsn68o);
    }

    public final void f6rOkeW(String str) {
        GLRender_lv1 lv1Var = this.whjgU;
        synchronized (lv1Var) {
            if (!Objects.equals((String) lv1Var.QVd7WzeM, str)) {
                Ads_VXsn68o vXsn68o = (Ads_VXsn68o) lv1Var.AAWjF6fH;
                String str2 = (String) lv1Var.ETXmI;
                if (str != null && str2 != null) {
                    try {
                        vXsn68o.ezDzCv6(str, "aqs.".concat(str2)).createNewFile();
                    } catch (IOException unused) {
                    }
                }
                lv1Var.QVd7WzeM = str;
            }
        }
    }
}
