package defpackage;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.Window;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class p7 {
    public Dialog HFMOOd6dn;
    public final Ads_nv UgSSdblux;
    public final ce280h ezDzCv6;
    public final Application f6rOkeW;
    public final v01 l844Z;
    public ck pCMOplmOO;
    public final nh ul9uLJUM;
    public final gl whjgU;
    public final AtomicBoolean ADIKda = new AtomicBoolean();
    public final AtomicReference AAWjF6fH = new AtomicReference();
    public final AtomicReference QVd7WzeM = new AtomicReference();
    public final AtomicReference ETXmI = new AtomicReference();
    public boolean yzolvGg = false;
    public boolean LyrUgTu = false;

    public p7(Application application, gl glVar, ce280h ce280hVar, nh nhVar, v01 v01Var, Ads_nv nvVar) {
        this.f6rOkeW = application;
        this.whjgU = glVar;
        this.ezDzCv6 = ce280hVar;
        this.ul9uLJUM = nhVar;
        this.l844Z = v01Var;
        this.UgSSdblux = nvVar;
    }

    public final void ezDzCv6(ft0 ft0Var) {
        m6 m6Var = (m6) this.AAWjF6fH.getAndSet(null);
        if (m6Var == null) {
            return;
        }
        if (!this.yzolvGg) {
            String message = ft0Var.getMessage();
            boolean Ads_z = this.LyrUgTu;
            Ads_nv nvVar = this.UgSSdblux;
            if (Ads_z) {
                nvVar.f6rOkeW((Queue) nvVar.ADIKda.get(), 10, 11, message);
            } else {
                nvVar.f6rOkeW((Queue) nvVar.HFMOOd6dn.get(), 4, 5, message);
            }
        }
        m6Var.K9OlLG(ft0Var.f6rOkeW());
    }

    public final void f6rOkeW(Activity activity, dnhQuq5 dnhquq5) {
        yy.f6rOkeW();
        ((Queue) this.UgSSdblux.pCMOplmOO.get()).add(Long.valueOf(System.currentTimeMillis()));
        int i = 0;
        if (!this.ADIKda.compareAndSet(false, true)) {
            ft0 ft0Var = new ft0(3, true != this.yzolvGg ? "ConsentForm#show can only be invoked once." : "Privacy options form Net_is being loading. Please try again later.");
            ul9uLJUM(ft0Var);
            ft0Var.f6rOkeW();
            dnhquq5.f6rOkeW();
            return;
        }
        ck ckVar = this.pCMOplmOO;
        Net_bTOPMZH btopmzh = ckVar.AAWjF6fH;
        Objects.requireNonNull(btopmzh);
        ckVar.ADIKda.post(new Graphics_ni(btopmzh, i));
        w5 w5Var = new w5(this, activity);
        this.f6rOkeW.registerActivityLifecycleCallbacks(w5Var);
        this.ETXmI.set(w5Var);
        this.whjgU.f6rOkeW = activity;
        Dialog dialog = new Dialog(activity, R.style.Theme.Translucent.NoTitleBar);
        dialog.setContentView(this.pCMOplmOO);
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        if (window == null) {
            ft0 ft0Var2 = new ft0(3, "Activity with null windows Net_is passed in.");
            ul9uLJUM(ft0Var2);
            ft0Var2.f6rOkeW();
            dnhquq5.f6rOkeW();
            return;
        }
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setFlags(16777216, 16777216);
        PoseTrack_RG1xsfDXV.VqSO4Lt(window, false);
        this.QVd7WzeM.set(dnhquq5);
        dialog.show();
        this.HFMOOd6dn = dialog;
        this.pCMOplmOO.f6rOkeW("UMP_messagePresented", "");
        ul9uLJUM(null);
    }

    public final void ul9uLJUM(ft0 ft0Var) {
        if (this.yzolvGg) {
            return;
        }
        String message = ft0Var == null ? null : ft0Var.getMessage();
        boolean Ads_z = this.LyrUgTu;
        Ads_nv nvVar = this.UgSSdblux;
        if (Ads_z) {
            nvVar.f6rOkeW((Queue) nvVar.ADIKda.get(), 10, 11, message);
        } else {
            nvVar.f6rOkeW((Queue) nvVar.pCMOplmOO.get(), 6, 7, message);
        }
    }

    public final void whjgU(ujfDy ujfdy, vCWrI7s vcwri7s) {
        v01 v01Var = this.l844Z;
        gl glVar = (gl) ((l32) v01Var.AAWjF6fH).ul9uLJUM();
        Handler handler = yy.f6rOkeW;
        PoseTrack_WFQv2VwP.wG8XtF(handler);
        this.pCMOplmOO = new ck(glVar, handler, ((t1) v01Var.QVd7WzeM).ul9uLJUM());
        boolean Ads_z = this.yzolvGg;
        Ads_nv nvVar = this.UgSSdblux;
        if (!Ads_z) {
            ((Queue) nvVar.AAWjF6fH.get()).add(Long.valueOf(System.currentTimeMillis()));
        }
        ck ckVar = this.pCMOplmOO;
        ckVar.setBackgroundColor(0);
        ckVar.getSettings().setJavaScriptEnabled(true);
        ckVar.getSettings().setAllowFileAccess(false);
        ckVar.getSettings().setAllowContentAccess(false);
        ckVar.setWebViewClient(new Graphics_aj(ckVar));
        if (!this.yzolvGg) {
            nvVar.f6rOkeW((Queue) nvVar.AAWjF6fH.get(), 3, 2, null);
        }
        this.AAWjF6fH.set(new m6(ujfdy, vcwri7s));
        ck ckVar2 = this.pCMOplmOO;
        nh nhVar = this.ul9uLJUM;
        ckVar2.loadDataWithBaseURL(nhVar.f6rOkeW, nhVar.whjgU, "text/html", "UTF-8", null);
        handler.postDelayed(new UI_Q0IZm(21, this), 10000L);
    }
}
