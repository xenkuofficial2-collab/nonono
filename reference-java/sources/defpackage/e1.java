package defpackage;

import java.Ads_io.EOFException;
import java.Ads_io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public abstract class e1 {
    public static final Logger whjgU = Logger.getLogger(e1.class.getName());
    public final fhuwURNv f6rOkeW = new fhuwURNv(3);

    /* JADX WARN: Multi-variable type inference failed */
    public final g1 f6rOkeW(rr rrVar, er1 er1Var) {
        int f6rOkeW;
        long limit;
        g1 j1Var;
        g1 g1Var;
        long whjgU2 = rrVar.whjgU();
        ByteBuffer byteBuffer = rrVar.ADIKda;
        fhuwURNv fhuwurnv = this.f6rOkeW;
        ((ByteBuffer) fhuwurnv.get()).rewind().limit(8);
        do {
            f6rOkeW = rrVar.f6rOkeW((ByteBuffer) fhuwurnv.get());
            if (f6rOkeW == 8) {
                ((ByteBuffer) fhuwurnv.get()).rewind();
                long nccOKIk2y = PoseTrack_WFQv2VwP.nccOKIk2y((ByteBuffer) fhuwurnv.get());
                if (nccOKIk2y < 8 && nccOKIk2y > 1) {
                    Level level = Level.SEVERE;
                    StringBuilder sb = new StringBuilder(80);
                    sb.append("Plausibility check failed: size < 8 (size = ");
                    sb.append(nccOKIk2y);
                    sb.append("). Stop parsing!");
                    whjgU.logp(level, "com.coremedia.iso.AbstractBoxParser", "parseBox", sb.toString());
                    return null;
                }
                byte[] bArr = new byte[4];
                ((ByteBuffer) fhuwurnv.get()).get(bArr);
                try {
                    String str = new String(bArr, "ISO-8859-1");
                    if (nccOKIk2y == 1) {
                        ((ByteBuffer) fhuwurnv.get()).limit(16);
                        rrVar.f6rOkeW((ByteBuffer) fhuwurnv.get());
                        ((ByteBuffer) fhuwurnv.get()).position(8);
                        limit = PoseTrack_WFQv2VwP.lfEweIeJ((ByteBuffer) fhuwurnv.get()) - 16;
                    } else {
                        limit = nccOKIk2y == 0 ? byteBuffer.limit() - rrVar.whjgU() : nccOKIk2y - 8;
                    }
                    if ("uuid".equals(str)) {
                        ((ByteBuffer) fhuwurnv.get()).limit(((ByteBuffer) fhuwurnv.get()).limit() + 16);
                        rrVar.f6rOkeW((ByteBuffer) fhuwurnv.get());
                        byte[] bArr2 = new byte[16];
                        for (int position = ((ByteBuffer) fhuwurnv.get()).position() - 16; position < ((ByteBuffer) fhuwurnv.get()).position(); position++) {
                            bArr2[position - (((ByteBuffer) fhuwurnv.get()).position() - 16)] = ((ByteBuffer) fhuwurnv.get()).get(position);
                        }
                        limit -= 16;
                    }
                    long j = limit;
                    if (er1Var instanceof g1) {
                    }
                    if ("moov".equals(str)) {
                        j1Var = new h1();
                    } else {
                        if ("mvhd".equals(str)) {
                            i1 i1Var = new i1("mvhd");
                            i1Var.v1apS = 1.0d;
                            i1Var.LjzdkTaiR = 1.0f;
                            i1Var.kYyJL6z = ir1.AAWjF6fH;
                            g1Var = i1Var;
                            ((ByteBuffer) fhuwurnv.get()).rewind();
                            g1Var.f6rOkeW(rrVar, (ByteBuffer) fhuwurnv.get(), j, this);
                            return g1Var;
                        }
                        j1Var = new j1(str, 0);
                    }
                    g1Var = j1Var;
                    ((ByteBuffer) fhuwurnv.get()).rewind();
                    g1Var.f6rOkeW(rrVar, (ByteBuffer) fhuwurnv.get(), j, this);
                    return g1Var;
                } catch (UnsupportedEncodingException e) {
                    MLInfer_w0AmcI.wZgCypW(e);
                    return null;
                }
            }
        } while (f6rOkeW >= 0);
        byteBuffer.position((int) whjgU2);
        throw new EOFException();
    }
}
