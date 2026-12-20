package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;

/* loaded from: classes2.dex */
public final class MediaCodec_l42 extends Handler {
    public final /* synthetic */ MediaCodec_n42 f6rOkeW;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public MediaCodec_l42(MediaCodec_n42 n42Var, Looper looper) {
        super(looper);
        this.f6rOkeW = n42Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0093 A[ORIG_RETURN, RETURN] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleMessage(Message message) {
        MediaCodec_m42 m42Var;
        MediaCodec_n42 n42Var = this.f6rOkeW;
        n42Var.getClass();
        int i = message.what;
        MediaCodec_m42 m42Var2 = null;
        if (i == 1) {
            m42Var = (MediaCodec_m42) message.obj;
            try {
                n42Var.ADIKda.queueInputBuffer(m42Var.f6rOkeW, 0, m42Var.whjgU, m42Var.ul9uLJUM, m42Var.l844Z);
            } catch (RuntimeException e) {
                lwH0w.u7AVZt5(n42Var.ETXmI, null, e);
            }
        } else {
            if (i != 2) {
                if (i == 3) {
                    n42Var.yzolvGg.f6rOkeW();
                } else if (i != 4) {
                    lwH0w.u7AVZt5(n42Var.ETXmI, null, new IllegalStateException(String.valueOf(i)));
                } else {
                    try {
                        n42Var.ADIKda.setParameters((Bundle) message.obj);
                    } catch (RuntimeException e2) {
                        lwH0w.u7AVZt5(n42Var.ETXmI, null, e2);
                    }
                }
                if (m42Var2 == null) {
                    ArrayDeque arrayDeque = MediaCodec_n42.wZgCypW;
                    synchronized (arrayDeque) {
                        arrayDeque.add(m42Var2);
                    }
                    return;
                }
                return;
            }
            m42Var = (MediaCodec_m42) message.obj;
            int i2 = m42Var.f6rOkeW;
            MediaCodec.CryptoInfo cryptoInfo = m42Var.ezDzCv6;
            long j = m42Var.ul9uLJUM;
            int i3 = m42Var.l844Z;
            try {
                if (Build.VERSION.SDK_INT >= 31) {
                    n42Var.ADIKda.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                } else {
                    synchronized (MediaCodec_n42.K9OlLG) {
                        n42Var.ADIKda.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                    }
                }
            } catch (RuntimeException e3) {
                lwH0w.u7AVZt5(n42Var.ETXmI, null, e3);
            }
        }
        m42Var2 = m42Var;
        if (m42Var2 == null) {
        }
    }
}
