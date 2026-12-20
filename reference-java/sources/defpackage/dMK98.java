package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.Ads_io.File;
import java.Ads_io.IOException;

/* loaded from: classes.dex */
public final class dMK98 extends VpuE4n implements OeH2scV0n {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ zy5ZgLVc4 QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ dMK98(zy5ZgLVc4 zy5zglvc4, int i) {
        super(0);
        this.AAWjF6fH = i;
        this.QVd7WzeM = zy5zglvc4;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        ParcelFileDescriptor parcelFileDescriptor;
        int i = this.AAWjF6fH;
        zy5ZgLVc4 zy5zglvc4 = this.QVd7WzeM;
        switch (i) {
            case 0:
                System.loadLibrary("datastore_shared_counter");
                File file = new File(zy5zglvc4.whjgU.getAbsolutePath() + zy5zglvc4.l844Z);
                zy5ZgLVc4.UgSSdblux(zy5zglvc4, file);
                try {
                    parcelFileDescriptor = ParcelFileDescriptor.open(file, 939524096);
                    try {
                        int fd = parcelFileDescriptor.getFd();
                        NativeSharedCounter nativeSharedCounter = P146zyBuY.whjgU;
                        if (nativeSharedCounter.nativeTruncateFile(fd) != 0) {
                            throw new IOException("Failed to truncate counter file");
                        }
                        long nativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                        if (nativeCreateSharedCounter < 0) {
                            throw new IOException("Failed to mmap counter file");
                        }
                        P146zyBuY p146zyBuY = new P146zyBuY(nativeCreateSharedCounter);
                        parcelFileDescriptor.close();
                        return p146zyBuY;
                    } catch (Throwable th) {
                        th = th;
                        if (parcelFileDescriptor != null) {
                            parcelFileDescriptor.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    parcelFileDescriptor = null;
                }
            default:
                File file2 = new File(zy5zglvc4.whjgU.getAbsolutePath() + zy5zglvc4.ul9uLJUM);
                zy5ZgLVc4.UgSSdblux(zy5zglvc4, file2);
                return file2;
        }
    }
}
