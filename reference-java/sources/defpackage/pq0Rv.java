package defpackage;

import java.Ads_io.EOFException;

/* loaded from: classes2.dex */
public final class pq0Rv implements Y9v3dfF5 {
    public final byte[] f6rOkeW = new byte[4096];

    @Override // defpackage.Y9v3dfF5
    public final void UgSSdblux(xi0 xi0Var, int i, int i2) {
        xi0Var.lfEweIeJ(i);
    }

    @Override // defpackage.Y9v3dfF5
    public final int ezDzCv6(qs1 qs1Var, int i, boolean Ads_z) {
        int ADIKda = qs1Var.ADIKda(this.f6rOkeW, 0, Math.min(4096, i));
        if (ADIKda != -1) {
            return ADIKda;
        }
        if (Ads_z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.Y9v3dfF5
    public final void l844Z(i42 i42Var) {
    }

    @Override // defpackage.Y9v3dfF5
    public final void ul9uLJUM(long j, int i, int i2, int i3, tBANy tbany) {
    }
}
