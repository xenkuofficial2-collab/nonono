package defpackage;

import java.Ads_io.ByteArrayOutputStream;

/* loaded from: classes2.dex */
public final class d1 extends ByteArrayOutputStream {
    public final WorkMgr_w0 ADIKda;

    public d1(WorkMgr_w0 w0Var, int i) {
        this.ADIKda = w0Var;
        ((ByteArrayOutputStream) this).buf = w0Var.IexGxNR(Math.max(i, 256));
    }

    @Override // java.Ads_io.ByteArrayOutputStream, java.Ads_io.OutputStream, java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.ADIKda.DeqBrqJkz(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = null;
        super.close();
    }

    public final void f6rOkeW(int i) {
        int i2 = ((ByteArrayOutputStream) this).count;
        if (i2 + i <= ((ByteArrayOutputStream) this).buf.length) {
            return;
        }
        int i3 = i2 + i;
        WorkMgr_w0 w0Var = this.ADIKda;
        byte[] IexGxNR = w0Var.IexGxNR(i3 + i3);
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, IexGxNR, 0, ((ByteArrayOutputStream) this).count);
        w0Var.DeqBrqJkz(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = IexGxNR;
    }

    public final void finalize() {
        this.ADIKda.DeqBrqJkz(((ByteArrayOutputStream) this).buf);
    }

    @Override // java.Ads_io.ByteArrayOutputStream, java.Ads_io.OutputStream
    public final synchronized void write(int i) {
        f6rOkeW(1);
        super.write(i);
    }

    @Override // java.Ads_io.ByteArrayOutputStream, java.Ads_io.OutputStream
    public final synchronized void write(byte[] bArr, int i, int i2) {
        f6rOkeW(i2);
        super.write(bArr, i, i2);
    }
}
