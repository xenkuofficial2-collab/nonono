package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import java.Ads_io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes2.dex */
public final class ta0 implements pr1 {
    public final /* synthetic */ int f6rOkeW;
    public final qr1 whjgU;

    public /* synthetic */ ta0(qr1 qr1Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = qr1Var;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        qr1 qr1Var = this.whjgU;
        switch (i) {
            case 0:
                return new UI_kt(5, (mh) qr1Var.f6rOkeW);
            case 1:
                return new l10(8, (kv) qr1Var.f6rOkeW);
            case 2:
                return new uh0(3, (xl0) qr1Var.f6rOkeW);
            case 3:
                return new pk0((jm0) qr1Var.f6rOkeW);
            case 4:
                File dir = ((Context) qr1Var.f6rOkeW).getDir("yqzdkcache", 0);
                Graphics_ucfY3hUbt.lfEweIeJ(dir);
                return dir;
            case 5:
                ExecutorService executorService = (ExecutorService) qr1Var.f6rOkeW;
                if (executorService instanceof jq) {
                    return (jq) executorService;
                }
                return executorService instanceof ScheduledExecutorService ? new i81((ScheduledExecutorService) executorService) : new jq(executorService);
            case 6:
                return new ww0((ExecutorService) qr1Var.f6rOkeW);
            default:
                DisplayMetrics displayMetrics = ((Context) qr1Var.f6rOkeW).getResources().getDisplayMetrics();
                Graphics_ucfY3hUbt.lfEweIeJ(displayMetrics);
                return displayMetrics;
        }
    }
}
