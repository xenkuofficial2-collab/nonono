package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.Ads_io.IOException;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class MediaCodec_ir6TacJiO implements t21 {
    public final Context ADIKda;

    public MediaCodec_ir6TacJiO(Context context) {
        this.ADIKda = context.getApplicationContext();
    }

    @Override // defpackage.t21
    /* renamed from: f6rOkeW */
    public Object mo308f6rOkeW() {
        O2Vci o2Vci;
        int i = gu1.efpUr;
        Context context = this.ADIKda;
        l51 l51Var = O2Vci.v1apS;
        synchronized (O2Vci.class) {
            try {
                if (O2Vci.wG8XtF == null) {
                    Context applicationContext = context == null ? null : context.getApplicationContext();
                    HashMap hashMap = new HashMap(8);
                    hashMap.put(0, 1000000L);
                    hashMap.put(2, -9223372036854775807L);
                    hashMap.put(3, -9223372036854775807L);
                    hashMap.put(4, -9223372036854775807L);
                    hashMap.put(5, -9223372036854775807L);
                    hashMap.put(10, -9223372036854775807L);
                    hashMap.put(9, -9223372036854775807L);
                    hashMap.put(7, -9223372036854775807L);
                    O2Vci.wG8XtF = new O2Vci(applicationContext, hashMap);
                }
                o2Vci = O2Vci.wG8XtF;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o2Vci;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MediaCodec_r42 whjgU(Graphics_VfGLH9F vfGLH9F) {
        String str;
        MediaCodec mediaCodec;
        int i;
        s42 n42Var;
        Context context;
        int i2 = Build.VERSION.SDK_INT;
        MediaCodec_y3BpuEPd y3bpuepd = null;
        r4 = null;
        MediaCodec mediaCodec2 = null;
        y3bpuepd = null;
        int i3 = 0;
        if (i2 < 31 && ((context = this.ADIKda) == null || i2 < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            try {
                MediaCodec_u42 u42Var = (MediaCodec_u42) vfGLH9F.AAWjF6fH;
                String str2 = u42Var.f6rOkeW;
                Trace.beginSection("createCodec:".concat(str2));
                MediaCodec createByCodecName = MediaCodec.createByCodecName(str2);
                Trace.endSection();
                try {
                    Trace.beginSection("configureCodec");
                    Surface surface = (Surface) vfGLH9F.yzolvGg;
                    if (surface == null && u42Var.pCMOplmOO && i2 >= 35) {
                        i3 = 8;
                    }
                    createByCodecName.configure((MediaFormat) vfGLH9F.QVd7WzeM, surface, (MediaCrypto) null, i3);
                    Trace.endSection();
                    Trace.beginSection("startCodec");
                    createByCodecName.start();
                    Trace.endSection();
                    return new MediaCodec_wx1(createByCodecName, (MediaCodec_khwFzL) vfGLH9F.LyrUgTu);
                } catch (IOException e) {
                    e = e;
                    mediaCodec2 = createByCodecName;
                    if (mediaCodec2 != null) {
                        mediaCodec2.release();
                    }
                    throw e;
                } catch (RuntimeException e2) {
                    e = e2;
                    mediaCodec2 = createByCodecName;
                    if (mediaCodec2 != null) {
                    }
                    throw e;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (RuntimeException e4) {
                e = e4;
            }
        } else {
            int UgSSdblux = n.UgSSdblux(((i42) vfGLH9F.ETXmI).wZgCypW);
            switch (UgSSdblux) {
                case -2:
                    str = "none";
                    break;
                case -1:
                    str = "unknown";
                    break;
                case 0:
                    str = "default";
                    break;
                case 1:
                    str = "audio";
                    break;
                case 2:
                    str = "video";
                    break;
                case 3:
                    str = "text";
                    break;
                case 4:
                    str = "image";
                    break;
                case 5:
                    str = "metadata";
                    break;
                default:
                    str = "camera motion";
                    break;
            }
            EffectDef_ZbzY8.UhKhm3qDn("Creating an asynchronous MediaCodec adapter for track type ".concat(str));
            MediaCodec_u42 u42Var2 = (MediaCodec_u42) vfGLH9F.AAWjF6fH;
            String str3 = u42Var2.f6rOkeW;
            try {
                StringBuilder sb = new StringBuilder(str3.length() + 12);
                sb.append("createCodec:");
                sb.append(str3);
                Trace.beginSection(sb.toString());
                mediaCodec = MediaCodec.createByCodecName(str3);
                try {
                    if (i2 >= 36) {
                        n42Var = new MediaCodec_q20(18, mediaCodec);
                        i = 4;
                    } else {
                        i = 0;
                        n42Var = new MediaCodec_n42(mediaCodec, new HandlerThread(MediaCodec_y3BpuEPd.rGxYDgGQl(UgSSdblux, "ExoPlayer:MediaCodecQueueingThread:")), new p60());
                    }
                    MediaCodec_y3BpuEPd y3bpuepd2 = new MediaCodec_y3BpuEPd(mediaCodec, new HandlerThread(MediaCodec_y3BpuEPd.rGxYDgGQl(UgSSdblux, "ExoPlayer:MediaCodecAsyncAdapter:")), n42Var, (MediaCodec_khwFzL) vfGLH9F.LyrUgTu);
                    try {
                        Trace.endSection();
                        Surface surface2 = (Surface) vfGLH9F.yzolvGg;
                        if (surface2 == null && u42Var2.pCMOplmOO && i2 >= 35) {
                            i |= 8;
                        }
                        y3bpuepd2.rj2oTU((MediaFormat) vfGLH9F.QVd7WzeM, surface2, i);
                        return y3bpuepd2;
                    } catch (Exception e5) {
                        e = e5;
                        y3bpuepd = y3bpuepd2;
                        if (y3bpuepd != null) {
                            y3bpuepd.QVd7WzeM();
                        } else if (mediaCodec != null) {
                            mediaCodec.release();
                        }
                        throw e;
                    }
                } catch (Exception PoseTrack_e6) {
                    e = PoseTrack_e6;
                }
            } catch (Exception e7) {
                e = e7;
                mediaCodec = null;
            }
        }
    }

    public /* synthetic */ MediaCodec_ir6TacJiO(Context context, boolean Ads_z) {
        this.ADIKda = context;
    }
}
