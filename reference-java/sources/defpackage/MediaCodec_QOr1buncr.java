package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaCodec_QOr1buncr implements Runnable {
    public final /* synthetic */ Graphics_wL8JDE AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ MediaCodec_QOr1buncr(Graphics_wL8JDE wl8jde, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = wl8jde;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        Graphics_wL8JDE wl8jde = this.AAWjF6fH;
        switch (i) {
            case 0:
                wl8jde.HFMOOd6dn.set(false);
                try {
                    wl8jde.f6rOkeW();
                    break;
                } catch (Exception unused) {
                    wl8jde.AAWjF6fH = true;
                }
            default:
                try {
                    MediaCodec mediaCodec = wl8jde.yzolvGg;
                    if (mediaCodec != null) {
                        mediaCodec.stop();
                    }
                } catch (Throwable unused2) {
                }
                try {
                    MediaCodec mediaCodec2 = wl8jde.yzolvGg;
                    if (mediaCodec2 != null) {
                        mediaCodec2.release();
                    }
                } catch (Throwable unused3) {
                }
                try {
                    MediaExtractor mediaExtractor = wl8jde.ETXmI;
                    if (mediaExtractor != null) {
                        mediaExtractor.release();
                    }
                } catch (Throwable unused4) {
                }
                wl8jde.yzolvGg = null;
                wl8jde.ETXmI = null;
                wl8jde.ezDzCv6 = null;
                break;
        }
    }
}
