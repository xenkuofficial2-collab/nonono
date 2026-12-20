package defpackage;

import android.app.AppOpsManager$OnOpActiveChangedListener;

/* loaded from: classes2.dex */
public final class z6 implements AppOpsManager$OnOpActiveChangedListener {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object whjgU;

    public /* synthetic */ z6(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }

    public final void onOpActiveChanged(String str, int i, String str2, boolean Ads_z) {
        switch (this.f6rOkeW) {
            case 0:
                e7 e7Var = (e7) this.whjgU;
                if (Ads_z) {
                    e7Var.f6rOkeW = System.currentTimeMillis();
                    e7Var.ul9uLJUM = true;
                    return;
                }
                long j = e7Var.whjgU;
                long currentTimeMillis = System.currentTimeMillis();
                if (j > 0) {
                    long j2 = e7Var.whjgU;
                    if (currentTimeMillis >= j2) {
                        e7Var.ezDzCv6 = currentTimeMillis - j2;
                    }
                }
                e7Var.ul9uLJUM = false;
                return;
            default:
                UI_e11 e11Var = (UI_e11) this.whjgU;
                synchronized (e11Var) {
                    try {
                        if (Ads_z) {
                            e11Var.ezDzCv6 = System.currentTimeMillis();
                            e11Var.UgSSdblux = true;
                        } else {
                            long currentTimeMillis2 = System.currentTimeMillis();
                            long j3 = e11Var.ul9uLJUM;
                            if (j3 > 0 && currentTimeMillis2 >= j3) {
                                e11Var.l844Z = currentTimeMillis2 - j3;
                            }
                            e11Var.UgSSdblux = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
