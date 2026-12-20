package defpackage;

import java.Ads_io.FilterInputStream;
import java.Ads_io.InputStream;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class BPjDLF extends FilterInputStream {
    public byte[] AAWjF6fH;
    public final Zzljicc ADIKda;
    public boolean ETXmI;
    public long QVd7WzeM;
    public boolean yzolvGg;

    public BPjDLF(InputStream inputStream) {
        super(inputStream);
        this.ADIKda = new Zzljicc();
        this.AAWjF6fH = new byte[4096];
        this.ETXmI = false;
        this.yzolvGg = false;
    }

    public final Zq6s7Y f6rOkeW() {
        byte[] bArr;
        if (this.QVd7WzeM > 0) {
            do {
                bArr = this.AAWjF6fH;
            } while (read(bArr, 0, bArr.length) != -1);
        }
        if (this.ETXmI || this.yzolvGg) {
            return new Zq6s7Y(null, -1L, -1, false, false, null);
        }
        boolean whjgU = whjgU(30);
        Zzljicc zzljicc = this.ADIKda;
        if (!whjgU) {
            this.ETXmI = true;
            return zzljicc.whjgU();
        }
        Zq6s7Y whjgU2 = zzljicc.whjgU();
        if (whjgU2.l844Z) {
            this.yzolvGg = true;
            return whjgU2;
        }
        if (whjgU2.whjgU == 4294967295L) {
            throw new iBvBx("Files bigger than 4GiB are not supported.");
        }
        int i = zzljicc.UgSSdblux - 30;
        int length = this.AAWjF6fH.length;
        long j = i;
        if (j > length) {
            do {
                length += length;
            } while (length < j);
            this.AAWjF6fH = Arrays.copyOf(this.AAWjF6fH, length);
        }
        if (!whjgU(i)) {
            this.ETXmI = true;
            return zzljicc.whjgU();
        }
        Zq6s7Y whjgU3 = zzljicc.whjgU();
        this.QVd7WzeM = whjgU3.whjgU;
        return whjgU3;
    }

    @Override // java.Ads_io.FilterInputStream, java.Ads_io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        long j = this.QVd7WzeM;
        if (j <= 0 || this.ETXmI) {
            return -1;
        }
        int max = Math.max(0, super.read(bArr, i, (int) Math.min(j, i2)));
        this.QVd7WzeM -= max;
        if (max != 0) {
            return max;
        }
        this.ETXmI = true;
        return 0;
    }

    public final boolean whjgU(int i) {
        int max = Math.max(0, super.read(this.AAWjF6fH, 0, i));
        Zzljicc zzljicc = this.ADIKda;
        if (max != i) {
            int i2 = i - max;
            if (Math.max(0, super.read(this.AAWjF6fH, max, i2)) != i2) {
                zzljicc.f6rOkeW(this.AAWjF6fH, 0, max);
                return false;
            }
        }
        zzljicc.f6rOkeW(this.AAWjF6fH, 0, i);
        return true;
    }

    @Override // java.Ads_io.FilterInputStream, java.Ads_io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }
}
