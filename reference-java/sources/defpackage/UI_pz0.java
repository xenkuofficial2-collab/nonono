package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import java.Ads_io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class UI_pz0 implements UI_nz0 {
    public final boolean HFMOOd6dn;
    public final Executor UgSSdblux;
    public final p01 ezDzCv6;
    public final ku0 f6rOkeW;
    public final ExecutorService l844Z;
    public final AtomicReference pCMOplmOO = new AtomicReference("2.960507516.-1");
    public final f11 ul9uLJUM;
    public final i01 whjgU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [k81] */
    public UI_pz0(ku0 ku0Var, i01 i01Var, p01 p01Var, f11 f11Var, ExecutorService executorService, zv0 zv0Var) {
        this.f6rOkeW = ku0Var;
        this.whjgU = i01Var;
        this.ezDzCv6 = p01Var;
        this.ul9uLJUM = f11Var;
        this.l844Z = executorService;
        boolean IlzY9q = zv0Var.IlzY9q();
        this.HFMOOd6dn = IlzY9q;
        this.UgSSdblux = IlzY9q ? new k81(executorService) : executorService;
    }

    @Override // defpackage.UI_nz0
    public final o81 HFMOOd6dn(Context context, String str, View view) {
        return PoseTrack_fr1.IexGxNR(new UI_z60(this, context, str, view, 4), this.UgSSdblux);
    }

    @Override // defpackage.UI_nz0
    public final o81 UgSSdblux(Context context) {
        return PoseTrack_fr1.IexGxNR(new Billing_n5(this, 15, context), this.l844Z);
    }

    @Override // defpackage.UI_nz0
    public final void ezDzCv6(InputEvent inputEvent) {
        UI_iu0 whjgU = this.f6rOkeW.whjgU();
        f11 f11Var = this.ul9uLJUM;
        if (whjgU == null) {
            f11Var.whjgU(15004);
            return;
        }
        if (inputEvent instanceof MotionEvent) {
            if (this.HFMOOd6dn) {
                this.UgSSdblux.execute(new WorkMgr_Kbtp3P(21, this, whjgU, MotionEvent.obtain((MotionEvent) inputEvent)));
            } else {
                try {
                    whjgU.QVd7WzeM((MotionEvent) inputEvent);
                } catch (ju0 e) {
                    f11Var.ul9uLJUM(15005, e);
                }
            }
        }
    }

    @Override // defpackage.UI_nz0
    public final String f6rOkeW() {
        return (String) this.pCMOplmOO.get();
    }

    @Override // defpackage.UI_nz0
    public final int l844Z() {
        return 3;
    }

    @Override // defpackage.UI_nz0
    public final v71 ul9uLJUM() {
        v71 rj2oTU = v71.rj2oTU(this.whjgU.ul9uLJUM());
        dz0 dz0Var = dz0.HFMOOd6dn;
        t71 t71Var = t71.ADIKda;
        final int i = 0;
        g71 nxY6Wnl = PoseTrack_fr1.nxY6Wnl(PoseTrack_fr1.vnhhF08tq(PoseTrack_fr1.jFnKp(rj2oTU, Throwable.class, dz0Var, t71Var), new h21(this) { // from class: oz0
            public final /* synthetic */ UI_pz0 whjgU;

            {
                this.whjgU = this;
            }

            @Override // defpackage.h21
            public final Object apply(Object obj) {
                int i2 = i;
                UI_pz0 pz0Var = this.whjgU;
                switch (i2) {
                    case 0:
                        hx0 hx0Var = (hx0) obj;
                        if (pz0Var.ezDzCv6.f6rOkeW(hx0Var) && hx0Var != null) {
                            return new Boolean(true);
                        }
                        pz0Var.ul9uLJUM.whjgU(15003);
                        throw new FVZOGnye(1);
                    default:
                        fu0 fu0Var = (fu0) obj;
                        if (fu0Var == null) {
                            throw new FVZOGnye(3);
                        }
                        File file = fu0Var.whjgU;
                        if (Build.VERSION.SDK_INT >= 34) {
                            file.setReadOnly();
                        }
                        pz0Var.ul9uLJUM.UgSSdblux(15002, new UI_qs(pz0Var, 27, fu0Var));
                        return new Boolean(true);
                }
            }
        }, t71Var), new th(15, this), t71Var);
        final int i2 = 1;
        return PoseTrack_fr1.vnhhF08tq(PoseTrack_fr1.vnhhF08tq(nxY6Wnl, new h21(this) { // from class: oz0
            public final /* synthetic */ UI_pz0 whjgU;

            {
                this.whjgU = this;
            }

            @Override // defpackage.h21
            public final Object apply(Object obj) {
                int i22 = i2;
                UI_pz0 pz0Var = this.whjgU;
                switch (i22) {
                    case 0:
                        hx0 hx0Var = (hx0) obj;
                        if (pz0Var.ezDzCv6.f6rOkeW(hx0Var) && hx0Var != null) {
                            return new Boolean(true);
                        }
                        pz0Var.ul9uLJUM.whjgU(15003);
                        throw new FVZOGnye(1);
                    default:
                        fu0 fu0Var = (fu0) obj;
                        if (fu0Var == null) {
                            throw new FVZOGnye(3);
                        }
                        File file = fu0Var.whjgU;
                        if (Build.VERSION.SDK_INT >= 34) {
                            file.setReadOnly();
                        }
                        pz0Var.ul9uLJUM.UgSSdblux(15002, new UI_qs(pz0Var, 27, fu0Var));
                        return new Boolean(true);
                }
            }
        }, t71Var), dz0.UgSSdblux, t71Var);
    }

    @Override // defpackage.UI_nz0
    public final o81 whjgU(Context context, View view, Activity activity) {
        return PoseTrack_fr1.IexGxNR(new UI_z60(this, context, view, activity, 3), this.l844Z);
    }
}
