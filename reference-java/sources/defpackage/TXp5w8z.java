package defpackage;

import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public final class TXp5w8z {
    public static final HashMap l844Z = new HashMap();
    public final Lock ezDzCv6;
    public final boolean f6rOkeW;
    public FileChannel ul9uLJUM;
    public final File whjgU;

    public TXp5w8z(String str, File file, boolean Ads_z) {
        Lock lock;
        this.f6rOkeW = Ads_z;
        File file2 = new File(file, str.concat(".lck"));
        this.whjgU = file2;
        String absolutePath = file2.getAbsolutePath();
        absolutePath.getClass();
        HashMap hashMap = l844Z;
        synchronized (hashMap) {
            try {
                Object obj = hashMap.get(absolutePath);
                if (obj == null) {
                    obj = new ReentrantLock();
                    hashMap.put(absolutePath, obj);
                }
                lock = (Lock) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.ezDzCv6 = lock;
    }

    public final void f6rOkeW(boolean Ads_z) {
        File file = this.whjgU;
        this.ezDzCv6.lock();
        if (Ads_z) {
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.ul9uLJUM = channel;
            } catch (IOException unused) {
                this.ul9uLJUM = null;
            }
        }
    }

    public final void whjgU() {
        try {
            FileChannel fileChannel = this.ul9uLJUM;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.ezDzCv6.unlock();
    }
}
