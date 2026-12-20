package defpackage;

import android.content.Context;
import android.view.View;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public final class UI_a40 extends UI_wm1 implements x8 {
    public final WeakHashMap AAWjF6fH;
    public final zm0 ETXmI;
    public final Context QVd7WzeM;

    public UI_a40(Context context, Set set, zm0 zm0Var) {
        super(set);
        this.AAWjF6fH = new WeakHashMap(1);
        this.QVd7WzeM = context;
        this.ETXmI = zm0Var;
    }

    @Override // defpackage.x8
    public final synchronized void xBmcM(w8 w8Var) {
        jjkMY231E(new z30(0, w8Var));
    }

    public final synchronized void zPZt4ZDH(View view) {
        try {
            WeakHashMap weakHashMap = this.AAWjF6fH;
            UI_y8 y8Var = (UI_y8) weakHashMap.get(view);
            if (y8Var == null) {
                UI_y8 y8Var2 = new UI_y8(this.QVd7WzeM, view);
                y8Var2.rGxYDgGQl.add(this);
                y8Var2.ul9uLJUM(3);
                weakHashMap.put(view, y8Var2);
                y8Var = y8Var2;
            }
            if (this.ETXmI.VIhQS3) {
                qc qcVar = PoseTrack_tc.jjkMY231E;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    long longValue = ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.EaMcrDf)).longValue();
                    Rpx5juwcg rpx5juwcg = y8Var.VqSO4Lt;
                    synchronized (rpx5juwcg.QVd7WzeM) {
                        rpx5juwcg.ADIKda = longValue;
                    }
                    return;
                }
            }
            Rpx5juwcg rpx5juwcg2 = y8Var.VqSO4Lt;
            long j = UI_y8.LjzdkTaiR;
            synchronized (rpx5juwcg2.QVd7WzeM) {
                rpx5juwcg2.ADIKda = j;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
