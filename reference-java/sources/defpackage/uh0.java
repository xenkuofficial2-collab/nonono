package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class uh0 implements rk0 {
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public /* synthetic */ uh0(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }

    @Override // defpackage.rk0
    public final h2YQEP f6rOkeW() {
        int i = this.f6rOkeW;
        int i2 = 0;
        int i3 = 2;
        Object obj = this.whjgU;
        switch (i) {
            case 0:
                return PoseTrack_fr1.YjE2wtb2(new vh0(0, EffectDef_ts0.HyZdy((Context) obj, "com.google.android.gms.permission.AD_ID") == 0));
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((Set) obj).iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
                return PoseTrack_fr1.YjE2wtb2(new hi0(0, arrayList));
            case 2:
                return PoseTrack_fr1.YjE2wtb2(new vh0(1, ((mn0) obj).VqSO4Lt));
            case 3:
                xl0 xl0Var = (xl0) obj;
                String str = null;
                if (xl0Var == null) {
                    return PoseTrack_fr1.YjE2wtb2(new ci0(str, i3));
                }
                String str2 = xl0Var.f6rOkeW;
                int i4 = Q9kfryb7.f6rOkeW;
                return (str2 == null || str2.trim().isEmpty()) ? PoseTrack_fr1.YjE2wtb2(new ci0(str, i3)) : PoseTrack_fr1.YjE2wtb2(new ci0(str2, i3));
            case 4:
                return PoseTrack_fr1.YjE2wtb2(new bk0(i2, (ym0) obj));
            case 5:
                return PoseTrack_fr1.YjE2wtb2(new ii0(2, (Bundle) obj));
            case 6:
                return PoseTrack_fr1.YjE2wtb2(new ci0((String) obj, 4));
            default:
                return PoseTrack_fr1.vnhhF08tq(PoseTrack_fr1.DeqBrqJkz(PoseTrack_fr1.YjE2wtb2(new Bundle()), ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.x1EPk)).longValue(), TimeUnit.MILLISECONDS, (ScheduledExecutorService) obj), xUr1Qlpx.rj2oTU, kq.f6rOkeW);
        }
    }

    @Override // defpackage.rk0
    public final int ul9uLJUM() {
        switch (this.f6rOkeW) {
            case 0:
                return 2;
            case 1:
                return 8;
            case 2:
                return 58;
            case 3:
                return 15;
            case 4:
                return 25;
            case 5:
                return 30;
            case 6:
                return 31;
            default:
                return 49;
        }
    }
}
