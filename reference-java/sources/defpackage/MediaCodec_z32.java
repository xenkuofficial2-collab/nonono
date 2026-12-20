package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.LoudnessCodecController;
import android.media.MediaFormat;
import android.media.Spatializer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class MediaCodec_z32 extends MediaCodec_z42 implements gx1 {
    public long GzHHoVv;
    public i42 Iae6nVod2;
    public long MknLd6D;
    public int SVzd8;
    public boolean UwABhz;
    public boolean VyNX2;
    public boolean WAs82OgJ;
    public final c62 Wfzx5PyIL;
    public int f8UnRI8;
    public final x32 jaf6vzc1U;
    public i42 jdqpC;
    public boolean kpJ6UDC;
    public boolean mGCpGuKJ;
    public final Context ofb4fG;
    public boolean pKfbhz1;
    public final MediaCodec_khwFzL s58UT5AXy;
    public boolean tDwmhV29;
    public long xBmcM;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MediaCodec_z32(Context context, MediaCodec_ir6TacJiO ir6tacjio, Handler handler, su1 su1Var, x32 x32Var) {
        super(context.getApplicationContext(), 1, ir6tacjio, r0);
        iz1 iz1Var = iz1.ETXmI;
        MediaCodec_khwFzL khwfzl = Build.VERSION.SDK_INT >= 35 ? new MediaCodec_khwFzL(28) : null;
        this.ofb4fG = context.getApplicationContext();
        this.jaf6vzc1U = x32Var;
        this.s58UT5AXy = khwfzl;
        this.SVzd8 = -1000;
        this.Wfzx5PyIL = new c62(handler, su1Var);
        this.MknLd6D = -9223372036854775807L;
        this.GzHHoVv = -9223372036854775807L;
        this.VyNX2 = false;
    }

    @Override // defpackage.MediaCodec_z42
    public final void A05T2PMh(String str) {
        c62 c62Var = this.Wfzx5PyIL;
        Handler handler = (Handler) c62Var.f6rOkeW;
        if (handler != null) {
            handler.post(new t12(c62Var, str, 4));
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void AAWjF6fH() {
        x32 x32Var = this.jaf6vzc1U;
        this.kpJ6UDC = false;
        this.pKfbhz1 = false;
        this.MknLd6D = -9223372036854775807L;
        try {
            try {
                this.OR3ZV9Ue = false;
                M2b6zB();
                kYyJL6z();
                if (this.mGCpGuKJ) {
                    this.mGCpGuKJ = false;
                    x32Var.whjgU();
                }
            } finally {
                this.vnhhF08tq = null;
            }
        } catch (Throwable th) {
            if (this.mGCpGuKJ) {
                this.mGCpGuKJ = false;
                x32Var.whjgU();
            }
            throw th;
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void ABtCvv(long j, long j2, String str) {
        c62 c62Var = this.Wfzx5PyIL;
        Handler handler = (Handler) c62Var.f6rOkeW;
        if (handler != null) {
            handler.post(new t12(c62Var, str, j, j2));
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void ADIKda() {
        c62 c62Var = this.Wfzx5PyIL;
        this.mGCpGuKJ = true;
        this.Iae6nVod2 = null;
        this.MknLd6D = -9223372036854775807L;
        this.pKfbhz1 = false;
        int i = 6;
        try {
            try {
                this.jaf6vzc1U.f6rOkeW();
                super.ADIKda();
                bt1 bt1Var = this.hnbcH;
                c62Var.getClass();
                synchronized (bt1Var) {
                }
                Handler handler = (Handler) c62Var.f6rOkeW;
                if (handler != null) {
                    handler.post(new wt1(c62Var, i, bt1Var));
                }
            } catch (Throwable th) {
                super.ADIKda();
                bt1 bt1Var2 = this.hnbcH;
                c62Var.getClass();
                synchronized (bt1Var2) {
                    Handler handler2 = (Handler) c62Var.f6rOkeW;
                    if (handler2 != null) {
                        handler2.post(new wt1(c62Var, i, bt1Var2));
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            bt1 bt1Var3 = this.hnbcH;
            c62Var.getClass();
            synchronized (bt1Var3) {
                Handler handler3 = (Handler) c62Var.f6rOkeW;
                if (handler3 != null) {
                    handler3.post(new wt1(c62Var, i, bt1Var3));
                }
                throw th2;
            }
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void CaRhJh1(at1 at1Var) {
        c62 c62Var = this.Wfzx5PyIL;
        Handler handler = (Handler) c62Var.f6rOkeW;
        if (handler != null) {
            handler.post(new c51(c62Var, 7, at1Var));
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final float EdgpIq(float f, i42 i42Var, i42[] i42VarArr) {
        int i = -1;
        for (i42 i42Var2 : i42VarArr) {
            int i2 = i42Var2.IexGxNR;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1) {
            MediaFormat mediaFormat = this.A05T2PMh;
            i = (mediaFormat == null || !mediaFormat.containsKey("sample-rate")) ? -1 : mediaFormat.getInteger("sample-rate");
        }
        if (i == -1) {
            return -1.0f;
        }
        return i * f;
    }

    @Override // defpackage.gx1
    public final boolean HFMOOd6dn() {
        boolean Ads_z = this.kpJ6UDC;
        this.kpJ6UDC = false;
        return Ads_z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if ((r1.isEmpty() ? null : (defpackage.MediaCodec_u42) r1.get(0)) != null) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.MediaCodec_z42
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int HyZdy(iz1 iz1Var, i42 i42Var) {
        int i;
        f32 f32Var;
        l51 whjgU;
        boolean Ads_z;
        String str = i42Var.wZgCypW;
        boolean f6rOkeW = n.f6rOkeW(str);
        int i2 = Token.CATCH;
        if (!f6rOkeW) {
            return Token.CATCH;
        }
        int i3 = i42Var.vnhhF08tq;
        boolean z2 = i3 == 0;
        x32 x32Var = this.jaf6vzc1U;
        if (z2) {
            if (i3 != 0) {
                List f6rOkeW2 = MediaCodec_d52.f6rOkeW("audio/raw", false, false);
            }
            x32Var.getClass();
            m12 f6rOkeW3 = x32Var.K9OlLG.f6rOkeW(x32Var.LyrUgTu(i42Var));
            cl5Ig7uSJ cl5ig7usj = new cl5Ig7uSJ();
            cl5ig7usj.f6rOkeW = f6rOkeW3.f6rOkeW;
            cl5ig7usj.whjgU = f6rOkeW3.whjgU;
            cl5ig7usj.ezDzCv6 = f6rOkeW3.ezDzCv6;
            g12 f6rOkeW4 = cl5ig7usj.f6rOkeW();
            if (f6rOkeW4.f6rOkeW) {
                i = true != f6rOkeW4.whjgU ? 512 : 1536;
                if (f6rOkeW4.ezDzCv6) {
                    i |= 2048;
                }
            } else {
                i = 0;
            }
            if (x32Var.K9OlLG(i42Var) != 0) {
                return i | Token.TEMPLATE_LITERAL_SUBST;
            }
            if (!"audio/raw".equals(str) && x32Var.K9OlLG(i42Var) == 0) {
                return Token.FINALLY;
            }
            int i4 = i42Var.j8bBm6Bc;
            int i5 = i42Var.IexGxNR;
            f32Var = new f32();
            f32Var.l844Z("audio/raw");
            f32Var.lfEweIeJ = i4;
            f32Var.Nz1TwXGk = i5;
            f32Var.IexGxNR = 2;
            if (x32Var.K9OlLG(new i42(f32Var)) != 0) {
                return Token.FINALLY;
            }
            if (i42Var.wZgCypW == null) {
                whjgU = l51.yzolvGg;
            } else {
                if (x32Var.K9OlLG(i42Var) != 0) {
                    List f6rOkeW5 = MediaCodec_d52.f6rOkeW("audio/raw", false, false);
                    MediaCodec_u42 u42Var = f6rOkeW5.isEmpty() ? null : (MediaCodec_u42) f6rOkeW5.get(0);
                    if (u42Var != null) {
                        whjgU = h41.VqSO4Lt(u42Var);
                    }
                }
                whjgU = MediaCodec_d52.whjgU(iz1Var, i42Var, false, false);
            }
            if (whjgU.isEmpty()) {
                return Token.FINALLY;
            }
            if (!z2) {
                return 130;
            }
            MediaCodec_u42 u42Var2 = (MediaCodec_u42) whjgU.get(0);
            Context context = this.ofb4fG;
            boolean whjgU2 = u42Var2.whjgU(context, i42Var);
            if (!whjgU2) {
                for (int i6 = 1; i6 < whjgU.ETXmI; i6++) {
                    MediaCodec_u42 u42Var3 = (MediaCodec_u42) whjgU.get(i6);
                    if (u42Var3.whjgU(context, i42Var)) {
                        whjgU2 = true;
                        Ads_z = false;
                        u42Var2 = u42Var3;
                        break;
                    }
                }
            }
            Ads_z = true;
            int i7 = true != whjgU2 ? 3 : 4;
            int Ads_i8 = 8;
            if (whjgU2 && u42Var2.ezDzCv6(i42Var)) {
                Ads_i8 = 16;
            }
            int UI_i9 = true != u42Var2.HFMOOd6dn ? 0 : 64;
            if (true != Ads_z) {
                i2 = 0;
            }
            return i7 | Ads_i8 | 32 | UI_i9 | i2 | i;
        }
        i = 0;
        if (!"audio/raw".equals(str)) {
        }
        int i42 = i42Var.j8bBm6Bc;
        int UI_i52 = i42Var.IexGxNR;
        f32Var = new f32();
        f32Var.l844Z("audio/raw");
        f32Var.lfEweIeJ = i42;
        f32Var.Nz1TwXGk = UI_i52;
        f32Var.IexGxNR = 2;
        if (x32Var.K9OlLG(new i42(f32Var)) != 0) {
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final boolean IexGxNR() {
        if (!this.rhcemTaC) {
            return false;
        }
        x32 x32Var = this.jaf6vzc1U;
        if (x32Var.ETXmI()) {
            return x32Var.HyZdy && !x32Var.rGxYDgGQl();
        }
        return true;
    }

    @Override // defpackage.MediaCodec_z42
    public final dt1 Je7HgT(ax1 ax1Var) {
        i42 i42Var = ax1Var.ADIKda;
        i42Var.getClass();
        this.Iae6nVod2 = i42Var;
        dt1 Je7HgT = super.Je7HgT(ax1Var);
        c62 c62Var = this.Wfzx5PyIL;
        Handler handler = (Handler) c62Var.f6rOkeW;
        if (handler != null) {
            handler.post(new WorkMgr_Kbtp3P(29, c62Var, i42Var, Je7HgT));
        }
        return Je7HgT;
    }

    @Override // defpackage.MediaCodec_z42
    public final void Jtx7w0m(boolean Ads_z, boolean z2) {
        bt1 bt1Var = new bt1();
        this.hnbcH = bt1Var;
        c62 c62Var = this.Wfzx5PyIL;
        Handler handler = (Handler) c62Var.f6rOkeW;
        if (handler != null) {
            handler.post(new t12(c62Var, bt1Var, 8));
        }
        ETXmI();
        s02 s02Var = this.LyrUgTu;
        s02Var.getClass();
        x32 x32Var = this.jaf6vzc1U;
        x32Var.QVd7WzeM = s02Var;
        Timeline_t78RT t78rt = this.wZgCypW;
        t78rt.getClass();
        x32Var.K9OlLG.ul9uLJUM = t78rt;
        x32Var.ETXmI = new l10(23, this);
    }

    @Override // defpackage.MediaCodec_z42
    public final gx1 K54fJgGL() {
        return this;
    }

    @Override // defpackage.MediaCodec_z42
    public final String K9OlLG() {
        return "MediaCodecAudioRenderer";
    }

    @Override // defpackage.MediaCodec_z42
    public final Graphics_VfGLH9F NypfFTf(MediaCodec_u42 u42Var, i42 i42Var, float f) {
        int i;
        i42[] i42VarArr = this.qLct9R1Ik;
        i42VarArr.getClass();
        int length = i42VarArr.length;
        int i2 = i42Var.K9OlLG;
        int i3 = 0;
        if (length != 1) {
            for (i42 i42Var2 : i42VarArr) {
                if (u42Var.ul9uLJUM(i42Var, i42Var2).ul9uLJUM != 0) {
                    i2 = Math.max(i2, i42Var2.K9OlLG);
                }
            }
        }
        String str = u42Var.f6rOkeW;
        this.f8UnRI8 = i2;
        HashSet hashSet = rLT2732.f6rOkeW;
        this.UwABhz = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str2 = u42Var.ezDzCv6;
        int i4 = this.f8UnRI8;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str2);
        int i5 = i42Var.j8bBm6Bc;
        mediaFormat.setInteger("channel-count", i5);
        int i6 = i42Var.IexGxNR;
        mediaFormat.setInteger("sample-rate", i6);
        MediaCodec_L8WylxF6.wG8XtF(mediaFormat, i42Var.qLct9R1Ik);
        MediaCodec_L8WylxF6.rDKpR1(mediaFormat, "max-input-size", i4);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        String str3 = i42Var.wZgCypW;
        if ("audio/ac4".equals(str3)) {
            Pair ezDzCv6 = q50.ezDzCv6(i42Var);
            if (ezDzCv6 != null) {
                MediaCodec_L8WylxF6.rDKpR1(mediaFormat, "profile", ((Integer) ezDzCv6.first).intValue());
                MediaCodec_L8WylxF6.rDKpR1(mediaFormat, "level", ((Integer) ezDzCv6.second).intValue());
            }
            if (Build.VERSION.SDK_INT <= 28) {
                mediaFormat.setInteger("ac4-Net_is-sync", 1);
            }
        }
        f32 f32Var = new f32();
        f32Var.l844Z("audio/raw");
        f32Var.lfEweIeJ = i5;
        f32Var.Nz1TwXGk = i6;
        f32Var.IexGxNR = 4;
        i42 i42Var3 = new i42(f32Var);
        x32 x32Var = this.jaf6vzc1U;
        if (x32Var.K9OlLG(i42Var3) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i7 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.SVzd8));
        }
        i42 i42Var4 = null;
        if (Objects.equals(str3, "audio/iamf")) {
            p32 p32Var = x32Var.K9OlLG;
            u02 u02Var = p32Var != null ? p32Var.l844Z : null;
            int Ads_i8 = 12;
            if (u02Var == null) {
                EffectDef_ZbzY8.EdgpIq("AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                mediaFormat.setInteger("channel-mask", 12);
                mediaFormat.setInteger("max-output-channel-count", 2);
            } else {
                n41 n41Var = y32.f6rOkeW;
                Iterator it = u02Var.ul9uLJUM.iterator();
                while (true) {
                    x21 x21Var = (x21) it;
                    if (!x21Var.hasNext()) {
                        i = 0;
                        break;
                    }
                    Integer num = (Integer) x21Var.next();
                    i = num.intValue();
                    if (y32.f6rOkeW.contains(num)) {
                        break;
                    }
                }
                if (i != 0) {
                    Ads_i8 = i;
                } else {
                    Iterator it2 = u02Var.ezDzCv6.iterator();
                    while (true) {
                        x21 x21Var2 = (x21) it2;
                        if (!x21Var2.hasNext()) {
                            break;
                        }
                        Integer num2 = (Integer) x21Var2.next();
                        int intValue = num2.intValue();
                        if (y32.f6rOkeW.contains(num2)) {
                            i3 = intValue;
                            break;
                        }
                    }
                    if (i3 != 0) {
                        Ads_i8 = i3;
                    }
                }
                int bitCount = Integer.bitCount(Ads_i8);
                mediaFormat.setInteger("channel-mask", Ads_i8);
                mediaFormat.setInteger("max-output-channel-count", bitCount);
            }
        }
        OR3ZV9Ue(mediaFormat);
        if ("audio/raw".equals(u42Var.whjgU) && !"audio/raw".equals(str3)) {
            i42Var4 = i42Var;
        }
        this.jdqpC = i42Var4;
        return new Graphics_VfGLH9F(u42Var, mediaFormat, i42Var, null, this.s58UT5AXy, 21);
    }

    @Override // defpackage.MediaCodec_z42
    public final boolean Nz1TwXGk() {
        boolean UgSSdblux;
        if (this.jaf6vzc1U.rGxYDgGQl()) {
            this.GzHHoVv = -9223372036854775807L;
            this.VyNX2 = true;
            return true;
        }
        if (!this.VyNX2 || !this.tDwmhV29) {
            return false;
        }
        if (vMWSEP5G()) {
            UgSSdblux = this.v1apS;
        } else {
            u62 u62Var = this.VqSO4Lt;
            u62Var.getClass();
            UgSSdblux = u62Var.UgSSdblux();
        }
        if (!UgSSdblux || vMWSEP5G()) {
            return false;
        }
        this.wZgCypW.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.GzHHoVv;
        if (j != -9223372036854775807L) {
            return elapsedRealtime - j < 100;
        }
        this.GzHHoVv = elapsedRealtime;
        return true;
    }

    @Override // defpackage.MediaCodec_z42
    public final void QVd7WzeM() {
        MediaCodec_khwFzL khwfzl;
        dFMsijD dfmsijd;
        toFKcDWS9 tofkcdws9;
        Handler handler;
        p32 p32Var = this.jaf6vzc1U.K9OlLG;
        kc0 kc0Var = p32Var.ezDzCv6;
        if (kc0Var != null) {
            kc0Var.l844Z();
        }
        bn bnVar = p32Var.UgSSdblux;
        if (bnVar != null && bnVar.ADIKda) {
            bnVar.VqSO4Lt = null;
            Context context = (Context) bnVar.QVd7WzeM;
            EffectDef_lr.vm8bbaTX(context).unregisterAudioDeviceCallback((x02) bnVar.yzolvGg);
            if (Build.VERSION.SDK_INT >= 32 && (dfmsijd = (dFMsijD) bnVar.K9OlLG) != null) {
                Spatializer spatializer = (Spatializer) dfmsijd.AAWjF6fH;
                if (spatializer != null && (tofkcdws9 = (toFKcDWS9) dfmsijd.ETXmI) != null && (handler = (Handler) dfmsijd.QVd7WzeM) != null) {
                    spatializer.removeOnSpatializerStateChangedListener(tofkcdws9);
                    handler.removeCallbacksAndMessages(null);
                }
                bnVar.K9OlLG = null;
            }
            context.unregisterReceiver((YBWyI1m) bnVar.LyrUgTu);
            z02 z02Var = (z02) bnVar.wZgCypW;
            if (z02Var != null) {
                z02Var.f6rOkeW.unregisterContentObserver(z02Var);
            }
            bnVar.ADIKda = false;
        }
        if (Build.VERSION.SDK_INT < 35 || (khwfzl = this.s58UT5AXy) == null) {
            return;
        }
        ((HashSet) khwfzl.AAWjF6fH).clear();
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) khwfzl.QVd7WzeM;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final boolean QsFrG(long j, long j2, MediaCodec_r42 r42Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean Ads_z, boolean z2, i42 i42Var) {
        byteBuffer.getClass();
        this.MknLd6D = -9223372036854775807L;
        if (this.jdqpC != null && (i2 & 2) != 0) {
            r42Var.getClass();
            r42Var.AAWjF6fH(i);
            return true;
        }
        x32 x32Var = this.jaf6vzc1U;
        if (Ads_z) {
            if (r42Var != null) {
                r42Var.AAWjF6fH(i);
            }
            this.hnbcH.UgSSdblux += i3;
            x32Var.JDp16 = true;
            return true;
        }
        try {
            if (!x32Var.rj2oTU(byteBuffer, j3, i3)) {
                this.MknLd6D = j3;
                return false;
            }
            if (r42Var != null) {
                r42Var.AAWjF6fH(i);
            }
            this.hnbcH.l844Z += i3;
            return true;
        } catch (n22 e) {
            i42 i42Var2 = this.Iae6nVod2;
            if (this.OR3ZV9Ue) {
                ETXmI();
            }
            throw LyrUgTu(e, i42Var2, false, 5001);
        } catch (o22 e2) {
            if (this.OR3ZV9Ue) {
                ETXmI();
            }
            throw LyrUgTu(e2, i42Var, e2.AAWjF6fH, 5002);
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void UgSSdblux() {
        qKXwb9();
        this.tDwmhV29 = false;
        x32 x32Var = this.jaf6vzc1U;
        x32Var.vnhhF08tq = false;
        if (x32Var.ETXmI()) {
            n32 n32Var = x32Var.qLct9R1Ik;
            q32 q32Var = n32Var.l844Z;
            q32Var.QVd7WzeM = 0L;
            q32Var.rGxYDgGQl = 0;
            q32Var.rj2oTU = 0;
            q32Var.ETXmI = 0L;
            q32Var.u7AVZt5 = -9223372036854775807L;
            q32Var.nccOKIk2y = -9223372036854775807L;
            if (q32Var.O6GpiiET == -9223372036854775807L) {
                q32Var.pCMOplmOO.f6rOkeW(0);
            }
            q32Var.LjzdkTaiR = q32Var.ezDzCv6();
            if (!n32Var.AAWjF6fH || n32Var.whjgU()) {
                n32Var.f6rOkeW.pause();
            }
        }
        this.pKfbhz1 = false;
        this.GzHHoVv = -9223372036854775807L;
        this.VyNX2 = false;
    }

    @Override // defpackage.MediaCodec_z42
    public final long UhKhm3qDn(long j) {
        long LjzdkTaiR;
        x32 x32Var = this.jaf6vzc1U;
        boolean Ads_z = x32Var.rGxYDgGQl() && this.MknLd6D != -9223372036854775807L;
        if (this.tDwmhV29) {
            if (!x32Var.ETXmI()) {
                LjzdkTaiR = -9223372036854775807L;
            } else if (x32Var.LyrUgTu.ezDzCv6()) {
                LjzdkTaiR = to0.v1apS(((r12) x32Var.LyrUgTu.l844Z).whjgU, x32Var.qLct9R1Ik.f6rOkeW.getBufferSizeInFrames());
            } else {
                long bufferSizeInFrames = x32Var.qLct9R1Ik.f6rOkeW.getBufferSizeInFrames();
                int NypfFTf = EffectDef_BglaSBzKQ.NypfFTf(((r12) x32Var.LyrUgTu.l844Z).f6rOkeW);
                PoseTrack_ATPsxy9L.QsFrG(NypfFTf != -2147483647);
                LjzdkTaiR = to0.LjzdkTaiR(bufferSizeInFrames, 1000000L, NypfFTf, RoundingMode.DOWN);
            }
            if (this.pKfbhz1 && Ads_z && LjzdkTaiR != -9223372036854775807L) {
                float min = Math.min(LjzdkTaiR, this.MknLd6D - j);
                b1 b1Var = x32Var.v1apS;
                return Math.max(10000L, (long) ((min / (b1Var != null ? b1Var.f6rOkeW : 1.0f)) / 2.0f));
            }
        } else if (Ads_z || this.rhcemTaC) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // defpackage.MediaCodec_z42
    public final void VIhQS3(Exception exc) {
        EffectDef_ZbzY8.VIhQS3("Audio codec error", exc);
        c62 c62Var = this.Wfzx5PyIL;
        Handler handler = (Handler) c62Var.f6rOkeW;
        if (handler != null) {
            handler.post(new t12(c62Var, exc, 6));
        }
    }

    @Override // defpackage.fy1
    public final void ezDzCv6(int i, Object obj) {
        MediaCodec_khwFzL khwfzl;
        x32 x32Var = this.jaf6vzc1U;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            if (x32Var.Nz1TwXGk != floatValue) {
                x32Var.Nz1TwXGk = floatValue;
                if (x32Var.ETXmI()) {
                    x32Var.qLct9R1Ik.f6rOkeW.setVolume(x32Var.Nz1TwXGk);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            kz kzVar = (kz) obj;
            kzVar.getClass();
            if (x32Var.rj2oTU.equals(kzVar)) {
                return;
            }
            x32Var.rj2oTU = kzVar;
            x32Var.AAWjF6fH();
            return;
        }
        if (i == 6) {
            k90 k90Var = (k90) obj;
            k90Var.getClass();
            if (x32Var.w1oFEcp8.equals(k90Var)) {
                return;
            }
            if (x32Var.qLct9R1Ik != null) {
                x32Var.w1oFEcp8.getClass();
            }
            x32Var.w1oFEcp8 = k90Var;
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            x32Var.UhKhm3qDn = audioDeviceInfo;
            n32 n32Var = x32Var.qLct9R1Ik;
            if (n32Var != null) {
                n32Var.f6rOkeW.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.SVzd8 = ((Integer) obj).intValue();
            MediaCodec_r42 r42Var = this.EdgpIq;
            if (r42Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.SVzd8));
            r42Var.UgSSdblux(bundle);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            int i2 = x32Var.EdgpIq;
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (i2 == intValue) {
                return;
            }
            x32Var.EdgpIq = intValue;
            x32Var.AAWjF6fH();
            return;
        }
        if (i == 9) {
            obj.getClass();
            x32Var.LjzdkTaiR = ((Boolean) obj).booleanValue();
            u32 u32Var = new u32(x32Var.v1apS, -9223372036854775807L, -9223372036854775807L);
            if (x32Var.ETXmI()) {
                x32Var.rGxYDgGQl = u32Var;
                return;
            } else {
                x32Var.O6GpiiET = u32Var;
                return;
            }
        }
        if (i != 10) {
            if (i != 11) {
                return;
            }
            hw1 hw1Var = (hw1) obj;
            hw1Var.getClass();
            this.udFZ2CUi = hw1Var;
            return;
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        if (x32Var.NypfFTf) {
            if (x32Var.udFZ2CUi == intValue2) {
                x32Var.NypfFTf = false;
            }
            if (Build.VERSION.SDK_INT >= 35 || (khwfzl = this.s58UT5AXy) == null) {
            }
            khwfzl.LjzdkTaiR(intValue2);
            return;
        }
        if (x32Var.udFZ2CUi != intValue2) {
            x32Var.udFZ2CUi = intValue2;
            x32Var.AAWjF6fH();
        }
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void f6rOkeW(long j, boolean Ads_z, boolean z2) {
        super.f6rOkeW(j, Ads_z, z2);
        this.jaf6vzc1U.f6rOkeW();
        this.xBmcM = j;
        this.MknLd6D = -9223372036854775807L;
        this.GzHHoVv = -9223372036854775807L;
        this.VyNX2 = false;
        this.kpJ6UDC = false;
        this.pKfbhz1 = false;
        this.WAs82OgJ = true;
    }

    @Override // defpackage.gx1
    public final long l844Z() {
        if (this.K9OlLG == 2) {
            qKXwb9();
        }
        return this.xBmcM;
    }

    @Override // defpackage.MediaCodec_z42
    public final void nRQYckxJL(i42 i42Var, MediaFormat mediaFormat) {
        int integer;
        w52 w52Var;
        i42 i42Var2 = this.jdqpC;
        DataModel_m61 m61Var = null;
        if (i42Var2 != null) {
            i42Var = i42Var2;
        } else if (this.EdgpIq != null) {
            mediaFormat.getClass();
            int integer2 = "audio/raw".equals(i42Var.wZgCypW) ? i42Var.BeCsUfuE : mediaFormat.containsKey("pcm-encoding") ? mediaFormat.getInteger("pcm-encoding") : mediaFormat.containsKey("v-bits-per-sample") ? to0.whjgU(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            int integer3 = mediaFormat.getInteger("channel-count");
            int i = i42Var.Nz1TwXGk;
            if (i == -1 || i42Var.j8bBm6Bc != integer3) {
                i = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer3) {
                i = integer;
            }
            f32 f32Var = new f32();
            f32Var.l844Z("audio/raw");
            f32Var.IexGxNR = integer2;
            f32Var.BeCsUfuE = i42Var.jFnKp;
            f32Var.jFnKp = i42Var.HyZdy;
            f32Var.QVd7WzeM = i42Var.ETXmI;
            f32Var.f6rOkeW = i42Var.f6rOkeW;
            f32Var.whjgU = i42Var.whjgU;
            f32Var.ezDzCv6 = h41.O6GpiiET(i42Var.ezDzCv6);
            f32Var.ul9uLJUM = i42Var.ul9uLJUM;
            f32Var.l844Z = i42Var.l844Z;
            f32Var.UgSSdblux = i42Var.UgSSdblux;
            f32Var.lfEweIeJ = integer3;
            f32Var.j8bBm6Bc = i;
            f32Var.Nz1TwXGk = mediaFormat.getInteger("sample-rate");
            i42Var = new i42(f32Var);
            if (this.UwABhz) {
                int i2 = i42Var.j8bBm6Bc;
                if (i2 == 3) {
                    m61Var = OsEvye.f6rOkeW;
                } else if (i2 == 5) {
                    m61Var = OsEvye.whjgU;
                } else if (i2 == 6) {
                    m61Var = OsEvye.ezDzCv6;
                } else if (i2 == 7) {
                    m61Var = OsEvye.ul9uLJUM;
                } else if (i2 != 8) {
                    DataModel_m61 m61Var2 = OsEvye.f6rOkeW;
                } else {
                    m61Var = OsEvye.l844Z;
                }
            }
        }
        try {
            int i3 = Build.VERSION.SDK_INT;
            boolean Ads_z = true;
            if (i3 >= 29) {
                if (this.OR3ZV9Ue) {
                    ETXmI();
                }
                PoseTrack_ATPsxy9L.QsFrG(i3 >= 29);
            }
            x32 x32Var = this.jaf6vzc1U;
            Graphics_hp hpVar = new Graphics_hp(i42Var);
            hpVar.QVd7WzeM = m61Var;
            g8 g8Var = this.kYyJL6z;
            hpVar.ETXmI = g8Var;
            hpVar.yzolvGg = this.u7AVZt5;
            if (!g8Var.HFMOOd6dn() && (w52Var = (w52) hpVar.yzolvGg) != null) {
                if (((g8) hpVar.ETXmI).l844Z(w52Var.f6rOkeW) == -1) {
                    Ads_z = false;
                }
                PoseTrack_ATPsxy9L.IexGxNR(Ads_z);
            }
            x32Var.VqSO4Lt(new l22(hpVar));
            JYycKj(this.ABtCvv);
        } catch (m22 e) {
            throw LyrUgTu(e, e.ADIKda, false, 5001);
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final ArrayList nxY6Wnl(iz1 iz1Var, i42 i42Var) {
        l51 whjgU;
        if (i42Var.wZgCypW == null) {
            whjgU = l51.yzolvGg;
        } else {
            if (this.jaf6vzc1U.K9OlLG(i42Var) != 0) {
                List f6rOkeW = MediaCodec_d52.f6rOkeW("audio/raw", false, false);
                MediaCodec_u42 u42Var = f6rOkeW.isEmpty() ? null : (MediaCodec_u42) f6rOkeW.get(0);
                if (u42Var != null) {
                    whjgU = h41.VqSO4Lt(u42Var);
                }
            }
            whjgU = MediaCodec_d52.whjgU(iz1Var, i42Var, false, false);
        }
        HashMap hashMap = MediaCodec_d52.f6rOkeW;
        ArrayList arrayList = new ArrayList(whjgU);
        Collections.sort(arrayList, new pLeqNID(21, new ax1(this.ofb4fG, i42Var)));
        return arrayList;
    }

    @Override // defpackage.MediaCodec_z42
    public final void oi1me3gJ(long j) {
        this.jaf6vzc1U.j8bBm6Bc = j;
    }

    @Override // defpackage.gx1
    public final b1 pCMOplmOO() {
        return this.jaf6vzc1U.v1apS;
    }

    public final void qKXwb9() {
        long j;
        long j2;
        ArrayDeque arrayDeque;
        long j3;
        IexGxNR();
        x32 x32Var = this.jaf6vzc1U;
        Net_M1A8Hm7 m1A8Hm7 = x32Var.nRQYckxJL;
        if (!x32Var.ETXmI() || x32Var.rDKpR1) {
            j = Long.MIN_VALUE;
            j2 = Long.MIN_VALUE;
        } else {
            long min = Math.min(x32Var.qLct9R1Ik.ezDzCv6(), to0.v1apS(((r12) x32Var.LyrUgTu.l844Z).whjgU, x32Var.yzolvGg()));
            while (true) {
                arrayDeque = x32Var.HFMOOd6dn;
                if (arrayDeque.isEmpty() || min < ((u32) arrayDeque.getFirst()).ezDzCv6) {
                    break;
                } else {
                    x32Var.O6GpiiET = (u32) arrayDeque.remove();
                }
            }
            u32 u32Var = x32Var.O6GpiiET;
            long j4 = min - u32Var.ezDzCv6;
            long u7AVZt5 = to0.u7AVZt5(j4, u32Var.f6rOkeW.f6rOkeW);
            if (arrayDeque.isEmpty()) {
                dx dxVar = (dx) m1A8Hm7.ETXmI;
                if (!dxVar.UgSSdblux()) {
                    j = Long.MIN_VALUE;
                } else if (dxVar.LyrUgTu >= 1024) {
                    long j5 = dxVar.yzolvGg;
                    dxVar.AAWjF6fH.getClass();
                    long f6rOkeW = j5 - (r10.ADIKda.f6rOkeW() * (r10.AAWjF6fH * r10.whjgU));
                    int i = dxVar.pCMOplmOO.f6rOkeW;
                    int i2 = dxVar.HFMOOd6dn.f6rOkeW;
                    j = Long.MIN_VALUE;
                    long j6 = dxVar.LyrUgTu;
                    j4 = i == i2 ? to0.LjzdkTaiR(j4, f6rOkeW, j6, RoundingMode.DOWN) : to0.LjzdkTaiR(j4, f6rOkeW * i, j6 * i2, RoundingMode.DOWN);
                } else {
                    j = Long.MIN_VALUE;
                    j4 = (long) (dxVar.ezDzCv6 * j4);
                }
                u32 u32Var2 = x32Var.O6GpiiET;
                j3 = u32Var2.whjgU + j4;
                u32Var2.ul9uLJUM = j4 - u7AVZt5;
            } else {
                j = Long.MIN_VALUE;
                u32 u32Var3 = x32Var.O6GpiiET;
                j3 = u32Var3.whjgU + u7AVZt5 + u32Var3.ul9uLJUM;
            }
            long j7 = ((b42) m1A8Hm7.QVd7WzeM).ETXmI;
            j2 = to0.v1apS(((r12) x32Var.LyrUgTu.l844Z).whjgU, j7) + j3;
            long j8 = x32Var.A05T2PMh;
            if (j7 > j8) {
                long v1apS = to0.v1apS(((r12) x32Var.LyrUgTu.l844Z).whjgU, j7 - j8);
                x32Var.A05T2PMh = j7;
                x32Var.VIhQS3 += v1apS;
                if (x32Var.Je7HgT == null) {
                    x32Var.Je7HgT = new Handler(Looper.myLooper());
                }
                x32Var.Je7HgT.removeCallbacksAndMessages(null);
                x32Var.Je7HgT.postDelayed(new Net_rs0(20, x32Var), 100L);
            }
        }
        if (j2 != j) {
            if (!this.WAs82OgJ) {
                j2 = Math.max(this.xBmcM, j2);
            }
            this.xBmcM = j2;
            this.WAs82OgJ = false;
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void rinpGNjq6() {
        try {
            x32 x32Var = this.jaf6vzc1U;
            if (!x32Var.HyZdy && x32Var.ETXmI() && x32Var.HFMOOd6dn()) {
                x32Var.wZgCypW();
                x32Var.HyZdy = true;
            }
            long j = this.RB9Whqf.pCMOplmOO;
            if (j != -9223372036854775807L) {
                this.MknLd6D = j;
            }
        } catch (o22 e) {
            throw LyrUgTu(e, e.QVd7WzeM, e.AAWjF6fH, true != this.OR3ZV9Ue ? 5002 : 5003);
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void tGbU5au(xs1 xs1Var) {
        i42 i42Var;
        if (Build.VERSION.SDK_INT < 29 || (i42Var = xs1Var.whjgU) == null || !Objects.equals(i42Var.wZgCypW, "audio/opus") || !this.OR3ZV9Ue) {
            return;
        }
        ByteBuffer byteBuffer = xs1Var.UgSSdblux;
        byteBuffer.getClass();
        xs1Var.whjgU.getClass();
        if (byteBuffer.remaining() == 8) {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong();
            n32 n32Var = this.jaf6vzc1U.qLct9R1Ik;
            if (n32Var != null) {
                n32Var.whjgU();
            }
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final boolean udFZ2CUi(i42 i42Var) {
        ETXmI();
        return this.jaf6vzc1U.K9OlLG(i42Var) != 0;
    }

    @Override // defpackage.MediaCodec_z42
    public final void ul9uLJUM() {
        this.jaf6vzc1U.qLct9R1Ik();
        this.tDwmhV29 = true;
    }

    @Override // defpackage.MediaCodec_z42
    public final void vm8bbaTX() {
        this.jaf6vzc1U.JDp16 = true;
    }

    @Override // defpackage.MediaCodec_z42
    public final dt1 w1oFEcp8(MediaCodec_u42 u42Var, i42 i42Var, i42 i42Var2, boolean Ads_z) {
        int i;
        int i2;
        dt1 ul9uLJUM = u42Var.ul9uLJUM(i42Var, i42Var2);
        int i3 = ul9uLJUM.l844Z;
        if (this.vnhhF08tq == null && udFZ2CUi(i42Var2)) {
            i3 |= 32768;
        }
        String str = u42Var.f6rOkeW;
        if (i42Var2.K9OlLG > this.f8UnRI8) {
            i3 |= 64;
        }
        if (i3 != 0) {
            i2 = 0;
            i = i3;
        } else {
            i = 0;
            i2 = ul9uLJUM.ul9uLJUM;
        }
        return new dt1(str, i42Var, i42Var2, i2, i);
    }

    @Override // defpackage.gx1
    public final void whjgU(b1 b1Var) {
        x32 x32Var = this.jaf6vzc1U;
        x32Var.getClass();
        float f = b1Var.f6rOkeW;
        String str = to0.f6rOkeW;
        b1 b1Var2 = new b1(Math.max(0.1f, Math.min(f, 8.0f)), Math.max(0.1f, Math.min(b1Var.whjgU, 8.0f)));
        x32Var.v1apS = b1Var2;
        u32 u32Var = new u32(b1Var2, -9223372036854775807L, -9223372036854775807L);
        if (x32Var.ETXmI()) {
            x32Var.rGxYDgGQl = u32Var;
        } else {
            x32Var.O6GpiiET = u32Var;
        }
    }
}
