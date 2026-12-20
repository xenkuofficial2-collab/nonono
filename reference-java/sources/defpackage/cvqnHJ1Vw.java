package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class cvqnHJ1Vw {
    public final byte[] f6rOkeW;

    public cvqnHJ1Vw(int i, byte[] bArr) {
        switch (i) {
            case 1:
                this.f6rOkeW = new byte[256];
                for (int i2 = 0; i2 < 256; i2++) {
                    this.f6rOkeW[i2] = (byte) i2;
                }
                int i3 = 0;
                for (int i4 = 0; i4 < 256; i4++) {
                    byte[] bArr2 = this.f6rOkeW;
                    byte Ads_b = bArr2[i4];
                    i3 = (i3 + Ads_b + bArr[i4 % bArr.length]) & 255;
                    bArr2[i4] = bArr2[i3];
                    bArr2[i3] = Ads_b;
                }
                break;
            default:
                this.f6rOkeW = bArr;
                break;
        }
    }

    public long f6rOkeW(int i) {
        Iterator it = new yLL1s(0, 3, 1).iterator();
        long j = 0;
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return j;
            }
            int nextInt = vga4y9fVar.nextInt();
            int i2 = i + nextInt;
            if (i2 < 0) {
                break;
            }
            if (i2 >= this.f6rOkeW.length) {
                break;
            }
            j |= (r7[i2] & 255) << (nextInt * 8);
        }
        Analytics_hLre3N.wZgCypW("Truncated binary");
        return 0L;
    }
}
