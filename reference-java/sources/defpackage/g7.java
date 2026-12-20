package defpackage;

import android.content.Context;
import android.util.Base64;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class g7 extends s7 {
    public static final GLRender_qv0 ADIKda = new GLRender_qv0(23);
    public final Context pCMOplmOO;

    public g7(v6 v6Var, p3 p3Var, int i, Context context) {
        super(v6Var, "1bSMI9gtrb/6DFih4hkOd9khQZ24/v9AA5GSj7Q51UAxl5p5xEQJQqApre3l/qe1", "sKQcJmt2Y5CCra93mMKp8imJbWnEO7kxeAvbY1EsgKo=", p3Var, i, 29);
        this.pCMOplmOO = context;
    }

    @Override // defpackage.s7
    public final void f6rOkeW() {
        p3 p3Var = this.ul9uLJUM;
        p3Var.whjgU();
        ((g4) p3Var.AAWjF6fH).wG8XtF("E");
        Context context = this.pCMOplmOO;
        AtomicReference rj2oTU = ADIKda.rj2oTU(context.getPackageName());
        if (rj2oTU.get() == null) {
            synchronized (rj2oTU) {
                try {
                    if (rj2oTU.get() == null) {
                        rj2oTU.set((String) this.l844Z.invoke(null, context));
                    }
                } finally {
                }
            }
        }
        String str = (String) rj2oTU.get();
        p3 p3Var2 = this.ul9uLJUM;
        synchronized (p3Var2) {
            String encodeToString = Base64.encodeToString(str.getBytes(), 11);
            p3Var2.whjgU();
            ((g4) p3Var2.AAWjF6fH).wG8XtF(encodeToString);
        }
    }
}
