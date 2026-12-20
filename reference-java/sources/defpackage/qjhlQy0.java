package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class qjhlQy0 extends FNuV1kd implements CEVfw {
    public final String ETXmI;
    public final qjhlQy0 LyrUgTu;
    public final Handler QVd7WzeM;
    public final boolean yzolvGg;

    public qjhlQy0(Handler handler, String str, boolean Ads_z) {
        this.QVd7WzeM = handler;
        this.ETXmI = str;
        this.yzolvGg = Ads_z;
        this.LyrUgTu = Ads_z ? this : new qjhlQy0(handler, str, true);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qjhlQy0)) {
            return false;
        }
        qjhlQy0 qjhlqy0 = (qjhlQy0) obj;
        return qjhlqy0.QVd7WzeM == this.QVd7WzeM && qjhlqy0.yzolvGg == this.yzolvGg;
    }

    public final int hashCode() {
        return (this.yzolvGg ? 1231 : 1237) ^ System.identityHashCode(this.QVd7WzeM);
    }

    @Override // defpackage.FNuV1kd
    public final void kYyJL6z(URTwCe9Pt uRTwCe9Pt, Runnable runnable) {
        if (this.QVd7WzeM.post(runnable)) {
            return;
        }
        wG8XtF(uRTwCe9Pt, runnable);
    }

    @Override // defpackage.FNuV1kd
    public final boolean nccOKIk2y(URTwCe9Pt uRTwCe9Pt) {
        return (this.yzolvGg && EffectDef_kpF3wsvz.efpUr(Looper.myLooper(), this.QVd7WzeM.getLooper())) ? false : true;
    }

    @Override // defpackage.CEVfw
    public final void qLct9R1Ik(long j, PoseTrack_fPHcPXCO fphcpxco) {
        Ads_z71 z71Var = new Ads_z71(fphcpxco, 2, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.QVd7WzeM.postDelayed(z71Var, j)) {
            fphcpxco.O6GpiiET(new Graphics_LOUczobE(this, 22, z71Var));
        } else {
            wG8XtF(fphcpxco.yzolvGg, z71Var);
        }
    }

    @Override // defpackage.FNuV1kd
    public final String toString() {
        qjhlQy0 qjhlqy0;
        String str;
        NYQxJsd nYQxJsd = c3510L.f6rOkeW;
        qjhlQy0 qjhlqy02 = K7AczM5.f6rOkeW;
        if (this == qjhlqy02) {
            str = "Dispatchers.Main";
        } else {
            try {
                qjhlqy0 = qjhlqy02.LyrUgTu;
            } catch (UnsupportedOperationException unused) {
                qjhlqy0 = null;
            }
            str = this == qjhlqy0 ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String str2 = this.ETXmI;
        if (str2 == null) {
            str2 = this.QVd7WzeM.toString();
        }
        return this.yzolvGg ? v9PYFr2V.AAWjF6fH(str2, ".immediate") : str2;
    }

    @Override // defpackage.CEVfw
    public final rdD7DNZX7 ul9uLJUM(long j, wW5EYZ ww5eyz, URTwCe9Pt uRTwCe9Pt) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.QVd7WzeM.postDelayed(ww5eyz, j)) {
            return new mu8dS(this, 0, ww5eyz);
        }
        wG8XtF(uRTwCe9Pt, ww5eyz);
        return cIgPAVRt.ADIKda;
    }

    public final void wG8XtF(URTwCe9Pt uRTwCe9Pt, Runnable runnable) {
        EffectDef_gFtJR2g0.v1apS(uRTwCe9Pt, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        NYQxJsd nYQxJsd = c3510L.f6rOkeW;
        Mw1GEbyG.QVd7WzeM.kYyJL6z(uRTwCe9Pt, runnable);
    }

    public qjhlQy0(Handler handler) {
        this(handler, null, false);
    }
}
