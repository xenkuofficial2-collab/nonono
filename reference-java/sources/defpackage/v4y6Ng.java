package defpackage;

import android.os.Trace;

/* loaded from: classes2.dex */
public final class v4y6Ng {
    public final /* synthetic */ MediaCodec_gl4grg ezDzCv6;
    public final /* synthetic */ MediaCodec_r42 f6rOkeW;
    public final /* synthetic */ int whjgU;

    public v4y6Ng(MediaCodec_gl4grg gl4grgVar, MediaCodec_r42 r42Var, int i, long j) {
        this.f6rOkeW = r42Var;
        this.whjgU = i;
        this.ezDzCv6 = gl4grgVar;
    }

    public final void f6rOkeW() {
        MediaCodec_gl4grg gl4grgVar = this.ezDzCv6;
        gl4grgVar.getClass();
        Trace.beginSection("dropVideoBuffer");
        this.f6rOkeW.AAWjF6fH(this.whjgU);
        Trace.endSection();
        gl4grgVar.qKXwb9(0, 1);
    }
}
