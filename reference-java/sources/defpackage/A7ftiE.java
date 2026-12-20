package defpackage;

import java.Ads_io.FilterInputStream;
import java.Ads_io.InputStream;

/* loaded from: classes2.dex */
public final class A7ftiE extends FilterInputStream {
    public int ADIKda;

    public A7ftiE(InputStream inputStream, int i) {
        super(inputStream);
        this.ADIKda = i;
    }

    @Override // java.Ads_io.FilterInputStream, java.Ads_io.InputStream
    public final int available() {
        return Math.min(super.available(), this.ADIKda);
    }

    @Override // java.Ads_io.FilterInputStream, java.Ads_io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.ADIKda;
        if (i3 <= 0) {
            return -1;
        }
        int read = super.read(bArr, i, Math.min(i2, i3));
        if (read >= 0) {
            this.ADIKda -= read;
        }
        return read;
    }

    @Override // java.Ads_io.FilterInputStream, java.Ads_io.InputStream
    public final long skip(long j) {
        int skip = (int) super.skip(Math.min(j, this.ADIKda));
        if (skip >= 0) {
            this.ADIKda -= skip;
        }
        return skip;
    }

    @Override // java.Ads_io.FilterInputStream, java.Ads_io.InputStream
    public final int read() {
        if (this.ADIKda <= 0) {
            return -1;
        }
        int read = super.read();
        if (read >= 0) {
            this.ADIKda--;
        }
        return read;
    }
}
