package defpackage;

import java.Ads_io.BufferedInputStream;
import java.Ads_io.FilterInputStream;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;

/* loaded from: classes2.dex */
public final class y0 extends FilterInputStream {
    public long AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public long QVd7WzeM;

    public y0(InputStream inputStream, long j) {
        super(inputStream);
        this.QVd7WzeM = -1L;
        inputStream.getClass();
        PoseTrack_ATPsxy9L.HyZdy("limit must be non-negative", j >= 0);
        this.AAWjF6fH = j;
    }

    @Override // java.Ads_io.FilterInputStream, java.Ads_io.InputStream
    public int available() {
        switch (this.ADIKda) {
            case 1:
                return (int) Math.min(((FilterInputStream) this).in.available(), this.AAWjF6fH);
            default:
                return super.available();
        }
    }

    @Override // java.Ads_io.FilterInputStream, java.Ads_io.InputStream
    public synchronized void mark(int i) {
        switch (this.ADIKda) {
            case 1:
                synchronized (this) {
                    ((FilterInputStream) this).in.mark(i);
                    this.QVd7WzeM = this.AAWjF6fH;
                }
                return;
            default:
                super.mark(i);
                return;
        }
    }

    @Override // java.Ads_io.FilterInputStream, java.Ads_io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        switch (this.ADIKda) {
            case 0:
                int read = super.read(bArr, i, i2);
                if (read != -1) {
                    this.QVd7WzeM += read;
                }
                return read;
            default:
                long j = this.AAWjF6fH;
                if (j == 0) {
                    return -1;
                }
                int read2 = ((FilterInputStream) this).in.read(bArr, i, (int) Math.min(i2, j));
                if (read2 != -1) {
                    this.AAWjF6fH -= read2;
                }
                return read2;
        }
    }

    @Override // java.Ads_io.FilterInputStream, java.Ads_io.InputStream
    public synchronized void reset() {
        switch (this.ADIKda) {
            case 1:
                synchronized (this) {
                    if (!((FilterInputStream) this).in.markSupported()) {
                        throw new IOException("Mark not supported");
                    }
                    if (this.QVd7WzeM == -1) {
                        throw new IOException("Mark not set");
                    }
                    ((FilterInputStream) this).in.reset();
                    this.AAWjF6fH = this.QVd7WzeM;
                }
                return;
            default:
                super.reset();
                return;
        }
    }

    @Override // java.Ads_io.FilterInputStream, java.Ads_io.InputStream
    public long skip(long j) {
        switch (this.ADIKda) {
            case 1:
                long skip = ((FilterInputStream) this).in.skip(Math.min(j, this.AAWjF6fH));
                this.AAWjF6fH -= skip;
                return skip;
            default:
                return super.skip(j);
        }
    }

    public y0(BufferedInputStream bufferedInputStream, long j) {
        super(bufferedInputStream);
        this.AAWjF6fH = j;
    }

    @Override // java.Ads_io.FilterInputStream, java.Ads_io.InputStream
    public final int read() {
        switch (this.ADIKda) {
            case 0:
                int read = super.read();
                if (read != -1) {
                    this.QVd7WzeM++;
                }
                return read;
            default:
                if (this.AAWjF6fH == 0) {
                    return -1;
                }
                int read2 = ((FilterInputStream) this).in.read();
                if (read2 != -1) {
                    this.AAWjF6fH--;
                }
                return read2;
        }
    }
}
