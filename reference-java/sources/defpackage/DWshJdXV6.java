package defpackage;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

/* loaded from: classes2.dex */
public final class DWshJdXV6 extends HandlerThread implements Handler.Callback {
    public Handler AAWjF6fH;
    public GLRender_x70 ADIKda;
    public RuntimeException ETXmI;
    public Error QVd7WzeM;
    public ipqtp yzolvGg;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        GLRender_x70 x70Var;
        int i = message.what;
        try {
            if (i == 1) {
                try {
                    try {
                        int i2 = message.arg1;
                        GLRender_x70 x70Var2 = this.ADIKda;
                        if (x70Var2 == null) {
                            throw null;
                        }
                        x70Var2.f6rOkeW(i2);
                        SurfaceTexture surfaceTexture = this.ADIKda.LyrUgTu;
                        surfaceTexture.getClass();
                        this.yzolvGg = new ipqtp(this, surfaceTexture, i2 != 0);
                        synchronized (this) {
                            notify();
                        }
                        return true;
                    } catch (j80 e) {
                        EffectDef_ZbzY8.VIhQS3("Failed to initialize placeholder surface", e);
                        this.ETXmI = new IllegalStateException(e);
                        synchronized (this) {
                            notify();
                        }
                    }
                } catch (Error e2) {
                    EffectDef_ZbzY8.VIhQS3("Failed to initialize placeholder surface", e2);
                    this.QVd7WzeM = e2;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e3) {
                    EffectDef_ZbzY8.VIhQS3("Failed to initialize placeholder surface", e3);
                    this.ETXmI = e3;
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i == 2) {
                try {
                    x70Var = this.ADIKda;
                } finally {
                    try {
                        return true;
                    } finally {
                    }
                }
                if (x70Var == null) {
                    throw null;
                }
                x70Var.whjgU();
                return true;
            }
            return true;
        } catch (Throwable th) {
            synchronized (this) {
                notify();
                throw th;
            }
        }
    }
}
