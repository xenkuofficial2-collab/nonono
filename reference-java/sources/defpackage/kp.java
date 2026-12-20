package defpackage;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class kp implements x8 {
    public final Object AAWjF6fH;
    public final Context ADIKda;
    public boolean ETXmI;
    public final String QVd7WzeM;

    public kp(Context context, String str) {
        this.ADIKda = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.QVd7WzeM = str;
        this.ETXmI = false;
        this.AAWjF6fH = new Object();
    }

    public final void whjgU(boolean Ads_z) {
        h32 h32Var = h32.YjE2wtb2;
        Analytics_lp lpVar = h32Var.u7AVZt5;
        Context context = this.ADIKda;
        if (lpVar.f6rOkeW(context)) {
            synchronized (this.AAWjF6fH) {
                try {
                    if (this.ETXmI == Ads_z) {
                        return;
                    }
                    this.ETXmI = Ads_z;
                    String str = this.QVd7WzeM;
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (this.ETXmI) {
                        Analytics_lp lpVar2 = h32Var.u7AVZt5;
                        if (lpVar2.f6rOkeW(context)) {
                            lpVar2.AAWjF6fH(context, str, "beginAdUnitExposure");
                        }
                    } else {
                        Analytics_lp lpVar3 = h32Var.u7AVZt5;
                        if (lpVar3.f6rOkeW(context)) {
                            lpVar3.AAWjF6fH(context, str, "endAdUnitExposure");
                        }
                    }
                } finally {
                }
            }
        }
    }

    @Override // defpackage.x8
    public final void xBmcM(w8 w8Var) {
        whjgU(w8Var.AAWjF6fH);
    }
}
