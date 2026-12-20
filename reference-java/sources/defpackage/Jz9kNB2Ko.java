package defpackage;

import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.Ads_io.OutputStream;

/* loaded from: classes2.dex */
public final class Jz9kNB2Ko extends OutputStream {
    public final File AAWjF6fH;
    public final Zzljicc ADIKda = new Zzljicc();
    public long ETXmI;
    public FileOutputStream LyrUgTu;
    public final gyeln QVd7WzeM;
    public Zq6s7Y wZgCypW;
    public long yzolvGg;

    public Jz9kNB2Ko(File file, gyeln gyelnVar) {
        this.AAWjF6fH = file;
        this.QVd7WzeM = gyelnVar;
    }

    @Override // java.Ads_io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int i3;
        int min;
        int i4 = i;
        int i5 = i2;
        while (i5 > 0) {
            if (this.ETXmI == 0 && this.yzolvGg == 0) {
                Zzljicc zzljicc = this.ADIKda;
                int f6rOkeW = zzljicc.f6rOkeW(bArr, i4, i5);
                if (f6rOkeW == -1) {
                    return;
                }
                i4 += f6rOkeW;
                i5 -= f6rOkeW;
                Zq6s7Y whjgU = zzljicc.whjgU();
                this.wZgCypW = whjgU;
                boolean Ads_z = whjgU.l844Z;
                gyeln gyelnVar = this.QVd7WzeM;
                if (Ads_z) {
                    this.ETXmI = 0L;
                    byte[] bArr2 = whjgU.UgSSdblux;
                    gyelnVar.QVd7WzeM(bArr2.length, bArr2);
                    this.yzolvGg = this.wZgCypW.UgSSdblux.length;
                } else {
                    if (whjgU.ezDzCv6 == 0) {
                        String str = whjgU.f6rOkeW;
                        if (!(str == null ? false : str.endsWith("/"))) {
                            gyelnVar.ADIKda(this.wZgCypW.UgSSdblux);
                            File file = new File(this.AAWjF6fH, this.wZgCypW.f6rOkeW);
                            file.getParentFile().mkdirs();
                            this.ETXmI = this.wZgCypW.whjgU;
                            this.LyrUgTu = new FileOutputStream(file);
                        }
                    }
                    byte[] bArr3 = this.wZgCypW.UgSSdblux;
                    gyelnVar.QVd7WzeM(bArr3.length, bArr3);
                    this.ETXmI = this.wZgCypW.whjgU;
                }
            }
            int i6 = i5;
            int i7 = i4;
            String str2 = this.wZgCypW.f6rOkeW;
            if (str2 == null ? false : str2.endsWith("/")) {
                i4 = i7;
                i5 = i6;
            } else {
                long j = i6;
                Zq6s7Y zq6s7Y = this.wZgCypW;
                if (zq6s7Y.l844Z) {
                    this.QVd7WzeM.ul9uLJUM(i7, i6, this.yzolvGg, bArr);
                    i3 = i6;
                    this.yzolvGg += j;
                    min = i3;
                } else {
                    i3 = i6;
                    boolean z2 = zq6s7Y.ezDzCv6 == 0;
                    long j2 = this.ETXmI;
                    if (z2) {
                        min = (int) Math.min(j, j2);
                        this.LyrUgTu.write(bArr, i7, min);
                        long j3 = this.ETXmI - min;
                        this.ETXmI = j3;
                        if (j3 == 0) {
                            this.LyrUgTu.close();
                        }
                    } else {
                        min = (int) Math.min(j, j2);
                        this.QVd7WzeM.ul9uLJUM(i7, min, (r0.UgSSdblux.length + this.wZgCypW.whjgU) - this.ETXmI, bArr);
                        this.ETXmI -= min;
                    }
                }
                i4 = i7 + min;
                i5 = i3 - min;
            }
        }
    }

    @Override // java.Ads_io.OutputStream
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.Ads_io.OutputStream
    public final void write(int i) {
        write(new byte[]{(byte) i}, 0, 1);
    }
}
