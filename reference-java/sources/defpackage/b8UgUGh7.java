package defpackage;

import java.Ads_io.File;
import java.Ads_io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;

/* loaded from: classes.dex */
public final class b8UgUGh7 {
    public final ByteBuffer f6rOkeW;
    public final long whjgU;

    public b8UgUGh7(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            long length = randomAccessFile.length();
            if (20 > length || length >= 134217729) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            ByteBuffer order = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length()).order(ByteOrder.LITTLE_ENDIAN);
            randomAccessFile.close();
            this.f6rOkeW = order;
            if (order.getInt(0) != 1262899249 || order.getInt(4) != 48000) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                throw null;
            }
            long j = order.getLong(8);
            this.whjgU = j;
            if (j <= 0 || (j * 4) + 16 != order.limit()) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                throw null;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                EffectDef_ts0.DeqBrqJkz(randomAccessFile, th);
                throw th2;
            }
        }
    }
}
