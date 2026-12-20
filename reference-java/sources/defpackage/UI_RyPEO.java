package defpackage;

import android.os.Build;
import android.view.View;
import java.util.List;

/* loaded from: classes.dex */
public final class UI_RyPEO extends IkXwYNXjC implements Runnable, UI_IvJGt, View.OnAttachStateChangeListener {
    public boolean ETXmI;
    public UI_E9psu LyrUgTu;
    public final UI_DVH0zZ QVd7WzeM;
    public boolean yzolvGg;

    public UI_RyPEO(UI_DVH0zZ dVH0zZ) {
        super(!dVH0zZ.rj2oTU ? 1 : 0);
        this.QVd7WzeM = dVH0zZ;
    }

    @Override // defpackage.IkXwYNXjC
    public final WorkMgr_UtE8I3HR0 ADIKda(oYz3mvg60 oyz3mvg60, WorkMgr_UtE8I3HR0 utE8I3HR0) {
        this.ETXmI = false;
        return utE8I3HR0;
    }

    @Override // defpackage.IkXwYNXjC
    public final UI_E9psu HFMOOd6dn(UI_E9psu e9psu, List list) {
        UI_DVH0zZ dVH0zZ = this.QVd7WzeM;
        UI_DVH0zZ.f6rOkeW(dVH0zZ, e9psu);
        return dVH0zZ.rj2oTU ? UI_E9psu.whjgU : e9psu;
    }

    @Override // defpackage.IkXwYNXjC
    public final void UgSSdblux() {
        this.ETXmI = true;
        this.yzolvGg = true;
    }

    @Override // defpackage.IkXwYNXjC
    public final void l844Z(oYz3mvg60 oyz3mvg60) {
        this.ETXmI = false;
        this.yzolvGg = false;
        UI_E9psu e9psu = this.LyrUgTu;
        if (oyz3mvg60.f6rOkeW.f6rOkeW() > 0 && e9psu != null) {
            UI_egEfn egefn = e9psu.f6rOkeW;
            UI_DVH0zZ dVH0zZ = this.QVd7WzeM;
            dVH0zZ.qLct9R1Ik.UgSSdblux(EffectDef_SzY3wFc.JDp16(egefn.HFMOOd6dn(8)));
            dVH0zZ.VqSO4Lt.UgSSdblux(EffectDef_SzY3wFc.JDp16(egefn.HFMOOd6dn(8)));
            UI_DVH0zZ.f6rOkeW(dVH0zZ, e9psu);
        }
        this.LyrUgTu = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // defpackage.UI_IvJGt
    public final UI_E9psu pCMOplmOO(View view, UI_E9psu e9psu) {
        this.LyrUgTu = e9psu;
        UI_DVH0zZ dVH0zZ = this.QVd7WzeM;
        dcU7yW dcu7yw = dVH0zZ.VqSO4Lt;
        UI_egEfn egefn = e9psu.f6rOkeW;
        dcu7yw.UgSSdblux(EffectDef_SzY3wFc.JDp16(egefn.HFMOOd6dn(8)));
        if (this.ETXmI) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.yzolvGg) {
            dVH0zZ.qLct9R1Ik.UgSSdblux(EffectDef_SzY3wFc.JDp16(egefn.HFMOOd6dn(8)));
            UI_DVH0zZ.f6rOkeW(dVH0zZ, e9psu);
        }
        return dVH0zZ.rj2oTU ? UI_E9psu.whjgU : e9psu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.ETXmI) {
            this.ETXmI = false;
            this.yzolvGg = false;
            UI_E9psu e9psu = this.LyrUgTu;
            if (e9psu != null) {
                UI_DVH0zZ dVH0zZ = this.QVd7WzeM;
                dVH0zZ.qLct9R1Ik.UgSSdblux(EffectDef_SzY3wFc.JDp16(e9psu.f6rOkeW.HFMOOd6dn(8)));
                UI_DVH0zZ.f6rOkeW(dVH0zZ, e9psu);
                this.LyrUgTu = null;
            }
        }
    }
}
