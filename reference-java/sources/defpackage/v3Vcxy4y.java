package defpackage;

import java.Ads_io.OutputStream;

/* loaded from: classes.dex */
public final class v3Vcxy4y extends OutputStream {
    public final /* synthetic */ int ADIKda;

    private final void f6rOkeW(int i) {
    }

    private final void whjgU(int i) {
    }

    public final String toString() {
        switch (this.ADIKda) {
        }
        return "ByteStreams.nullOutputStream()";
    }

    @Override // java.Ads_io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        switch (this.ADIKda) {
            case 0:
                bArr.getClass();
                int i3 = i2 + i;
                int length = bArr.length;
                if (i < 0 || i3 < i || i3 > length) {
                    throw new IndexOutOfBoundsException((i < 0 || i > length) ? EffectDef_gFtJR2g0.rGxYDgGQl(i, length, "start index") : (i3 < 0 || i3 > length) ? EffectDef_gFtJR2g0.rGxYDgGQl(i3, length, "end index") : EffectDef_sZJ9jWcP.qLct9R1Ik("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i)));
                }
                return;
            default:
                bArr.getClass();
                PoseTrack_ATPsxy9L.JYycKj(i, i2 + i, bArr.length);
                return;
        }
    }

    @Override // java.Ads_io.OutputStream
    public final void write(byte[] bArr) {
        switch (this.ADIKda) {
            case 0:
                bArr.getClass();
                break;
            default:
                bArr.getClass();
                break;
        }
    }

    @Override // java.Ads_io.OutputStream
    public final void write(int i) {
        int i2 = this.ADIKda;
    }
}
