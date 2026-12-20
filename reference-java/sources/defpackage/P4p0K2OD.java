package defpackage;

import java.Ads_io.File;

/* loaded from: classes2.dex */
public final class P4p0K2OD extends NYuvr {
    public File[] ezDzCv6;
    public int ul9uLJUM;
    public boolean whjgU;

    @Override // defpackage.cJl6HI
    public final File f6rOkeW() {
        boolean Ads_z = this.whjgU;
        File file = this.f6rOkeW;
        if (!Ads_z) {
            this.whjgU = true;
            return file;
        }
        File[] fileArr = this.ezDzCv6;
        if (fileArr != null && this.ul9uLJUM >= fileArr.length) {
            return null;
        }
        if (fileArr == null) {
            File[] listFiles = file.listFiles();
            this.ezDzCv6 = listFiles;
            if (listFiles == null || listFiles.length == 0) {
                return null;
            }
        }
        File[] fileArr2 = this.ezDzCv6;
        fileArr2.getClass();
        int i = this.ul9uLJUM;
        this.ul9uLJUM = i + 1;
        return fileArr2[i];
    }
}
