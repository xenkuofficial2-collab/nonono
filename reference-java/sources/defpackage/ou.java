package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class ou implements pr1 {
    public final /* synthetic */ int f6rOkeW;
    public final mu whjgU;

    public /* synthetic */ ou(mu muVar, int i) {
        this.f6rOkeW = i;
        this.whjgU = muVar;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        mu muVar = this.whjgU;
        switch (i) {
            case 0:
                return new UI_lu(muVar.whjgU, muVar.f6rOkeW);
            case 1:
                Context context = muVar.whjgU;
                Graphics_ucfY3hUbt.lfEweIeJ(context);
                return context;
            case 2:
                WeakReference weakReference = muVar.ul9uLJUM;
                Graphics_ucfY3hUbt.lfEweIeJ(weakReference);
                return weakReference;
            case 3:
                return new xPgZWIjS(muVar.whjgU, 3);
            case 4:
                return new UI_du1(muVar.whjgU, muVar.f6rOkeW);
            case 5:
                String wDcZsq = h32.YjE2wtb2.ezDzCv6.wDcZsq(muVar.whjgU, muVar.f6rOkeW.ADIKda);
                Graphics_ucfY3hUbt.lfEweIeJ(wDcZsq);
                return wDcZsq;
            default:
                return Long.valueOf(muVar.ezDzCv6);
        }
    }
}
