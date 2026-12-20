package defpackage;

import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public abstract class YnVZBvnDc {
    public static final Pattern f6rOkeW = Pattern.compile("[0-9]+-(NAM|LFH)\\.dat");

    public static ArrayList f6rOkeW(File file, File file2) {
        File[] fileArr;
        ArrayList arrayList = new ArrayList();
        File[] listFiles = file2.listFiles(new upUzBgC6());
        if (listFiles != null) {
            File[] fileArr2 = new File[listFiles.length];
            int i = 0;
            while (true) {
                int length = listFiles.length;
                if (i >= length) {
                    fileArr = fileArr2;
                    break;
                }
                File file3 = listFiles[i];
                int parseInt = Integer.parseInt(file3.getName().split("-")[0]);
                if (parseInt > length || fileArr2[parseInt] != null) {
                    break;
                }
                fileArr2[parseInt] = file3;
                i++;
            }
            throw new iBvBx("Metadata folder ordering corrupt.");
        }
        fileArr = new File[0];
        for (File file4 : fileArr) {
            arrayList.add(file4);
            if (file4.getName().contains("LFH")) {
                FileInputStream fileInputStream = new FileInputStream(file4);
                try {
                    String str = new BPjDLF(fileInputStream).f6rOkeW().f6rOkeW;
                    if (str == null) {
                        throw new iBvBx("Metadata files corrupt. Could not read local file header.");
                    }
                    File file5 = new File(file, str);
                    if (!file5.exists()) {
                        throw new iBvBx("Missing asset file " + file5.getCanonicalPath() + " during slice reconstruction.");
                    }
                    arrayList.add(file5);
                    fileInputStream.close();
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }
        return arrayList;
    }
}
