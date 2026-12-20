package defpackage;

import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class fu0 {
    public final File ezDzCv6;
    public final l8 f6rOkeW;
    public byte[] l844Z;
    public final File ul9uLJUM;
    public final File whjgU;

    public fu0(l8 l8Var, File file, File file2, File file3) {
        this.f6rOkeW = l8Var;
        this.whjgU = file;
        this.ezDzCv6 = file3;
        this.ul9uLJUM = file2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] f6rOkeW() {
        byte[] bArr;
        FileInputStream fileInputStream;
        byte[] bArr2;
        FileInputStream fileInputStream2 = null;
        if (this.l844Z == null) {
            try {
                fileInputStream = new FileInputStream(this.ul9uLJUM);
                try {
                    nm1 nm1Var = pm1.AAWjF6fH;
                    ArrayList arrayList = new ArrayList();
                    int i = 256;
                    while (true) {
                        byte[] bArr3 = new byte[i];
                        int i2 = 0;
                        while (i2 < i) {
                            int read = fileInputStream.read(bArr3, i2, i - i2);
                            if (read == -1) {
                                break;
                            }
                            i2 += read;
                        }
                        nm1 efpUr = i2 == 0 ? null : pm1.efpUr(bArr3, 0, i2);
                        if (efpUr == null) {
                            break;
                        }
                        arrayList.add(efpUr);
                        i = Math.min(i + i, 8192);
                    }
                    bArr2 = pm1.wDcZsq(arrayList).l844Z();
                    EffectDef_vg0.v1apS(fileInputStream);
                } catch (IOException unused) {
                    EffectDef_vg0.v1apS(fileInputStream);
                    bArr2 = null;
                    this.l844Z = bArr2;
                    bArr = this.l844Z;
                    if (bArr != null) {
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    EffectDef_vg0.v1apS(fileInputStream2);
                    throw th;
                }
            } catch (IOException unused2) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
            this.l844Z = bArr2;
        }
        bArr = this.l844Z;
        if (bArr != null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }
}
