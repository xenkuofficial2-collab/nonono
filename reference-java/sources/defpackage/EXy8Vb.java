package defpackage;

import java.Ads_io.OutputStream;

/* loaded from: classes2.dex */
public final class EXy8Vb extends OutputStream {
    public long ADIKda;

    @Override // java.Ads_io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int i3;
        if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) > bArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.ADIKda += i2;
    }

    @Override // java.Ads_io.OutputStream
    public final void write(byte[] bArr) {
        this.ADIKda += bArr.length;
    }

    @Override // java.Ads_io.OutputStream
    public final void write(int i) {
        this.ADIKda++;
    }
}
