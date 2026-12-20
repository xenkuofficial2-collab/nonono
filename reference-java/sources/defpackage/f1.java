package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class f1 extends er1 {
    static {
        PoseTrack_fr1.lfEweIeJ(f1.class);
    }

    public f1(rr rrVar, e1 e1Var) {
        ByteBuffer byteBuffer = rrVar.ADIKda;
        long limit = byteBuffer.limit();
        this.AAWjF6fH = rrVar;
        this.ETXmI = rrVar.whjgU();
        byteBuffer.position((int) (rrVar.whjgU() + limit));
        this.yzolvGg = rrVar.whjgU();
        this.ADIKda = e1Var;
    }

    @Override // defpackage.er1, java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.er1
    public final String toString() {
        String obj = this.AAWjF6fH.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(obj).length() + 7);
        sb.append("model(");
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
