package defpackage;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class UI_n7 extends s7 {
    public final long ADIKda;
    public final UI_y6 pCMOplmOO;

    public UI_n7(v6 v6Var, p3 p3Var, int i, UI_y6 y6Var) {
        super(v6Var, "uSD+CiV7I7tsadG9ogkeFViGtrSRVJxupLuHakWX5hwAfRBTyhysGKuyr4wnj+1s", "ixbxgJnXLn8A0/JkQkN6ZoXaTnLM2gufE7Jz4GvMA7k=", p3Var, i, 53);
        this.pCMOplmOO = y6Var;
        if (y6Var != null) {
            if (y6Var.rGxYDgGQl <= -2) {
                WeakReference weakReference = y6Var.K9OlLG;
                if ((weakReference != null ? (View) weakReference.get() : null) == null) {
                    y6Var.rGxYDgGQl = -3L;
                }
            }
            this.ADIKda = y6Var.rGxYDgGQl;
        }
    }

    @Override // defpackage.s7
    public final void f6rOkeW() {
        if (this.pCMOplmOO != null) {
            long longValue = ((Long) this.l844Z.invoke(null, Long.valueOf(this.ADIKda))).longValue();
            p3 p3Var = this.ul9uLJUM;
            p3Var.whjgU();
            ((g4) p3Var.AAWjF6fH).ABtCvv(longValue);
        }
    }
}
