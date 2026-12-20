package defpackage;

import java.Ads_io.File;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public final /* synthetic */ class KOgUSif implements Runnable {
    public final /* synthetic */ File AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ KOgUSif(File file, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        File file = this.AAWjF6fH;
        switch (i) {
            case 0:
                MediaCodec_mr6Lo5i mr6lo5i = MediaCodec_mr6Lo5i.f6rOkeW;
                try {
                    MediaCodec_mr6Lo5i.QVd7WzeM(file);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 1:
                CountDownLatch countDownLatch = AssetFileNaming.ul9uLJUM;
                try {
                    List list = AssetFileNaming.f6rOkeW;
                    try {
                        file.getClass();
                        AssetFileNaming.f6rOkeW(file, System.currentTimeMillis());
                    } catch (Throwable unused2) {
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            default:
                Graphics_gYBOG gybog = Graphics_gYBOG.f6rOkeW;
                try {
                    Graphics_gYBOG.UgSSdblux(file);
                    return;
                } catch (Throwable unused3) {
                    return;
                }
        }
    }
}
