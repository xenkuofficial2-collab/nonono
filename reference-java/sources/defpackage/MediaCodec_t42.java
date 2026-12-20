package defpackage;

import android.media.MediaCodec;

/* loaded from: classes2.dex */
public class MediaCodec_t42 extends LjpARBDf {
    public final int ADIKda;

    public MediaCodec_t42(IllegalStateException illegalStateException, MediaCodec_u42 u42Var) {
        super("Decoder failed: ".concat(String.valueOf(u42Var == null ? null : u42Var.f6rOkeW)), illegalStateException);
        boolean Ads_z = illegalStateException instanceof MediaCodec.CodecException;
        if (Ads_z) {
            ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
        }
        this.ADIKda = Ads_z ? ((MediaCodec.CodecException) illegalStateException).getErrorCode() : 0;
    }
}
