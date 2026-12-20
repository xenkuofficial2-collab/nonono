package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* loaded from: classes.dex */
public abstract class zSahf extends Service implements fQrfCTWK {
    public final GLRender_lv1 ADIKda = new GLRender_lv1(this);

    @Override // defpackage.fQrfCTWK
    public final jS1gP9Y HFMOOd6dn() {
        return (jS1gP9Y) this.ADIKda.AAWjF6fH;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        GLRender_lv1 lv1Var = this.ADIKda;
        lv1Var.getClass();
        lv1Var.YjE2wtb2(uWFZd8.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        GLRender_lv1 lv1Var = this.ADIKda;
        lv1Var.getClass();
        lv1Var.YjE2wtb2(uWFZd8.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        GLRender_lv1 lv1Var = this.ADIKda;
        lv1Var.getClass();
        lv1Var.YjE2wtb2(uWFZd8.ON_STOP);
        lv1Var.YjE2wtb2(uWFZd8.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        GLRender_lv1 lv1Var = this.ADIKda;
        lv1Var.getClass();
        lv1Var.YjE2wtb2(uWFZd8.ON_START);
        super.onStart(intent, i);
    }
}
