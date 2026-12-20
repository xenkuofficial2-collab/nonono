package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Debug;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MediaCodec_KRZW7r8 {
    public final ZiYF2Xle AAWjF6fH;
    public volatile long ADIKda;
    public MediaCodec BeCsUfuE;
    public final Handler ETXmI;
    public volatile boolean HFMOOd6dn;
    public boolean HyZdy;
    public boolean IexGxNR;
    public volatile boolean JDp16;
    public final pNzm47Cy K9OlLG;
    public boolean LjzdkTaiR;
    public final L5mgJ LyrUgTu;
    public MediaExtractor Nz1TwXGk;
    public long O6GpiiET;
    public final HandlerThread QVd7WzeM;
    public volatile long UgSSdblux;
    public volatile long VqSO4Lt;
    public volatile String YjE2wtb2;
    public volatile boolean efpUr;
    public final boolean ezDzCv6;
    public final String f6rOkeW;
    public int j8bBm6Bc;
    public boolean jFnKp;
    public volatile long kYyJL6z;
    public final OeH2scV0n l844Z;
    public MediaExtractor lfEweIeJ;
    public volatile boolean nccOKIk2y;
    public volatile long pCMOplmOO;
    public final AtomicReference qLct9R1Ik;
    public OeH2scV0n rDKpR1;
    public final Object rGxYDgGQl;
    public volatile boolean rj2oTU;
    public volatile boolean u7AVZt5;
    public final boolean ul9uLJUM;
    public long v1apS;
    public volatile UK0x5 wDcZsq;
    public volatile ibygrU wG8XtF;
    public final L5mgJ wZgCypW;
    public final Surface whjgU;
    public final AtomicBoolean yzolvGg;

    /* JADX WARN: Type inference failed for: r4v5, types: [L5mgJ] */
    /* JADX WARN: Type inference failed for: r4v6, types: [L5mgJ] */
    public MediaCodec_KRZW7r8(String str, Surface surface, boolean Ads_z, boolean z2, HPZQsUh hPZQsUh) {
        str.getClass();
        this.f6rOkeW = str;
        this.whjgU = surface;
        this.ezDzCv6 = Ads_z;
        this.ul9uLJUM = z2;
        this.l844Z = hPZQsUh;
        this.UgSSdblux = -1L;
        this.pCMOplmOO = -1L;
        this.ADIKda = Long.MIN_VALUE;
        final int i = 0;
        this.AAWjF6fH = new ZiYF2Xle(0.75f, 64, 2, false);
        HandlerThread handlerThread = new HandlerThread(lwH0w.pCMOplmOO(str.hashCode(), "VideoSurfaceDecoder-"));
        handlerThread.start();
        this.QVd7WzeM = handlerThread;
        this.ETXmI = new Handler(handlerThread.getLooper());
        this.yzolvGg = new AtomicBoolean(false);
        this.LyrUgTu = new Runnable(this) { // from class: L5mgJ
            public final /* synthetic */ MediaCodec_KRZW7r8 AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                mhKpKc mhkpkc;
                int i2 = i;
                MediaCodec_KRZW7r8 kRZW7r8 = this.AAWjF6fH;
                switch (i2) {
                    case 0:
                        long j = kRZW7r8.VqSO4Lt;
                        try {
                        } catch (OutOfMemoryError e) {
                            kRZW7r8.l844Z(e);
                            kRZW7r8.rj2oTU = false;
                            kRZW7r8.yzolvGg.set(false);
                            if (kRZW7r8.VqSO4Lt == j && kRZW7r8.qLct9R1Ik.get() == null) {
                                return;
                            }
                        }
                        try {
                            try {
                                kRZW7r8.rj2oTU = true;
                                synchronized (kRZW7r8.rGxYDgGQl) {
                                    kRZW7r8.LjzdkTaiR = false;
                                }
                                mhkpkc = (mhKpKc) kRZW7r8.qLct9R1Ik.getAndSet(null);
                                if (mhkpkc == null) {
                                    kRZW7r8.rj2oTU = false;
                                }
                                Trace.beginSection(mhkpkc != null ? "kf:capturePass" : "kf:decodePass");
                            } catch (Exception e2) {
                                kRZW7r8.ezDzCv6(e2, "decode");
                            }
                            try {
                                kRZW7r8.whjgU(mhkpkc);
                                Trace.endSection();
                                kRZW7r8.K9OlLG.ul9uLJUM = false;
                                kRZW7r8.rj2oTU = false;
                                kRZW7r8.yzolvGg.set(false);
                                if (kRZW7r8.VqSO4Lt == j && kRZW7r8.qLct9R1Ik.get() == null) {
                                    return;
                                }
                                try {
                                    kRZW7r8.QVd7WzeM();
                                    return;
                                } catch (OutOfMemoryError unused) {
                                    kRZW7r8.yzolvGg.set(false);
                                    return;
                                }
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            kRZW7r8.rj2oTU = false;
                            kRZW7r8.yzolvGg.set(false);
                            if (kRZW7r8.VqSO4Lt != j || kRZW7r8.qLct9R1Ik.get() != null) {
                                try {
                                    kRZW7r8.QVd7WzeM();
                                } catch (OutOfMemoryError unused2) {
                                    kRZW7r8.yzolvGg.set(false);
                                }
                            }
                            throw th2;
                        }
                    default:
                        try {
                            kRZW7r8.QVd7WzeM();
                            return;
                        } catch (OutOfMemoryError unused3) {
                            kRZW7r8.yzolvGg.set(false);
                            return;
                        }
                }
            }
        };
        final int i2 = 1;
        this.wZgCypW = new Runnable(this) { // from class: L5mgJ
            public final /* synthetic */ MediaCodec_KRZW7r8 AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                mhKpKc mhkpkc;
                int i22 = i2;
                MediaCodec_KRZW7r8 kRZW7r8 = this.AAWjF6fH;
                switch (i22) {
                    case 0:
                        long j = kRZW7r8.VqSO4Lt;
                        try {
                        } catch (OutOfMemoryError e) {
                            kRZW7r8.l844Z(e);
                            kRZW7r8.rj2oTU = false;
                            kRZW7r8.yzolvGg.set(false);
                            if (kRZW7r8.VqSO4Lt == j && kRZW7r8.qLct9R1Ik.get() == null) {
                                return;
                            }
                        }
                        try {
                            try {
                                kRZW7r8.rj2oTU = true;
                                synchronized (kRZW7r8.rGxYDgGQl) {
                                    kRZW7r8.LjzdkTaiR = false;
                                }
                                mhkpkc = (mhKpKc) kRZW7r8.qLct9R1Ik.getAndSet(null);
                                if (mhkpkc == null) {
                                    kRZW7r8.rj2oTU = false;
                                }
                                Trace.beginSection(mhkpkc != null ? "kf:capturePass" : "kf:decodePass");
                            } catch (Exception e2) {
                                kRZW7r8.ezDzCv6(e2, "decode");
                            }
                            try {
                                kRZW7r8.whjgU(mhkpkc);
                                Trace.endSection();
                                kRZW7r8.K9OlLG.ul9uLJUM = false;
                                kRZW7r8.rj2oTU = false;
                                kRZW7r8.yzolvGg.set(false);
                                if (kRZW7r8.VqSO4Lt == j && kRZW7r8.qLct9R1Ik.get() == null) {
                                    return;
                                }
                                try {
                                    kRZW7r8.QVd7WzeM();
                                    return;
                                } catch (OutOfMemoryError unused) {
                                    kRZW7r8.yzolvGg.set(false);
                                    return;
                                }
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            kRZW7r8.rj2oTU = false;
                            kRZW7r8.yzolvGg.set(false);
                            if (kRZW7r8.VqSO4Lt != j || kRZW7r8.qLct9R1Ik.get() != null) {
                                try {
                                    kRZW7r8.QVd7WzeM();
                                } catch (OutOfMemoryError unused2) {
                                    kRZW7r8.yzolvGg.set(false);
                                }
                            }
                            throw th2;
                        }
                    default:
                        try {
                            kRZW7r8.QVd7WzeM();
                            return;
                        } catch (OutOfMemoryError unused3) {
                            kRZW7r8.yzolvGg.set(false);
                            return;
                        }
                }
            }
        };
        pNzm47Cy pnzm47cy = new pNzm47Cy();
        pnzm47cy.f6rOkeW = Long.MIN_VALUE;
        pnzm47cy.whjgU = Long.MIN_VALUE;
        this.K9OlLG = pnzm47cy;
        this.qLct9R1Ik = new AtomicReference(null);
        this.rGxYDgGQl = new Object();
        this.O6GpiiET = Long.MIN_VALUE;
        this.v1apS = Long.MIN_VALUE;
        this.j8bBm6Bc = -1;
    }

    public static ibygrU ETXmI(MediaFormat mediaFormat) {
        Object qTFpCLH;
        Float f;
        String string = mediaFormat.getString("mime");
        if (string == null) {
            string = "?";
        }
        String str = string;
        Integer yzolvGg = yzolvGg(mediaFormat, "width");
        int intValue = yzolvGg != null ? yzolvGg.intValue() : 0;
        Integer yzolvGg2 = yzolvGg(mediaFormat, "height");
        int intValue2 = yzolvGg2 != null ? yzolvGg2.intValue() : 0;
        if (yzolvGg(mediaFormat, "frame-rate") != null) {
            f = Float.valueOf(r1.intValue());
        } else {
            try {
                qTFpCLH = Float.valueOf(mediaFormat.getFloat("frame-rate"));
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = null;
            }
            f = (Float) qTFpCLH;
        }
        return new ibygrU(str, intValue, intValue2, f, yzolvGg(mediaFormat, "profile"), yzolvGg(mediaFormat, "level"), yzolvGg(mediaFormat, "color-transfer"), yzolvGg(mediaFormat, "color-standard"));
    }

    public static final Integer yzolvGg(MediaFormat mediaFormat, String str) {
        Object qTFpCLH;
        try {
            qTFpCLH = Integer.valueOf(mediaFormat.getInteger(str));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        return (Integer) qTFpCLH;
    }

    public final boolean AAWjF6fH(long j) {
        if (!this.HFMOOd6dn) {
            return false;
        }
        if (j == this.ADIKda) {
            return true;
        }
        if (this.JDp16 && j > this.UgSSdblux) {
            return true;
        }
        if (this.UgSSdblux < j) {
            return false;
        }
        return this.pCMOplmOO < 0 ? this.UgSSdblux == j : this.pCMOplmOO < j;
    }

    public final void ADIKda(long j, OeH2scV0n oeH2scV0n) {
        if (this.u7AVZt5 || this.nccOKIk2y) {
            return;
        }
        this.rDKpR1 = oeH2scV0n;
        this.VqSO4Lt = j;
        QVd7WzeM();
    }

    public final MediaCodec HFMOOd6dn(MediaFormat mediaFormat, String str) {
        MediaCodec mediaCodec;
        ibygrU ibygru = this.wG8XtF;
        Exception e = new GWv0u("Ads_no software decoder", 9);
        List list = MediaCodec_DL0F56nYJ.f6rOkeW;
        Iterator it = MediaCodec_DL0F56nYJ.whjgU(ibygru != null ? ibygru.whjgU : 0, ibygru != null ? ibygru.ezDzCv6 : 0, str).iterator();
        while (it.hasNext()) {
            MediaCodec mediaCodec2 = null;
            try {
                mediaCodec = MediaCodec.createByCodecName((String) it.next());
                try {
                    mediaCodec.configure(mediaFormat, this.whjgU, (MediaCrypto) null, 0);
                    mediaCodec.start();
                    return mediaCodec;
                } catch (Exception e2) {
                    e = e2;
                    if (mediaCodec != null) {
                        try {
                            mediaCodec.release();
                        } catch (Throwable unused) {
                        }
                    }
                } catch (OutOfMemoryError e3) {
                    e = e3;
                    mediaCodec2 = mediaCodec;
                    if (mediaCodec2 != null) {
                        try {
                            mediaCodec2.release();
                        } catch (Throwable unused2) {
                        }
                    }
                    throw e;
                }
            } catch (Exception e4) {
                e = e4;
                mediaCodec = null;
            } catch (OutOfMemoryError e5) {
                e = e5;
            }
        }
        throw e;
    }

    public final void QVd7WzeM() {
        if (this.u7AVZt5 || this.nccOKIk2y) {
            return;
        }
        if (SystemClock.uptimeMillis() >= this.K9OlLG.f6rOkeW && this.yzolvGg.compareAndSet(false, true)) {
            this.ETXmI.post(this.LyrUgTu);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009d A[Catch: Exception -> 0x0036, TRY_ENTER, TryCatch #5 {Exception -> 0x0036, blocks: (B:3:0x0005, B:7:0x001b, B:9:0x0028, B:12:0x0030, B:14:0x003f, B:16:0x0050, B:17:0x00b8, B:20:0x0055, B:22:0x0059, B:29:0x009d, B:31:0x00a7, B:32:0x00ad, B:45:0x0080, B:36:0x008d, B:39:0x0094, B:49:0x0087, B:52:0x00c1, B:53:0x00c8, B:55:0x0039, B:35:0x0081, B:27:0x0067), top: B:2:0x0005, inners: #2, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean UgSSdblux() {
        MediaFormat mediaFormat;
        MediaCodec mediaCodec;
        MediaCodec mediaCodec2;
        Object qTFpCLH;
        SystemClock.uptimeMillis();
        try {
            MediaExtractor mediaExtractor = new MediaExtractor();
            mediaExtractor.setDataSource(this.f6rOkeW);
            this.lfEweIeJ = mediaExtractor;
            int trackCount = mediaExtractor.getTrackCount();
            int i = 0;
            while (true) {
                if (i >= trackCount) {
                    mediaFormat = null;
                    break;
                }
                mediaFormat = mediaExtractor.getTrackFormat(i);
                mediaFormat.getClass();
                String string = mediaFormat.getString("mime");
                if (string != null && string.startsWith("video/")) {
                    mediaExtractor.selectTrack(i);
                    this.j8bBm6Bc = i;
                    break;
                }
                i++;
            }
            if (mediaFormat == null) {
                throw new IllegalStateException("Ads_no video track");
            }
            this.wG8XtF = ETXmI(mediaFormat);
            String string2 = mediaFormat.getString("mime");
            string2.getClass();
            if (this.ul9uLJUM) {
                mediaCodec2 = HFMOOd6dn(mediaFormat, string2);
            } else {
                if (this.ezDzCv6) {
                    String str = this.f6rOkeW;
                    FrFCZD.qKXwb9(str, '/', str);
                    try {
                        mediaCodec = MediaCodec.createDecoderByType(string2);
                        mediaCodec.getClass();
                    } catch (Throwable unused) {
                    }
                    try {
                        try {
                            mediaFormat.setInteger("priority", 1);
                            mediaFormat.setInteger("operating-rate", 32767);
                            mediaCodec.configure(mediaFormat, this.whjgU, (MediaCrypto) null, 0);
                            mediaCodec.start();
                        } catch (Throwable th) {
                            qTFpCLH = new DataModel_QTFpCLH(th);
                            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                qTFpCLH = "?";
                            }
                            Objects.toString(qTFpCLH);
                            mediaCodec.release();
                            mediaCodec = null;
                            if (mediaCodec != null) {
                            }
                            this.BeCsUfuE = mediaCodec2;
                            SystemClock.uptimeMillis();
                            ul9uLJUM(mediaCodec2);
                            return true;
                        }
                    } catch (Exception unused2) {
                        qTFpCLH = mediaCodec.getName();
                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                        }
                        Objects.toString(qTFpCLH);
                        mediaCodec.release();
                        mediaCodec = null;
                        if (mediaCodec != null) {
                        }
                        this.BeCsUfuE = mediaCodec2;
                        SystemClock.uptimeMillis();
                        ul9uLJUM(mediaCodec2);
                        return true;
                    } catch (OutOfMemoryError e) {
                        try {
                            mediaCodec.release();
                        } catch (Throwable unused3) {
                        }
                        throw e;
                    }
                    if (mediaCodec != null) {
                        MediaCodec createDecoderByType = MediaCodec.createDecoderByType(string2);
                        this.BeCsUfuE = createDecoderByType;
                        if (this.ezDzCv6) {
                            mediaFormat = mediaExtractor.getTrackFormat(this.j8bBm6Bc);
                        }
                        createDecoderByType.configure(mediaFormat, this.whjgU, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        mediaCodec2 = createDecoderByType;
                    } else {
                        mediaCodec2 = mediaCodec;
                    }
                }
                mediaCodec = null;
                if (mediaCodec != null) {
                }
            }
            this.BeCsUfuE = mediaCodec2;
            SystemClock.uptimeMillis();
            ul9uLJUM(mediaCodec2);
            return true;
        } catch (Exception e2) {
            ezDzCv6(e2, "open");
            try {
                MediaCodec mediaCodec3 = this.BeCsUfuE;
                if (mediaCodec3 != null) {
                    mediaCodec3.release();
                }
            } catch (Throwable unused4) {
            }
            try {
                MediaExtractor mediaExtractor2 = this.lfEweIeJ;
                if (mediaExtractor2 != null) {
                    mediaExtractor2.release();
                }
            } catch (Throwable unused5) {
            }
            this.BeCsUfuE = null;
            this.lfEweIeJ = null;
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ezDzCv6(Exception exc, String str) {
        boolean Ads_z;
        boolean z2 = exc instanceof MediaCodec.CodecException;
        if (z2) {
            MediaCodec.CodecException codecException = (MediaCodec.CodecException) exc;
            if (codecException.isTransient() || codecException.getErrorCode() == 1100 || codecException.getErrorCode() == 1101) {
                Ads_z = true;
                this.efpUr = Ads_z;
                MediaCodec.CodecException codecException2 = !z2 ? (MediaCodec.CodecException) exc : null;
                this.wDcZsq = new UK0x5(str, exc.getClass().getSimpleName(), codecException2 == null ? Integer.valueOf(codecException2.getErrorCode()) : null, codecException2 != null ? codecException2.getDiagnosticInfo() : null, Ads_z);
                this.nccOKIk2y = true;
                String str2 = this.f6rOkeW;
                FrFCZD.qKXwb9(str2, '/', str2);
            }
        }
        Ads_z = false;
        this.efpUr = Ads_z;
        if (!z2) {
        }
        this.wDcZsq = new UK0x5(str, exc.getClass().getSimpleName(), codecException2 == null ? Integer.valueOf(codecException2.getErrorCode()) : null, codecException2 != null ? codecException2.getDiagnosticInfo() : null, Ads_z);
        this.nccOKIk2y = true;
        String str22 = this.f6rOkeW;
        FrFCZD.qKXwb9(str22, '/', str22);
    }

    public final void f6rOkeW() {
        this.qLct9R1Ik.set(null);
        synchronized (this.rGxYDgGQl) {
            this.LjzdkTaiR = true;
            this.rGxYDgGQl.notifyAll();
        }
    }

    public final void l844Z(OutOfMemoryError outOfMemoryError) {
        this.UgSSdblux = -1L;
        this.pCMOplmOO = -1L;
        this.ADIKda = Long.MIN_VALUE;
        this.JDp16 = false;
        this.jFnKp = false;
        pNzm47Cy pnzm47cy = this.K9OlLG;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (pnzm47cy.whjgU != Long.MIN_VALUE && uptimeMillis - pnzm47cy.whjgU >= 10000) {
            pnzm47cy.ezDzCv6 = 0;
        }
        int i = pnzm47cy.ezDzCv6;
        if (i > 8) {
            i = 8;
        }
        long j = 250 << i;
        if (j > 4000) {
            j = 4000;
        }
        int i2 = 1;
        int i3 = pnzm47cy.ezDzCv6 + 1;
        pnzm47cy.ezDzCv6 = i3 <= 8 ? i3 : 8;
        pnzm47cy.whjgU = uptimeMillis;
        pnzm47cy.f6rOkeW = uptimeMillis + j;
        pnzm47cy.ul9uLJUM = true;
        OeH2scV0n oeH2scV0n = this.l844Z;
        if (oeH2scV0n != null) {
            oeH2scV0n.f6rOkeW();
        }
        try {
            WMevd wMevd = R09Vmb.f6rOkeW;
            long uptimeMillis2 = SystemClock.uptimeMillis();
            synchronized (wMevd) {
                if (uptimeMillis2 - wMevd.whjgU >= 3000) {
                    wMevd.whjgU = uptimeMillis2;
                    ((Handler) R09Vmb.whjgU.getValue()).post(R09Vmb.ezDzCv6);
                }
            }
        } catch (OutOfMemoryError unused) {
        }
        try {
            this.ETXmI.removeCallbacks(this.wZgCypW);
            this.ETXmI.postDelayed(this.wZgCypW, j);
        } catch (OutOfMemoryError unused2) {
        }
        try {
            HashSet hashSet = jsGAsd.f6rOkeW;
            try {
                Runtime runtime = Runtime.getRuntime();
                p2R7XI f6rOkeW = p2R7XI.f6rOkeW();
                long freeMemory = (runtime.totalMemory() - runtime.freeMemory()) >> 20;
                WorkMgr_xPpWBp xppwbp = f6rOkeW.f6rOkeW;
                ((oTeQW) ((UI_un0) xppwbp.LyrUgTu).AAWjF6fH).f6rOkeW(new eqYVbwT(i2, xppwbp, "heap_used_mb", Long.toString(freeMemory)));
                long maxMemory = runtime.maxMemory() >> 20;
                WorkMgr_xPpWBp xppwbp2 = f6rOkeW.f6rOkeW;
                ((oTeQW) ((UI_un0) xppwbp2.LyrUgTu).AAWjF6fH).f6rOkeW(new eqYVbwT(i2, xppwbp2, "heap_max_mb", Long.toString(maxMemory)));
                long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize() >> 20;
                WorkMgr_xPpWBp xppwbp3 = f6rOkeW.f6rOkeW;
                ((oTeQW) ((UI_un0) xppwbp3.LyrUgTu).AAWjF6fH).f6rOkeW(new eqYVbwT(i2, xppwbp3, "heap_native_mb", Long.toString(nativeHeapAllocatedSize)));
            } catch (Throwable unused3) {
            }
            jsGAsd.f6rOkeW(outOfMemoryError);
        } catch (Throwable unused4) {
        }
    }

    public final long pCMOplmOO(long j) {
        Long l;
        synchronized (this.AAWjF6fH) {
            l = (Long) this.AAWjF6fH.get(Long.valueOf(j));
        }
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    public final void ul9uLJUM(MediaCodec mediaCodec) {
        Object qTFpCLH;
        Object obj;
        boolean isHardwareAccelerated;
        String str;
        try {
            MediaCodecInfo codecInfo = mediaCodec.getCodecInfo();
            qTFpCLH = codecInfo != null ? codecInfo.getName() : null;
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        String str2 = (String) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
        if (str2 == null) {
            return;
        }
        String str3 = "SOFTWARE";
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                isHardwareAccelerated = mediaCodec.getCodecInfo().isHardwareAccelerated();
                obj = str3;
                if (isHardwareAccelerated) {
                    obj = "hardware";
                }
            } catch (Throwable th2) {
                obj = new DataModel_QTFpCLH(th2);
            }
            boolean Ads_z = obj instanceof DataModel_QTFpCLH;
            Object obj2 = obj;
            if (Ads_z) {
                obj2 = "unknown";
            }
            str = (String) obj2;
        } else {
            str = str3;
            if (!str2.startsWith("c2.android.")) {
                str = str3;
                if (!str2.startsWith("OMX.google.")) {
                    str = "hardware?";
                }
            }
        }
        this.YjE2wtb2 = cJndfciT.VqSO4Lt(str2, " (", str, ")");
        String str4 = this.f6rOkeW;
        FrFCZD.qKXwb9(str4, '/', str4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
    
        if (r8 > r13) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02e7 A[EDGE_INSN: B:249:0x02e7->B:182:0x02e7 BREAK  A[LOOP:0: B:75:0x0156->B:191:0x02e9], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0129 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0146 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d6  */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r3v6, types: [DataModel_QTFpCLH] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void whjgU(mhKpKc mhkpkc) {
        boolean UgSSdblux;
        MediaCodec mediaCodec;
        MediaExtractor mediaExtractor;
        long j;
        boolean Ads_z;
        long j2;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        ?? r2;
        boolean Ads_z4;
        int i2;
        MediaExtractor mediaExtractor2;
        boolean z5;
        long j4;
        long j5;
        long j6;
        int dequeueOutputBuffer;
        MediaCodec mediaCodec2;
        long j7;
        long j8;
        long j9;
        MediaExtractor qTFpCLH;
        MediaExtractor mediaExtractor3;
        Object qTFpCLH2;
        if (this.u7AVZt5 || this.nccOKIk2y) {
            return;
        }
        boolean z6 = true;
        ?? r5 = 0;
        if (this.HyZdy) {
            UgSSdblux = this.BeCsUfuE != null;
        } else {
            this.HyZdy = true;
            try {
                UgSSdblux = UgSSdblux();
            } catch (OutOfMemoryError e) {
                try {
                    MediaCodec mediaCodec3 = this.BeCsUfuE;
                    if (mediaCodec3 != null) {
                        mediaCodec3.release();
                    }
                } catch (Throwable unused) {
                }
                try {
                    MediaExtractor mediaExtractor4 = this.lfEweIeJ;
                    if (mediaExtractor4 != null) {
                        mediaExtractor4.release();
                    }
                } catch (Throwable unused2) {
                }
                this.BeCsUfuE = null;
                this.lfEweIeJ = null;
                this.HyZdy = false;
                throw e;
            }
        }
        if (!UgSSdblux || (mediaCodec = this.BeCsUfuE) == null || (mediaExtractor = this.lfEweIeJ) == null) {
            return;
        }
        long j10 = mhkpkc != null ? mhkpkc.f6rOkeW : this.VqSO4Lt;
        long[] jArr = mhkpkc != null ? mhkpkc.whjgU : null;
        boolean z7 = jArr != null;
        SystemClock.uptimeMillis();
        if (jArr == null && AAWjF6fH(j10)) {
            return;
        }
        if (jArr != null) {
            if (jArr.length == 0) {
                MLInfer_w0AmcI.rGxYDgGQl("Array Net_is empty.");
                return;
            }
            j = jArr[0];
        }
        j = j10;
        boolean z8 = this.UgSSdblux < 0 || j <= this.UgSSdblux;
        try {
            if (z8) {
                Ads_z = z7;
                j2 = j;
                j3 = -1;
            } else {
                j3 = -1;
                long j11 = this.UgSSdblux;
                if (j11 < 0 || j - j11 < 250) {
                    Ads_z = z7;
                    j2 = j;
                } else {
                    if (!this.IexGxNR && this.j8bBm6Bc >= 0) {
                        MediaExtractor mediaExtractor5 = this.Nz1TwXGk;
                        if (mediaExtractor5 == null) {
                            try {
                                qTFpCLH = new MediaExtractor();
                                qTFpCLH.setDataSource(this.f6rOkeW);
                                qTFpCLH.selectTrack(this.j8bBm6Bc);
                            } catch (Throwable th) {
                                qTFpCLH = new DataModel_QTFpCLH(th);
                            }
                            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                qTFpCLH = null;
                            }
                            MediaExtractor mediaExtractor6 = qTFpCLH;
                            if (mediaExtractor6 != null) {
                                this.Nz1TwXGk = mediaExtractor6;
                                mediaExtractor3 = mediaExtractor6;
                            } else {
                                mediaExtractor3 = null;
                            }
                            if (mediaExtractor3 == null) {
                                this.IexGxNR = true;
                            } else {
                                mediaExtractor5 = mediaExtractor3;
                            }
                        }
                        Ads_z = z7;
                        j2 = j;
                        try {
                            mediaExtractor5.seekTo(j2 * 1000, 0);
                            qTFpCLH2 = Long.valueOf(mediaExtractor5.getSampleTime());
                        } catch (Throwable th2) {
                            qTFpCLH2 = new DataModel_QTFpCLH(th2);
                        }
                        if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                            qTFpCLH2 = -1L;
                        }
                        long longValue = ((Number) qTFpCLH2).longValue();
                        if (longValue >= 0) {
                            long j12 = -longValue;
                            long j13 = j12 / 1000;
                            if (j12 % 1000 != 0 && (j12 ^ 1000) < 0) {
                                j13--;
                            }
                            j9 = -j13;
                            if (j9 >= 0 && j9 - j11 >= 250) {
                                z2 = true;
                                if (!z8 || z2) {
                                    Trace.beginSection(z2 ? "kf:skipAhead+flush" : "kf:seek+flush");
                                    mediaExtractor.seekTo(j2 * 1000, 0);
                                    mediaCodec.flush();
                                    Trace.endSection();
                                    this.jFnKp = false;
                                    this.JDp16 = false;
                                }
                                long j14 = (!z8 || z2) ? j3 : this.UgSSdblux;
                                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                z3 = Ads_z;
                                i = 0;
                                r2 = mediaExtractor;
                                while (true) {
                                    if (this.u7AVZt5) {
                                        break;
                                    }
                                    i2 = i + 1;
                                    if (i >= 1000) {
                                        break;
                                    }
                                    try {
                                        if (this.jFnKp) {
                                            mediaExtractor2 = r2;
                                            z5 = z3;
                                            j4 = j14;
                                        } else {
                                            Trace.beginSection("kf:dqIn");
                                            long j15 = j14;
                                            try {
                                                int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(3000L);
                                                if (dequeueInputBuffer >= 0) {
                                                    ByteBuffer inputBuffer = mediaCodec.getInputBuffer(dequeueInputBuffer);
                                                    int readSampleData = inputBuffer != null ? r2.readSampleData(inputBuffer, r5) : -1;
                                                    if (readSampleData < 0) {
                                                        j5 = j10;
                                                        j6 = 3000;
                                                        mediaExtractor2 = r2;
                                                        z5 = z3;
                                                        j4 = j15;
                                                        mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                                        this.jFnKp = z6;
                                                    } else {
                                                        mediaExtractor2 = r2;
                                                        z5 = z3;
                                                        j4 = j15;
                                                        j5 = j10;
                                                        j6 = 3000;
                                                        mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, mediaExtractor2.getSampleTime(), 0);
                                                        mediaExtractor2.advance();
                                                    }
                                                    Trace.beginSection("kf:dqOut");
                                                    dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j6);
                                                    if (dequeueOutputBuffer >= 0) {
                                                        mediaCodec2 = mediaCodec;
                                                        j7 = j5;
                                                        if (dequeueOutputBuffer == -1 && this.jFnKp) {
                                                            break;
                                                        }
                                                        j14 = j4;
                                                        j10 = j7;
                                                        mediaCodec = mediaCodec2;
                                                        i = i2;
                                                        r2 = mediaExtractor2;
                                                        z3 = z5;
                                                        z6 = true;
                                                        r5 = 0;
                                                    } else {
                                                        this.kYyJL6z++;
                                                        long j16 = -bufferInfo.presentationTimeUs;
                                                        long j17 = j16 / 1000;
                                                        if (j16 % 1000 != 0 && (j16 ^ 1000) < 0) {
                                                            j17--;
                                                        }
                                                        long j18 = -j17;
                                                        boolean z9 = (bufferInfo.flags & 4) != 0 ? z6 : r5;
                                                        int i3 = bufferInfo.size;
                                                        boolean z10 = (i3 <= 0 || j18 < j5) ? r5 : z6;
                                                        if (i3 > 0 && 0 <= j4 && j4 < j18) {
                                                            synchronized (this.AAWjF6fH) {
                                                                this.AAWjF6fH.put(Long.valueOf(j18), Long.valueOf(j4));
                                                            }
                                                        }
                                                        boolean z11 = (!z5 || bufferInfo.size <= 0 || jArr == null || Arrays.binarySearch(jArr, (int) r5, jArr.length, j18) < 0) ? r5 : true;
                                                        long j19 = Long.MIN_VALUE;
                                                        if (z11) {
                                                            synchronized (this.rGxYDgGQl) {
                                                                this.O6GpiiET = j18;
                                                                this.v1apS = Long.MIN_VALUE;
                                                            }
                                                        }
                                                        boolean z12 = (z10 || z11) ? true : r5;
                                                        Trace.beginSection(z10 ? "kf:render" : z11 ? "kf:keep" : "kf:drop");
                                                        try {
                                                            mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, z12);
                                                            if (z11) {
                                                                this.pCMOplmOO = j4;
                                                                mediaCodec2 = mediaCodec;
                                                                this.ADIKda = z10 ? j5 : Long.MIN_VALUE;
                                                                this.UgSSdblux = j18;
                                                                this.HFMOOd6dn = true;
                                                                long uptimeMillis = SystemClock.uptimeMillis() + 1000;
                                                                synchronized (this.rGxYDgGQl) {
                                                                    while (this.v1apS != j18) {
                                                                        try {
                                                                            if (!this.u7AVZt5) {
                                                                                try {
                                                                                    if (!this.LjzdkTaiR) {
                                                                                        long uptimeMillis2 = uptimeMillis - SystemClock.uptimeMillis();
                                                                                        if (uptimeMillis2 <= 0) {
                                                                                            this.O6GpiiET = j19;
                                                                                            z5 = false;
                                                                                            break;
                                                                                        } else {
                                                                                            this.rGxYDgGQl.wait(Math.min(uptimeMillis2, 10L));
                                                                                            j19 = Long.MIN_VALUE;
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th3) {
                                                                                    th = th3;
                                                                                    j8 = Long.MIN_VALUE;
                                                                                    this.O6GpiiET = j8;
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                            this.O6GpiiET = j19;
                                                                            z5 = false;
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            j8 = j19;
                                                                        }
                                                                    }
                                                                    this.O6GpiiET = j19;
                                                                }
                                                            } else {
                                                                mediaCodec2 = mediaCodec;
                                                            }
                                                            if (z10) {
                                                                this.pCMOplmOO = j4;
                                                                this.ADIKda = j5;
                                                                this.UgSSdblux = j18;
                                                                Ads_z4 = true;
                                                                break;
                                                            }
                                                            j7 = j5;
                                                            if (bufferInfo.size > 0) {
                                                                if (j3 < 0) {
                                                                    j3 = j18;
                                                                }
                                                                this.UgSSdblux = j18;
                                                                j14 = j18;
                                                            } else {
                                                                j14 = j4;
                                                            }
                                                            if (z9) {
                                                                this.JDp16 = true;
                                                                break;
                                                            }
                                                            j10 = j7;
                                                            mediaCodec = mediaCodec2;
                                                            i = i2;
                                                            r2 = mediaExtractor2;
                                                            z3 = z5;
                                                            z6 = true;
                                                            r5 = 0;
                                                        } finally {
                                                        }
                                                    }
                                                } else {
                                                    mediaExtractor2 = r2;
                                                    z5 = z3;
                                                    j4 = j15;
                                                }
                                            } finally {
                                            }
                                        }
                                        dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j6);
                                        if (dequeueOutputBuffer >= 0) {
                                        }
                                    } finally {
                                    }
                                    j5 = j10;
                                    j6 = 3000;
                                    Trace.beginSection("kf:dqOut");
                                }
                                Ads_z4 = false;
                                if (Ads_z4) {
                                    this.HFMOOd6dn = true;
                                    OeH2scV0n oeH2scV0n = this.rDKpR1;
                                    if (oeH2scV0n != null) {
                                        oeH2scV0n.f6rOkeW();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        j9 = -1;
                        if (j9 >= 0) {
                            z2 = true;
                            if (!z8) {
                            }
                            Trace.beginSection(z2 ? "kf:skipAhead+flush" : "kf:seek+flush");
                            mediaExtractor.seekTo(j2 * 1000, 0);
                            mediaCodec.flush();
                            Trace.endSection();
                            this.jFnKp = false;
                            this.JDp16 = false;
                            if (z8) {
                            }
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            z3 = Ads_z;
                            i = 0;
                            r2 = mediaExtractor;
                            while (true) {
                                if (this.u7AVZt5) {
                                }
                                j10 = j7;
                                mediaCodec = mediaCodec2;
                                i = i2;
                                r2 = mediaExtractor2;
                                z3 = z5;
                                z6 = true;
                                r5 = 0;
                            }
                            Ads_z4 = false;
                            if (Ads_z4) {
                            }
                        }
                    }
                    Ads_z = z7;
                    j2 = j;
                    j9 = -1;
                    if (j9 >= 0) {
                    }
                }
            }
            mediaExtractor.seekTo(j2 * 1000, 0);
            mediaCodec.flush();
            Trace.endSection();
            this.jFnKp = false;
            this.JDp16 = false;
            if (z8) {
            }
            MediaCodec.BufferInfo bufferInfo22 = new MediaCodec.BufferInfo();
            z3 = Ads_z;
            i = 0;
            r2 = mediaExtractor;
            while (true) {
                if (this.u7AVZt5) {
                }
                j10 = j7;
                mediaCodec = mediaCodec2;
                i = i2;
                r2 = mediaExtractor2;
                z3 = z5;
                z6 = true;
                r5 = 0;
            }
            Ads_z4 = false;
            if (Ads_z4) {
            }
        } finally {
        }
        z2 = false;
        if (!z8) {
        }
        Trace.beginSection(z2 ? "kf:skipAhead+flush" : "kf:seek+flush");
    }
}
