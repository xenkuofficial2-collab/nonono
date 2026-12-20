package defpackage;

import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes2.dex */
public final class MediaCodec_y3BpuEPd implements MediaCodec_r42 {
    public int AAWjF6fH;
    public boolean ADIKda;
    public Object ETXmI;
    public final Object LyrUgTu;
    public Object QVd7WzeM;
    public Object yzolvGg;

    public /* synthetic */ MediaCodec_y3BpuEPd(MediaCodec mediaCodec, HandlerThread handlerThread, s42 s42Var, MediaCodec_khwFzL khwfzl) {
        this.QVd7WzeM = mediaCodec;
        this.ETXmI = new MediaCodec_o42(handlerThread);
        this.yzolvGg = s42Var;
        this.LyrUgTu = khwfzl;
        this.AAWjF6fH = 0;
    }

    public static String rGxYDgGQl(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // defpackage.MediaCodec_r42
    public void AAWjF6fH(int i) {
        ((MediaCodec) this.QVd7WzeM).releaseOutputBuffer(i, false);
    }

    @Override // defpackage.MediaCodec_r42
    public void ADIKda() {
        ((s42) this.yzolvGg).whjgU();
        MediaCodec mediaCodec = (MediaCodec) this.QVd7WzeM;
        mediaCodec.flush();
        MediaCodec_o42 o42Var = (MediaCodec_o42) this.ETXmI;
        synchronized (o42Var.f6rOkeW) {
            o42Var.ETXmI++;
            Handler handler = o42Var.ezDzCv6;
            String str = to0.f6rOkeW;
            handler.post(new Net_rs0(21, o42Var));
        }
        mediaCodec.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026 A[Catch: all -> 0x0028, DONT_GENERATE, TryCatch #0 {all -> 0x0028, blocks: (B:4:0x000e, B:6:0x001b, B:12:0x0026, B:15:0x002b, B:19:0x0036, B:22:0x003a, B:24:0x0048, B:26:0x004c, B:27:0x0071, B:30:0x0062, B:33:0x0066, B:34:0x0073, B:35:0x0078), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:4:0x000e, B:6:0x001b, B:12:0x0026, B:15:0x002b, B:19:0x0036, B:22:0x003a, B:24:0x0048, B:26:0x004c, B:27:0x0071, B:30:0x0062, B:33:0x0066, B:34:0x0073, B:35:0x0078), top: B:3:0x000e }] */
    @Override // defpackage.MediaCodec_r42
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int ETXmI(MediaCodec.BufferInfo bufferInfo) {
        boolean Ads_z;
        ((s42) this.yzolvGg).l844Z();
        MediaCodec_o42 o42Var = (MediaCodec_o42) this.ETXmI;
        synchronized (o42Var.f6rOkeW) {
            try {
                o42Var.whjgU();
                if (o42Var.ETXmI <= 0 && !o42Var.yzolvGg) {
                    Ads_z = false;
                    if (!Ads_z) {
                        return -1;
                    }
                    ZsGXTw2sM zsGXTw2sM = o42Var.l844Z;
                    int i = zsGXTw2sM.AAWjF6fH;
                    int i2 = zsGXTw2sM.QVd7WzeM;
                    if (i == i2) {
                        return -1;
                    }
                    if (i == i2) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    int i3 = ((int[]) zsGXTw2sM.yzolvGg)[i];
                    zsGXTw2sM.AAWjF6fH = zsGXTw2sM.ETXmI & (i + 1);
                    if (i3 >= 0) {
                        if (o42Var.pCMOplmOO == null) {
                            throw null;
                        }
                        MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) o42Var.UgSSdblux.remove();
                        bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                    } else if (i3 == -2) {
                        o42Var.pCMOplmOO = (MediaFormat) o42Var.HFMOOd6dn.remove();
                        i3 = -2;
                    }
                    return i3;
                }
                Ads_z = true;
                if (!Ads_z) {
                }
            } finally {
            }
        }
    }

    @Override // defpackage.MediaCodec_r42
    public void HFMOOd6dn(Surface surface) {
        ((MediaCodec) this.QVd7WzeM).setOutputSurface(surface);
    }

    @Override // defpackage.MediaCodec_r42
    public void K9OlLG(c51 c51Var) {
        wt1 wt1Var = new wt1(this, 8, c51Var);
        MediaCodec_o42 o42Var = (MediaCodec_o42) this.ETXmI;
        synchronized (o42Var.f6rOkeW) {
            o42Var.whjgU();
            wt1Var.run();
        }
    }

    @Override // defpackage.MediaCodec_r42
    public void LyrUgTu(int i) {
        ((MediaCodec) this.QVd7WzeM).setVideoScalingMode(i);
    }

    @Override // defpackage.MediaCodec_r42
    public void QVd7WzeM() {
        MediaCodec_khwFzL khwfzl;
        MediaCodec_khwFzL khwfzl2;
        MediaCodec_khwFzL khwfzl3;
        try {
            try {
                if (this.AAWjF6fH == 1) {
                    ((s42) this.yzolvGg).ezDzCv6();
                    MediaCodec_o42 o42Var = (MediaCodec_o42) this.ETXmI;
                    synchronized (o42Var.f6rOkeW) {
                        o42Var.yzolvGg = true;
                        o42Var.whjgU.quit();
                        o42Var.f6rOkeW();
                    }
                }
                this.AAWjF6fH = 2;
                if (this.ADIKda) {
                    return;
                }
                int i = Build.VERSION.SDK_INT;
                if (i >= 30 && i < 33) {
                    ((MediaCodec) this.QVd7WzeM).stop();
                }
                if (i >= 35 && (khwfzl3 = (MediaCodec_khwFzL) this.LyrUgTu) != null) {
                    khwfzl3.nccOKIk2y((MediaCodec) this.QVd7WzeM);
                }
                ((MediaCodec) this.QVd7WzeM).release();
                this.ADIKda = true;
            } catch (Throwable th) {
                if (!this.ADIKda) {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 30 && i2 < 33) {
                        ((MediaCodec) this.QVd7WzeM).stop();
                    }
                    if (i2 >= 35 && (khwfzl2 = (MediaCodec_khwFzL) this.LyrUgTu) != null) {
                        khwfzl2.nccOKIk2y((MediaCodec) this.QVd7WzeM);
                    }
                    ((MediaCodec) this.QVd7WzeM).release();
                    this.ADIKda = true;
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (Build.VERSION.SDK_INT >= 35 && (khwfzl = (MediaCodec_khwFzL) this.LyrUgTu) != null) {
                khwfzl.nccOKIk2y((MediaCodec) this.QVd7WzeM);
            }
            ((MediaCodec) this.QVd7WzeM).release();
            this.ADIKda = true;
            throw th2;
        }
    }

    @Override // defpackage.MediaCodec_r42
    public void UgSSdblux(Bundle bundle) {
        ((s42) this.yzolvGg).ADIKda(bundle);
    }

    @Override // defpackage.MediaCodec_r42
    public void VqSO4Lt(int i, long j) {
        ((MediaCodec) this.QVd7WzeM).releaseOutputBuffer(i, j);
    }

    @Override // defpackage.MediaCodec_r42
    public ByteBuffer YjE2wtb2(int i) {
        return ((MediaCodec) this.QVd7WzeM).getInputBuffer(i);
    }

    @Override // defpackage.MediaCodec_r42
    public ByteBuffer ezDzCv6(int i) {
        return ((MediaCodec) this.QVd7WzeM).getOutputBuffer(i);
    }

    @Override // defpackage.MediaCodec_r42
    public void f6rOkeW(ArrayList arrayList) {
        ((MediaCodec) this.QVd7WzeM).subscribeToVendorParameters(arrayList);
    }

    @Override // defpackage.MediaCodec_r42
    public MediaFormat l844Z() {
        MediaFormat mediaFormat;
        MediaCodec_o42 o42Var = (MediaCodec_o42) this.ETXmI;
        synchronized (o42Var.f6rOkeW) {
            try {
                mediaFormat = o42Var.pCMOplmOO;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // defpackage.MediaCodec_r42
    public void pCMOplmOO(int i, MediaCodec_ks1 ks1Var, long j, int i2) {
        ((s42) this.yzolvGg).LyrUgTu(i, ks1Var, j, i2);
    }

    @Override // defpackage.MediaCodec_r42
    public void qLct9R1Ik() {
        ((MediaCodec) this.QVd7WzeM).detachOutputSurface();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x005a, code lost:
    
        if (r7 == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void rj2oTU(MediaFormat mediaFormat, Surface surface, int i) {
        MediaCodec_khwFzL khwfzl;
        boolean addMediaCodec;
        MediaCodec_o42 o42Var = (MediaCodec_o42) this.ETXmI;
        MediaCodec mediaCodec = (MediaCodec) this.QVd7WzeM;
        PoseTrack_ATPsxy9L.QsFrG(o42Var.ezDzCv6 == null);
        HandlerThread handlerThread = o42Var.whjgU;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(o42Var, handler);
        o42Var.ezDzCv6 = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, i);
        Trace.endSection();
        ((s42) this.yzolvGg).f6rOkeW();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (khwfzl = (MediaCodec_khwFzL) this.LyrUgTu) != null) {
            LoudnessCodecController loudnessCodecController = (LoudnessCodecController) khwfzl.QVd7WzeM;
            if (loudnessCodecController != null) {
                addMediaCodec = loudnessCodecController.addMediaCodec(mediaCodec);
            }
            PoseTrack_ATPsxy9L.QsFrG(((HashSet) khwfzl.AAWjF6fH).add(mediaCodec));
        }
        this.AAWjF6fH = 1;
    }

    public boolean ul9uLJUM(int i, int i2) {
        vu2EyTO vu2eyto = (vu2EyTO) this.ETXmI;
        int i3 = this.AAWjF6fH;
        ZKvxV zKvxV = (ZKvxV) vu2eyto.ADIKda[i + i3];
        ZKvxV zKvxV2 = (ZKvxV) ((vu2EyTO) this.yzolvGg).ADIKda[i3 + i2];
        return EffectDef_kpF3wsvz.efpUr(zKvxV, zKvxV2) || zKvxV.getClass() == zKvxV2.getClass();
    }

    @Override // defpackage.MediaCodec_r42
    public void wZgCypW(int i, int i2, int i3, long j) {
        ((s42) this.yzolvGg).ETXmI(i, i2, i3, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026 A[Catch: all -> 0x0028, DONT_GENERATE, TryCatch #0 {all -> 0x0028, blocks: (B:4:0x000e, B:6:0x001b, B:12:0x0026, B:15:0x002a, B:20:0x0044, B:23:0x0038, B:24:0x0046, B:25:0x004b), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:4:0x000e, B:6:0x001b, B:12:0x0026, B:15:0x002a, B:20:0x0044, B:23:0x0038, B:24:0x0046, B:25:0x004b), top: B:3:0x000e }] */
    @Override // defpackage.MediaCodec_r42
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int whjgU() {
        boolean Ads_z;
        ((s42) this.yzolvGg).l844Z();
        MediaCodec_o42 o42Var = (MediaCodec_o42) this.ETXmI;
        synchronized (o42Var.f6rOkeW) {
            try {
                o42Var.whjgU();
                if (o42Var.ETXmI <= 0 && !o42Var.yzolvGg) {
                    Ads_z = false;
                    int i = -1;
                    if (!Ads_z) {
                        return -1;
                    }
                    ZsGXTw2sM zsGXTw2sM = o42Var.ul9uLJUM;
                    int i2 = zsGXTw2sM.AAWjF6fH;
                    int i3 = zsGXTw2sM.QVd7WzeM;
                    if (!(i2 == i3)) {
                        if (i2 == i3) {
                            throw new ArrayIndexOutOfBoundsException();
                        }
                        i = ((int[]) zsGXTw2sM.yzolvGg)[i2];
                        zsGXTw2sM.AAWjF6fH = (i2 + 1) & zsGXTw2sM.ETXmI;
                    }
                    return i;
                }
                Ads_z = true;
                int i4 = -1;
                if (!Ads_z) {
                }
            } finally {
            }
        }
    }

    @Override // defpackage.MediaCodec_r42
    public boolean yzolvGg(UI_kt ktVar) {
        MediaCodec_o42 o42Var = (MediaCodec_o42) this.ETXmI;
        synchronized (o42Var.f6rOkeW) {
            o42Var.wZgCypW = ktVar;
        }
        return true;
    }

    public MediaCodec_y3BpuEPd(wCoRN wcorn, WPeoRG wPeoRG, int i, vu2EyTO vu2eyto, vu2EyTO vu2eyto2, boolean Ads_z) {
        this.LyrUgTu = wcorn;
        this.QVd7WzeM = wPeoRG;
        this.AAWjF6fH = i;
        this.ETXmI = vu2eyto;
        this.yzolvGg = vu2eyto2;
        this.ADIKda = Ads_z;
    }
}
