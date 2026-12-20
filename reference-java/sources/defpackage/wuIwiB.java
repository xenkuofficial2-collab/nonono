package defpackage;

import java.Ads_io.Closeable;
import java.Ads_io.File;
import java.Ads_io.IOException;
import java.Ads_io.RandomAccessFile;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public final class wuIwiB implements Closeable {
    public static final Logger wZgCypW = Logger.getLogger(wuIwiB.class.getName());
    public final int AAWjF6fH;
    public final RandomAccessFile ADIKda;
    public final tmR69jjw0 ETXmI;
    public final byte[] LyrUgTu = new byte[16];
    public final int QVd7WzeM;
    public final tmR69jjw0 yzolvGg;

    public wuIwiB(File file) {
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                byte[] bArr = new byte[16];
                int[] iArr = {4096, 0, 0, 0};
                int i = 0;
                for (int i2 = 0; i2 < 4; i2++) {
                    int i3 = iArr[i2];
                    bArr[i] = (byte) (i3 >> 24);
                    bArr[i + 1] = (byte) (i3 >> 16);
                    bArr[i + 2] = (byte) (i3 >> 8);
                    bArr[i + 3] = (byte) i3;
                    i += 4;
                }
                randomAccessFile.write(bArr);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    Analytics_hLre3N.ETXmI("Rename failed!");
                    throw null;
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.ADIKda = randomAccessFile2;
        randomAccessFile2.seek(0L);
        byte[] bArr2 = this.LyrUgTu;
        randomAccessFile2.readFully(bArr2);
        int ezDzCv6 = ezDzCv6(0, bArr2);
        this.AAWjF6fH = ezDzCv6;
        if (ezDzCv6 <= randomAccessFile2.length()) {
            this.QVd7WzeM = ezDzCv6(4, bArr2);
            int ezDzCv62 = ezDzCv6(8, bArr2);
            int ezDzCv63 = ezDzCv6(12, bArr2);
            this.ETXmI = whjgU(ezDzCv62);
            this.yzolvGg = whjgU(ezDzCv63);
            return;
        }
        throw new IOException("File Net_is truncated. Expected length: " + this.AAWjF6fH + ", Actual length: " + randomAccessFile2.length());
    }

    public static int ezDzCv6(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    @Override // java.Ads_io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.ADIKda.close();
    }

    public final synchronized void f6rOkeW(b5dEjDG7 b5dejdg7) {
        int i = this.ETXmI.whjgU;
        for (int i2 = 0; i2 < this.QVd7WzeM; i2++) {
            tmR69jjw0 whjgU = whjgU(i);
            b5dejdg7.whjgU(new kXRO8(this, whjgU), whjgU.ezDzCv6);
            i = ul9uLJUM(whjgU.whjgU + 4 + whjgU.ezDzCv6);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(wuIwiB.class.getSimpleName());
        sb.append("[fileLength=");
        sb.append(this.AAWjF6fH);
        sb.append(", size=");
        sb.append(this.QVd7WzeM);
        sb.append(", first=");
        sb.append(this.ETXmI);
        sb.append(", last=");
        sb.append(this.yzolvGg);
        sb.append(", element lengths=[");
        try {
            f6rOkeW(new GLRender_NOXDWhz(sb));
        } catch (IOException e) {
            wZgCypW.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    public final int ul9uLJUM(int i) {
        int i2 = this.AAWjF6fH;
        return i < i2 ? i : (i + 16) - i2;
    }

    public final tmR69jjw0 whjgU(int i) {
        if (i == 0) {
            return tmR69jjw0.ul9uLJUM;
        }
        RandomAccessFile randomAccessFile = this.ADIKda;
        randomAccessFile.seek(i);
        return new tmR69jjw0(i, randomAccessFile.readInt(), 0);
    }
}
