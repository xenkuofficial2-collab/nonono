package defpackage;

import android.os.AsyncTask;
import java.util.ArrayDeque;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes2.dex */
public abstract class zs0 extends AsyncTask {
    public Net_M1A8Hm7 f6rOkeW;
    public final MediaCodec_khwFzL whjgU;

    public zs0(MediaCodec_khwFzL khwfzl) {
        this.whjgU = khwfzl;
    }

    @Override // android.os.AsyncTask
    /* renamed from: f6rOkeW, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        Net_M1A8Hm7 m1A8Hm7 = this.f6rOkeW;
        if (m1A8Hm7 != null) {
            m1A8Hm7.ETXmI = null;
            zs0 zs0Var = (zs0) ((ArrayDeque) m1A8Hm7.QVd7WzeM).poll();
            m1A8Hm7.ETXmI = zs0Var;
            if (zs0Var != null) {
                zs0Var.executeOnExecutor((ThreadPoolExecutor) m1A8Hm7.AAWjF6fH, new Object[0]);
            }
        }
    }
}
