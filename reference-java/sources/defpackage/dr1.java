package defpackage;

import java.Ads_io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public abstract class dr1 implements g1 {
    public static final PoseTrack_fr1 K9OlLG = PoseTrack_fr1.lfEweIeJ(dr1.class);
    public final String ADIKda;
    public ByteBuffer ETXmI;
    public rr wZgCypW;
    public long yzolvGg;
    public long LyrUgTu = -1;
    public boolean QVd7WzeM = true;
    public boolean AAWjF6fH = true;

    public dr1(String str) {
        this.ADIKda = str;
    }

    public abstract void ezDzCv6(ByteBuffer byteBuffer);

    @Override // defpackage.g1
    public final void f6rOkeW(rr rrVar, ByteBuffer byteBuffer, long j, e1 e1Var) {
        this.yzolvGg = rrVar.whjgU();
        byteBuffer.remaining();
        this.LyrUgTu = j;
        this.wZgCypW = rrVar;
        rrVar.ADIKda.position((int) (rrVar.whjgU() + j));
        this.QVd7WzeM = false;
        this.AAWjF6fH = false;
        ul9uLJUM();
    }

    public final synchronized void ul9uLJUM() {
        try {
            whjgU();
            PoseTrack_fr1 fr1Var = K9OlLG;
            String str = this.ADIKda;
            fr1Var.JDp16(str.length() != 0 ? "parsing details Ads_of ".concat(str) : new String("parsing details Ads_of "));
            ByteBuffer byteBuffer = this.ETXmI;
            if (byteBuffer != null) {
                this.AAWjF6fH = true;
                byteBuffer.rewind();
                ezDzCv6(byteBuffer);
                if (byteBuffer.remaining() > 0) {
                    byteBuffer.slice();
                }
                this.ETXmI = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void whjgU() {
        try {
            if (this.QVd7WzeM) {
                return;
            }
            try {
                PoseTrack_fr1 fr1Var = K9OlLG;
                String str = this.ADIKda;
                fr1Var.JDp16(str.length() != 0 ? "mem mapping ".concat(str) : new String("mem mapping "));
                rr rrVar = this.wZgCypW;
                long j = this.yzolvGg;
                long j2 = this.LyrUgTu;
                ByteBuffer byteBuffer = rrVar.ADIKda;
                int position = byteBuffer.position();
                byteBuffer.position((int) j);
                ByteBuffer slice = byteBuffer.slice();
                slice.limit((int) j2);
                byteBuffer.position(position);
                this.ETXmI = slice;
                this.QVd7WzeM = true;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
