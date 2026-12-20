package defpackage;

import android.os.ParcelFileDescriptor;
import java.Ads_io.File;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.util.zip.GZIPInputStream;

/* loaded from: classes2.dex */
public final class uMYi5kesC {
    public static final fa1 ezDzCv6 = new fa1("PatchSliceTaskHandler");
    public final l9r0jK f6rOkeW;
    public final VEpzW whjgU;

    public uMYi5kesC(l9r0jK l9r0jk, VEpzW vEpzW) {
        this.f6rOkeW = l9r0jk;
        this.whjgU = vEpzW;
    }

    public final void f6rOkeW(juKqK jukqk) {
        fa1 fa1Var = ezDzCv6;
        String str = (String) jukqk.AAWjF6fH;
        int i = jukqk.ADIKda;
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = jukqk.qLct9R1Ik;
        int i2 = jukqk.QVd7WzeM;
        long j = jukqk.ETXmI;
        l9r0jK l9r0jk = this.f6rOkeW;
        File QVd7WzeM = l9r0jk.QVd7WzeM(i2, j, str);
        File file = new File(l9r0jk.QVd7WzeM(i2, j, str), "_metadata");
        String str2 = jukqk.K9OlLG;
        File file2 = new File(file, str2);
        try {
            InputStream gZIPInputStream = jukqk.wZgCypW != 2 ? autoCloseInputStream : new GZIPInputStream(autoCloseInputStream, 8192);
            try {
                syBOD sybod = new syBOD(QVd7WzeM, file2);
                File ETXmI = this.f6rOkeW.ETXmI(jukqk.yzolvGg, jukqk.LyrUgTu, (String) jukqk.AAWjF6fH, jukqk.K9OlLG);
                if (!ETXmI.exists()) {
                    ETXmI.mkdirs();
                }
                gyeln gyelnVar = new gyeln(this.f6rOkeW, (String) jukqk.AAWjF6fH, jukqk.yzolvGg, jukqk.LyrUgTu, jukqk.K9OlLG);
                Graphics_ucfY3hUbt.UgSSdblux(sybod, gZIPInputStream, new Jz9kNB2Ko(ETXmI, gyelnVar), jukqk.VqSO4Lt);
                gyelnVar.pCMOplmOO(0);
                gZIPInputStream.close();
                fa1Var.ul9uLJUM("Patching and extraction finished for slice %s Ads_of pack %s.", str2, str);
                ((MeRGqQgH) this.whjgU.ezDzCv6()).UgSSdblux(str, i, str2, 0);
                try {
                    autoCloseInputStream.close();
                } catch (IOException unused) {
                    fa1Var.l844Z("Could not close file for slice %s Ads_of pack %s.", str2, str);
                }
            } finally {
            }
        } catch (IOException e) {
            fa1Var.whjgU("IOException during patching %s.", e.getMessage());
            throw new iBvBx(cJndfciT.qLct9R1Ik("Error patching slice ", str2, " Ads_of pack ", str, "."), e, i);
        }
    }
}
