package defpackage;

import android.content.Context;
import android.os.Looper;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;

/* loaded from: classes2.dex */
public final class WorkMgr_MmKZ60O implements Runnable {
    public final int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final Object QVd7WzeM;

    public WorkMgr_MmKZ60O(List list, int i, Throwable th) {
        this.ADIKda = 0;
        EffectDef_merbN6e.v1apS(list, "initCallbacks cannot be null");
        this.QVd7WzeM = new ArrayList(list);
        this.AAWjF6fH = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g4 g4Var;
        int i = 0;
        switch (this.ADIKda) {
            case 0:
                ArrayList arrayList = (ArrayList) this.QVd7WzeM;
                int size = arrayList.size();
                if (this.AAWjF6fH != 1) {
                    while (i < size) {
                        ((wyF7IHVMV) arrayList.get(i)).f6rOkeW();
                        i++;
                    }
                    break;
                } else {
                    for (int i2 = 0; i2 < size; i2++) {
                        ((wyF7IHVMV) arrayList.get(i2)).whjgU();
                    }
                    break;
                }
            case 1:
                ((SystemForegroundService) this.QVd7WzeM).yzolvGg.cancel(this.AAWjF6fH);
                break;
            case 2:
                ((sm6AP4URp) this.QVd7WzeM).UgSSdblux(this.AAWjF6fH);
                break;
            case 3:
                int i3 = this.AAWjF6fH;
                v6 v6Var = (v6) this.QVd7WzeM;
                if (i3 > 0) {
                    try {
                        Thread.sleep(i3 * 1000);
                    } catch (InterruptedException unused) {
                    }
                }
                try {
                    Context context = v6Var.f6rOkeW;
                    g4Var = PoseTrack_fr1.wG8XtF(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
                } catch (Throwable unused2) {
                    g4Var = null;
                }
                v6 v6Var2 = (v6) this.QVd7WzeM;
                v6Var2.pCMOplmOO = g4Var;
                int i4 = this.AAWjF6fH;
                if (i4 < 4) {
                    if (g4Var == null || !g4Var.RB9Whqf() || g4Var.Kw4VCW3().equals("0000000000000000000000000000000000000000000000000000000000000000") || !g4Var.hRCPsn() || !g4Var.ZcicS().nccOKIk2y() || g4Var.ZcicS().efpUr() == -2) {
                        int i5 = i4 + 1;
                        if (v6Var2.ETXmI) {
                            Future<?> submit = v6Var2.whjgU.submit(new WorkMgr_MmKZ60O(v6Var2, i5, 3));
                            if (i5 == 0) {
                                v6Var2.ADIKda = submit;
                                break;
                            }
                        }
                    }
                }
                break;
            case 4:
                fd fdVar = (fd) this.QVd7WzeM;
                int i6 = this.AAWjF6fH;
                da0 da0Var = fdVar.ul9uLJUM;
                if (da0Var != null) {
                    Analytics_xm f6rOkeW = da0Var.f6rOkeW();
                    f6rOkeW.kYyJL6z("action", "cct_nav");
                    f6rOkeW.kYyJL6z("cct_navs", String.valueOf(i6));
                    f6rOkeW.nccOKIk2y();
                    break;
                }
                break;
            case 5:
                UI_wq wqVar = (UI_wq) this.QVd7WzeM;
                int i7 = this.AAWjF6fH;
                Graphics_cr crVar = wqVar.u7AVZt5;
                if (crVar != null) {
                    crVar.onWindowVisibilityChanged(i7);
                    break;
                }
                break;
            case 6:
                UI_pr prVar = (UI_pr) this.QVd7WzeM;
                int Ads_i8 = this.AAWjF6fH;
                Graphics_cr crVar2 = prVar.wZgCypW;
                if (crVar2 != null) {
                    crVar2.onWindowVisibilityChanged(Ads_i8);
                    break;
                }
                break;
            case 7:
                ((hz0) this.QVd7WzeM).whjgU(this.AAWjF6fH + 1);
                break;
            case 8:
                MediaCodec_yw1 yw1Var = (MediaCodec_yw1) this.QVd7WzeM;
                int UI_i9 = yw1Var.ADIKda[this.AAWjF6fH].f6rOkeW.AAWjF6fH;
                MLInfer_a02 a02Var = yw1Var.wDcZsq;
                a02Var.rj2oTU(a02Var.kYyJL6z(), 1033, new jz1(i));
                break;
            default:
                c62 c62Var = (c62) this.QVd7WzeM;
                int i10 = this.AAWjF6fH;
                c62Var.getClass();
                String str = to0.f6rOkeW;
                su1 su1Var = (su1) c62Var.whjgU;
                pu1 pu1Var = new pu1(i10);
                Graphics_YAHK1u yAHK1u = su1Var.ADIKda.j8bBm6Bc;
                PoseTrack_ATPsxy9L.QsFrG(Looper.myLooper() == ((rm0) yAHK1u.ezDzCv6).f6rOkeW.getLooper());
                yAHK1u.f6rOkeW++;
                UI_ut utVar = new UI_ut(yAHK1u, 6, pu1Var);
                rm0 rm0Var = (rm0) yAHK1u.whjgU;
                if (rm0Var.f6rOkeW.getLooper().getThread().isAlive()) {
                    rm0Var.HFMOOd6dn(utVar);
                }
                yAHK1u.Nz1TwXGk(Integer.valueOf(i10));
                break;
        }
    }

    public /* synthetic */ WorkMgr_MmKZ60O(MediaCodec_yw1 yw1Var, int i, boolean Ads_z) {
        this.ADIKda = 8;
        this.QVd7WzeM = yw1Var;
        this.AAWjF6fH = i;
    }

    public /* synthetic */ WorkMgr_MmKZ60O(Object obj, int i, int i2) {
        this.ADIKda = i2;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = i;
    }
}
