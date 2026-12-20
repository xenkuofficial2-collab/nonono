package defpackage;

import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes2.dex */
public final class syBOD extends x4MGAl {
    public final TreeMap ADIKda = new TreeMap();

    public syBOD(File file, File file2) {
        ArrayList f6rOkeW = YnVZBvnDc.f6rOkeW(file, file2);
        if (f6rOkeW.isEmpty()) {
            throw new iBvBx(String.format("Virtualized slice archive empty for %s, %s", file, file2));
        }
        int size = f6rOkeW.size();
        int i = 0;
        long j = 0;
        while (i < size) {
            Object obj = f6rOkeW.get(i);
            i++;
            File file3 = (File) obj;
            this.ADIKda.put(Long.valueOf(j), file3);
            j += file3.length();
        }
    }

    @Override // java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final long f6rOkeW() {
        Map.Entry lastEntry = this.ADIKda.lastEntry();
        return ((File) lastEntry.getValue()).length() + ((Long) lastEntry.getKey()).longValue();
    }

    public final FileInputStream whjgU(long j, Long l) {
        FileInputStream fileInputStream = new FileInputStream((File) this.ADIKda.get(l));
        if (fileInputStream.skip(j - l.longValue()) == j - l.longValue()) {
            return fileInputStream;
        }
        throw new iBvBx("Virtualized slice archive corrupt, could not skip in file with key " + l);
    }
}
