package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.SystemClock;
import java.Ads_io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MediaCodec_N3R6yINNc {
    public static final Set nxY6Wnl;
    public static final ExecutorService udFZ2CUi;
    public static final ExecutorService vnhhF08tq;
    public volatile boolean AAWjF6fH;
    public volatile boolean ADIKda;
    public volatile boolean BeCsUfuE;
    public final float[] DeqBrqJkz;
    public volatile boolean ETXmI;
    public long HFMOOd6dn;
    public final float[] HyZdy;
    public int IexGxNR;
    public double JDp16;
    public final AtomicLong K9OlLG;
    public boolean LjzdkTaiR;
    public volatile long LyrUgTu;
    public int Nz1TwXGk;
    public final MediaCodec.BufferInfo O6GpiiET;
    public volatile boolean QVd7WzeM;
    public volatile b8UgUGh7 UgSSdblux;
    public final AtomicLong VqSO4Lt;
    public int YjE2wtb2;
    public long efpUr;
    public final Object ezDzCv6;
    public final String f6rOkeW;
    public int j8bBm6Bc;
    public final AtomicReference jFnKp;
    public long kYyJL6z;
    public final PquFic3D l844Z;
    public int lfEweIeJ;
    public final AtomicLong nccOKIk2y;
    public volatile int pCMOplmOO;
    public MediaExtractor qLct9R1Ik;
    public long rDKpR1;
    public String rGxYDgGQl;
    public MediaCodec rj2oTU;
    public long u7AVZt5;
    public volatile mhYgwG ul9uLJUM;
    public int v1apS;
    public boolean wDcZsq;
    public long wG8XtF;
    public long wZgCypW;
    public final OeH2scV0n whjgU;
    public volatile double yzolvGg;

    static {
        Set synchronizedSet = Collections.synchronizedSet(new HashSet());
        synchronizedSet.getClass();
        nxY6Wnl = synchronizedSet;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new sQ0XsBTfx(3));
        newSingleThreadExecutor.getClass();
        vnhhF08tq = newSingleThreadExecutor;
        ExecutorService newSingleThreadExecutor2 = Executors.newSingleThreadExecutor(new sQ0XsBTfx(4));
        newSingleThreadExecutor2.getClass();
        udFZ2CUi = newSingleThreadExecutor2;
    }

    public MediaCodec_N3R6yINNc(String str, GLRender_N2FX9 n2fx9) {
        str.getClass();
        n2fx9.getClass();
        this.f6rOkeW = str;
        this.whjgU = n2fx9;
        this.ezDzCv6 = new Object();
        this.l844Z = new PquFic3D(new GLRender_Bf9bOH(5, this));
        this.HFMOOd6dn = -1L;
        this.yzolvGg = Double.NaN;
        this.LyrUgTu = -1L;
        this.K9OlLG = new AtomicLong();
        this.VqSO4Lt = new AtomicLong();
        this.O6GpiiET = new MediaCodec.BufferInfo();
        this.nccOKIk2y = new AtomicLong();
        this.wG8XtF = -1L;
        this.JDp16 = Double.NaN;
        this.rDKpR1 = -1L;
        this.jFnKp = new AtomicReference(null);
        this.HyZdy = new float[2];
        this.DeqBrqJkz = new float[2];
    }

    public final void AAWjF6fH() {
        Object qTFpCLH;
        Object qTFpCLH2;
        Object qTFpCLH3;
        int i;
        int intValue;
        try {
            MediaCodec mediaCodec = this.rj2oTU;
            qTFpCLH = mediaCodec != null ? mediaCodec.getOutputFormat() : null;
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        MediaFormat mediaFormat = (MediaFormat) qTFpCLH;
        if (mediaFormat == null) {
            return;
        }
        try {
            qTFpCLH2 = Integer.valueOf(mediaFormat.getInteger("sample-rate"));
        } catch (Throwable th2) {
            qTFpCLH2 = new DataModel_QTFpCLH(th2);
        }
        if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
            qTFpCLH2 = null;
        }
        Integer num = (Integer) qTFpCLH2;
        int intValue2 = num != null ? num.intValue() : 0;
        try {
            qTFpCLH3 = Integer.valueOf(mediaFormat.getInteger("channel-count"));
        } catch (Throwable th3) {
            qTFpCLH3 = new DataModel_QTFpCLH(th3);
        }
        Integer num2 = (Integer) (qTFpCLH3 instanceof DataModel_QTFpCLH ? null : qTFpCLH3);
        if (num2 != null && (intValue = num2.intValue()) > 0) {
            this.v1apS = intValue;
        }
        if (intValue2 <= 0) {
            return;
        }
        long j = intValue2;
        this.kYyJL6z = (10 * j) / 1000;
        this.u7AVZt5 = (60 * j) / 1000;
        int i2 = this.pCMOplmOO;
        if (this.ul9uLJUM == null) {
            Runtime runtime = Runtime.getRuntime();
            if (runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory()) >= 67108864 && !((Boolean) this.whjgU.f6rOkeW()).booleanValue()) {
                long max = Math.max(intValue2, 48000) * 13;
                i = (int) (max <= 624000 ? max : 624000L);
            } else {
                long max2 = Math.max(intValue2, 48000) * 4;
                long max3 = Math.max(intValue2, 48000) * 13;
                long j2 = (int) (max3 <= 624000 ? max3 : 624000L);
                if (max2 > j2) {
                    max2 = j2;
                }
                i = (int) max2;
            }
            synchronized (this.ezDzCv6) {
                this.ul9uLJUM = new mhYgwG(i);
            }
        } else if (i2 > 0 && intValue2 != i2) {
            synchronized (this.ezDzCv6) {
                this.l844Z.whjgU();
                mhYgwG mhygwg = this.ul9uLJUM;
                if (mhygwg != null) {
                    mhygwg.ezDzCv6((mhygwg.whjgU * j) / i2);
                }
            }
            long j3 = i2;
            this.efpUr = (this.efpUr * j) / j3;
            long j4 = this.rDKpR1;
            if (j4 > 0) {
                this.rDKpR1 = (j4 * j) / j3;
            }
            this.wG8XtF = -1L;
            this.LyrUgTu = -1L;
            int i3 = this.IexGxNR;
            this.IexGxNR = i3 + 1;
            if (i3 < 3) {
                JAvXTOIr7 jAvXTOIr7 = u0PklcW1.f6rOkeW;
                String str = this.f6rOkeW;
                String qKXwb9 = FrFCZD.qKXwb9(str, '/', str);
                StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("audio rate changed ", " -> ", i2, " on ", intValue2);
                qLct9R1Ik.append(qKXwb9);
                u0PklcW1.f6rOkeW(qLct9R1Ik.toString());
            }
        }
        this.pCMOplmOO = intValue2;
    }

    public final long ADIKda() {
        return this.nccOKIk2y.getAndSet(0L);
    }

    public final long ETXmI() {
        return this.VqSO4Lt.getAndSet(0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean HFMOOd6dn(long j) {
        boolean Ads_z;
        long floor;
        long j2;
        long j3;
        long j4;
        int i;
        int i2;
        long j5;
        long j6;
        boolean z2;
        int ordinal;
        int i3;
        int i4;
        boolean ADIKda;
        if (!this.ETXmI && this.UgSSdblux == null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            long j7 = this.HFMOOd6dn;
            if (j7 < 0 || uptimeMillis - j7 >= 500) {
                this.HFMOOd6dn = uptimeMillis;
                File file = GZJKf1Pc.f6rOkeW;
                b8UgUGh7 ul9uLJUM = GZJKf1Pc.ul9uLJUM(this.f6rOkeW);
                if (ul9uLJUM != null) {
                    this.UgSSdblux = ul9uLJUM;
                    this.AAWjF6fH = false;
                    MediaCodec mediaCodec = this.rj2oTU;
                    MediaExtractor mediaExtractor = this.qLct9R1Ik;
                    this.rj2oTU = null;
                    this.qLct9R1Ik = null;
                    l844Z(mediaExtractor, mediaCodec);
                    DataModel_ghIqyIBc ghiqyibc = (DataModel_ghIqyIBc) this.jFnKp.getAndSet(null);
                    if (ghiqyibc != null) {
                        l844Z((MediaExtractor) ghiqyibc.ADIKda, (MediaCodec) ghiqyibc.AAWjF6fH);
                    }
                    synchronized (this.ezDzCv6) {
                        this.ul9uLJUM = null;
                        this.l844Z.whjgU();
                    }
                    JAvXTOIr7 jAvXTOIr7 = u0PklcW1.f6rOkeW;
                    String str = this.f6rOkeW;
                    u0PklcW1.f6rOkeW("PCM playback ready for ".concat(FrFCZD.qKXwb9(str, '/', str)));
                    return false;
                }
                String str2 = this.f6rOkeW;
                str2.getClass();
                GZJKf1Pc.f6rOkeW(str2, false);
            }
            if (!this.AAWjF6fH && !this.QVd7WzeM && !this.ETXmI) {
                if (this.rj2oTU == null) {
                    DataModel_ghIqyIBc ghiqyibc2 = (DataModel_ghIqyIBc) this.jFnKp.getAndSet(null);
                    if (ghiqyibc2 != null) {
                        this.BeCsUfuE = false;
                        this.qLct9R1Ik = (MediaExtractor) ghiqyibc2.ADIKda;
                        this.rj2oTU = (MediaCodec) ghiqyibc2.AAWjF6fH;
                        this.rGxYDgGQl = (String) ghiqyibc2.QVd7WzeM;
                    } else if (!this.BeCsUfuE) {
                        this.BeCsUfuE = true;
                        vnhhF08tq.execute(new Graphics_lLZOWzJQI(5, this));
                        return false;
                    }
                }
                if (this.pCMOplmOO <= 0) {
                    int i5 = 0;
                    while (this.pCMOplmOO <= 0 && !this.ADIKda && !this.AAWjF6fH) {
                        int i6 = i5 + 1;
                        if (i5 >= 240 || SystemClock.uptimeMillis() >= j) {
                            break;
                        }
                        whjgU();
                        i5 = i6;
                    }
                    if (this.pCMOplmOO <= 0) {
                        if (this.ADIKda) {
                            this.AAWjF6fH = true;
                        }
                        return !this.AAWjF6fH;
                    }
                }
                mhYgwG mhygwg = this.ul9uLJUM;
                if (mhygwg != null) {
                    double d = this.yzolvGg;
                    if (!Double.isNaN(d)) {
                        boolean efpUr = EffectDef_kpF3wsvz.efpUr(this.rGxYDgGQl, "audio/mpeg");
                        if (!efpUr) {
                            boolean z3 = this.wDcZsq;
                            double d2 = this.JDp16;
                            if (z3 && Math.abs(d2) <= Double.MAX_VALUE && Math.abs(d) <= Double.MAX_VALUE && Math.abs(d - d2) <= 500.0d) {
                                Ads_z = true;
                                this.JDp16 = d;
                                if (!efpUr && !Ads_z) {
                                    this.wDcZsq = false;
                                }
                                floor = (long) Math.floor((d * this.pCMOplmOO) / 1000.0d);
                                if (floor >= 0 && (!this.ADIKda || floor < mhygwg.ezDzCv6 || floor < this.efpUr)) {
                                    j2 = floor + 1;
                                    if (!mhygwg.whjgU(j2) || (this.ADIKda && mhygwg.whjgU(floor))) {
                                        j3 = floor;
                                    } else {
                                        long j8 = this.YjE2wtb2 > 0 ? 2305843009213693951L : (long) (this.pCMOplmOO * 0.5d);
                                        if (efpUr) {
                                            j6 = 1;
                                            if (floor < mhygwg.whjgU) {
                                                synchronized (this.ezDzCv6) {
                                                    j5 = j8;
                                                    ADIKda = PquFic3D.ADIKda(this.l844Z, floor, this.HyZdy);
                                                }
                                                if (ADIKda) {
                                                    z2 = true;
                                                    String str3 = this.rGxYDgGQl;
                                                    long j9 = mhygwg.whjgU;
                                                    long j10 = mhygwg.ezDzCv6;
                                                    long j11 = this.efpUr;
                                                    long j12 = this.wG8XtF;
                                                    ordinal = (EffectDef_kpF3wsvz.efpUr(str3, "audio/mpeg") ? (floor < j9 || (!Ads_z && floor > j10 + j5)) ? (j12 < 0 || floor < j11 || floor >= j12) ? V3bMq1.AAWjF6fH : j11 <= 0 ? V3bMq1.ETXmI : V3bMq1.QVd7WzeM : V3bMq1.ADIKda : floor >= j9 ? V3bMq1.ADIKda : (z2 || (j12 >= 0 && floor < j12)) ? V3bMq1.ETXmI : V3bMq1.AAWjF6fH).ordinal();
                                                    if (ordinal != 0) {
                                                        if (ordinal == 1) {
                                                            this.YjE2wtb2 = 0;
                                                            j3 = floor;
                                                            UgSSdblux(j3);
                                                            i3 = 0;
                                                            while (!mhygwg.whjgU(j2) && !this.ADIKda && !this.AAWjF6fH) {
                                                                i4 = i3 + 1;
                                                                if (i3 < 240 || SystemClock.uptimeMillis() >= j) {
                                                                    break;
                                                                }
                                                                whjgU();
                                                                i3 = i4;
                                                            }
                                                            if (!mhygwg.whjgU(j2) || this.ADIKda || this.AAWjF6fH) {
                                                                if (mhygwg.whjgU(j3)) {
                                                                    this.YjE2wtb2 = 0;
                                                                }
                                                            }
                                                            return true;
                                                        }
                                                        if (ordinal == 2) {
                                                            this.YjE2wtb2++;
                                                            long j13 = this.wG8XtF - floor;
                                                            long j14 = j13 < j6 ? j6 : j13;
                                                            long j15 = (this.pCMOplmOO * 50) / 1000;
                                                            long j16 = this.rDKpR1;
                                                            if (j16 < 0) {
                                                                j16 = 0;
                                                            }
                                                            long j17 = j16 + j14 + j15;
                                                            long j18 = (this.pCMOplmOO * 500) / 1000;
                                                            if (j17 > j18) {
                                                                j17 = j18;
                                                            }
                                                            this.rDKpR1 = j17;
                                                            int i7 = this.lfEweIeJ;
                                                            this.lfEweIeJ = i7 + 1;
                                                            if (i7 < 3) {
                                                                JAvXTOIr7 jAvXTOIr72 = u0PklcW1.f6rOkeW;
                                                                String str4 = this.f6rOkeW;
                                                                u0PklcW1.f6rOkeW("seek overshot by " + ((j14 * 1000) / this.pCMOplmOO) + "ms on " + FrFCZD.qKXwb9(str4, '/', str4) + " (guard now " + ((this.rDKpR1 * 1000) / this.pCMOplmOO) + "ms)");
                                                            }
                                                            long max = floor - (Math.max(j14 * 2, (long) (this.pCMOplmOO * 0.1d)) << EffectDef_p54LN8d.Nz1TwXGk(this.YjE2wtb2 - 1, 0, 12));
                                                            if (max < 0) {
                                                                max = 0;
                                                            }
                                                            UgSSdblux(max);
                                                        } else {
                                                            if (ordinal != 3) {
                                                                Analytics_hLre3N.ADIKda();
                                                                return false;
                                                            }
                                                            long j19 = this.wG8XtF;
                                                            if (floor < j19) {
                                                                this.LyrUgTu = j19;
                                                                return false;
                                                            }
                                                        }
                                                    }
                                                    j3 = floor;
                                                    i3 = 0;
                                                    while (!mhygwg.whjgU(j2)) {
                                                        i4 = i3 + 1;
                                                        if (i3 < 240) {
                                                            break;
                                                            break;
                                                        }
                                                        whjgU();
                                                        i3 = i4;
                                                    }
                                                    if (!mhygwg.whjgU(j2)) {
                                                    }
                                                    if (mhygwg.whjgU(j3)) {
                                                    }
                                                }
                                            } else {
                                                j5 = j8;
                                            }
                                        } else {
                                            j5 = j8;
                                            j6 = 1;
                                        }
                                        z2 = false;
                                        String str32 = this.rGxYDgGQl;
                                        long j92 = mhygwg.whjgU;
                                        long j102 = mhygwg.ezDzCv6;
                                        long j112 = this.efpUr;
                                        long j122 = this.wG8XtF;
                                        ordinal = (EffectDef_kpF3wsvz.efpUr(str32, "audio/mpeg") ? (floor < j92 || (!Ads_z && floor > j102 + j5)) ? (j122 < 0 || floor < j112 || floor >= j122) ? V3bMq1.AAWjF6fH : j112 <= 0 ? V3bMq1.ETXmI : V3bMq1.QVd7WzeM : V3bMq1.ADIKda : floor >= j92 ? V3bMq1.ADIKda : (z2 || (j122 >= 0 && floor < j122)) ? V3bMq1.ETXmI : V3bMq1.AAWjF6fH).ordinal();
                                        if (ordinal != 0) {
                                        }
                                        j3 = floor;
                                        i3 = 0;
                                        while (!mhygwg.whjgU(j2)) {
                                        }
                                        if (!mhygwg.whjgU(j2)) {
                                        }
                                        if (mhygwg.whjgU(j3)) {
                                        }
                                    }
                                    this.wDcZsq = false;
                                    long j20 = this.pCMOplmOO;
                                    long min = Math.min(12 * j20, mhygwg.f6rOkeW - (j20 / 2));
                                    j4 = j3 + (min >= 0 ? 0L : min);
                                    i = 0;
                                    while (mhygwg.ezDzCv6 < j4 && !this.ADIKda && !this.AAWjF6fH) {
                                        i2 = i + 1;
                                        if (i < 240 || SystemClock.uptimeMillis() >= j) {
                                            break;
                                        }
                                        whjgU();
                                        i = i2;
                                    }
                                    if (mhygwg.ezDzCv6 >= j4 && !this.ADIKda && !this.AAWjF6fH) {
                                        return true;
                                    }
                                }
                            }
                        }
                        Ads_z = false;
                        this.JDp16 = d;
                        if (!efpUr) {
                            this.wDcZsq = false;
                        }
                        floor = (long) Math.floor((d * this.pCMOplmOO) / 1000.0d);
                        if (floor >= 0) {
                            j2 = floor + 1;
                            if (mhygwg.whjgU(j2)) {
                            }
                            j3 = floor;
                            this.wDcZsq = false;
                            long j202 = this.pCMOplmOO;
                            long min2 = Math.min(12 * j202, mhygwg.f6rOkeW - (j202 / 2));
                            j4 = j3 + (min2 >= 0 ? 0L : min2);
                            i = 0;
                            while (mhygwg.ezDzCv6 < j4) {
                                i2 = i + 1;
                                if (i < 240) {
                                    break;
                                    break;
                                }
                                whjgU();
                                i = i2;
                            }
                            if (mhygwg.ezDzCv6 >= j4) {
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final long QVd7WzeM() {
        return this.K9OlLG.getAndSet(0L);
    }

    public final void UgSSdblux(long j) {
        MediaCodec mediaCodec;
        int i;
        long j2;
        MediaExtractor mediaExtractor = this.qLct9R1Ik;
        if (mediaExtractor == null || (mediaCodec = this.rj2oTU) == null || (i = this.pCMOplmOO) <= 0) {
            return;
        }
        try {
            boolean efpUr = EffectDef_kpF3wsvz.efpUr(this.rGxYDgGQl, "audio/mpeg");
            if (!efpUr && this.rDKpR1 < 0) {
                this.rDKpR1 = (i * 50) / 1000;
            }
            String str = this.rGxYDgGQl;
            long j3 = this.rDKpR1;
            if (EffectDef_kpF3wsvz.efpUr(str, "audio/mpeg")) {
                j2 = 0;
            } else {
                long j4 = j - j3;
                if (j4 < 0) {
                    j4 = 0;
                }
                j2 = (j4 * 1000000) / i;
            }
            mediaExtractor.seekTo(j2, 0);
            mediaCodec.flush();
            this.VqSO4Lt.incrementAndGet();
            this.LjzdkTaiR = false;
            this.ADIKda = false;
            if (efpUr) {
                j = 0;
            }
            this.efpUr = j;
            this.wDcZsq = true;
            this.wG8XtF = -1L;
            synchronized (this.ezDzCv6) {
                mhYgwG mhygwg = this.ul9uLJUM;
                if (mhygwg != null) {
                    mhygwg.ezDzCv6(this.efpUr);
                }
            }
        } catch (Exception unused) {
            this.AAWjF6fH = true;
        }
    }

    public final void ezDzCv6(float[] fArr, VWbw5CGEi vWbw5CGEi, float f, float f2) {
        long j;
        long j2;
        int i;
        if (vWbw5CGEi.ezDzCv6 <= 0) {
            return;
        }
        b8UgUGh7 b8ugugh7 = this.UgSSdblux;
        int i2 = 2;
        if (b8ugugh7 != null) {
            ByteBuffer byteBuffer = b8ugugh7.f6rOkeW;
            long j3 = b8ugugh7.whjgU;
            int i3 = vWbw5CGEi.ezDzCv6;
            int i4 = 0;
            while (i4 < i3) {
                double d = (((i4 * vWbw5CGEi.l844Z) + vWbw5CGEi.ul9uLJUM) * 48000.0d) / 1000.0d;
                if (Math.abs(d) <= Double.MAX_VALUE && d >= 0.0d && d < j3) {
                    long floor = (long) Math.floor(d);
                    long j4 = floor + 1;
                    long j5 = j3 - 1;
                    long j6 = j4 > j5 ? j5 : j4;
                    float f3 = (float) (d - floor);
                    float ezDzCv6 = H6OWkXZ5h.ezDzCv6(i4, i3, f2 - f, f);
                    int i5 = 0;
                    while (i5 < i2) {
                        long j7 = i5 * 2;
                        long j8 = floor;
                        float f4 = byteBuffer.getShort((int) (((floor * 4) + 16) + j7)) / 32768.0f;
                        int u7AVZt5 = x81uH1X.u7AVZt5(vWbw5CGEi.whjgU, i4, 2, i5);
                        fArr[u7AVZt5] = (((((byteBuffer.getShort((int) H6OWkXZ5h.HFMOOd6dn(j6, 4L, 16L, j7)) / 32768.0f) - f4) * f3) + f4) * ezDzCv6) + fArr[u7AVZt5];
                        i5++;
                        j3 = j3;
                        floor = j8;
                        i2 = 2;
                    }
                }
                i4++;
                j3 = j3;
                i2 = 2;
            }
            return;
        }
        double d2 = 0.0d;
        double d3 = (vWbw5CGEi.ezDzCv6 * vWbw5CGEi.l844Z) + vWbw5CGEi.ul9uLJUM;
        int i6 = this.pCMOplmOO;
        if (i6 <= 0) {
            this.yzolvGg = vWbw5CGEi.ul9uLJUM;
            if (this.AAWjF6fH || this.QVd7WzeM) {
                return;
            }
            this.wZgCypW += vWbw5CGEi.ezDzCv6;
            return;
        }
        boolean Ads_z = this.ADIKda;
        synchronized (this.ezDzCv6) {
            try {
                mhYgwG mhygwg = this.ul9uLJUM;
                if (mhygwg != null) {
                    j = mhygwg.ezDzCv6;
                    int i7 = 0;
                    j2 = 0;
                    while (true) {
                        if (i7 >= vWbw5CGEi.ezDzCv6) {
                            i = -1;
                            break;
                        }
                        long j9 = j;
                        double d4 = (((i7 * vWbw5CGEi.l844Z) + vWbw5CGEi.ul9uLJUM) * i6) / 1000.0d;
                        if (!mhygwg.l844Z(d4, this.DeqBrqJkz, Ads_z) && !PquFic3D.ADIKda(this.l844Z, d4, this.DeqBrqJkz)) {
                            d2 = d4;
                            i = i7;
                            j = j9;
                            break;
                        }
                        float ezDzCv62 = H6OWkXZ5h.ezDzCv6(i7, vWbw5CGEi.ezDzCv6, f2 - f, f);
                        int Ads_i8 = (vWbw5CGEi.whjgU + i7) * 2;
                        float f5 = fArr[Ads_i8];
                        float[] fArr2 = this.DeqBrqJkz;
                        fArr[Ads_i8] = (fArr2[0] * ezDzCv62) + f5;
                        int UI_i9 = Ads_i8 + 1;
                        fArr[UI_i9] = (fArr2[1] * ezDzCv62) + fArr[UI_i9];
                        i7++;
                        j = j9;
                    }
                } else {
                    i = 0;
                    j = 0;
                    j2 = 0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i < 0) {
            this.yzolvGg = d3;
            return;
        }
        long floor2 = (long) Math.floor(d2);
        if ((!Ads_z || floor2 < j) && ((this.LyrUgTu < j2 || floor2 >= this.LyrUgTu) && !this.AAWjF6fH && !this.QVd7WzeM)) {
            this.wZgCypW += vWbw5CGEi.ezDzCv6 - i;
        }
        this.yzolvGg = (d2 * 1000.0d) / i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016b A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW(ShortBuffer shortBuffer, long j) {
        int i;
        long j2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        mhYgwG mhygwg = this.ul9uLJUM;
        if (mhygwg == null) {
            return;
        }
        int i7 = this.v1apS;
        if (i7 < 1) {
            i7 = 1;
        }
        int remaining = shortBuffer.remaining() / i7;
        if (remaining <= 0) {
            return;
        }
        long round = Math.round((this.pCMOplmOO * j) / 1000000.0d);
        if (round < 0) {
            long j3 = -round;
            long j4 = remaining;
            if (j3 > j4) {
                j3 = j4;
            }
            int Ads_i8 = (int) j3;
            int UI_i9 = Ads_i8 * i7;
            remaining -= Ads_i8;
            if (remaining <= 0) {
                return;
            }
            i = UI_i9;
            round = 0;
        } else {
            i = 0;
        }
        if (this.wG8XtF < 0) {
            this.wG8XtF = round;
            if (this.wDcZsq) {
                j2 = 1000;
                if (this.efpUr - round > this.pCMOplmOO * 0.5d) {
                    int i10 = this.j8bBm6Bc;
                    this.j8bBm6Bc = i10 + 1;
                    if (i10 < 3) {
                        JAvXTOIr7 jAvXTOIr7 = u0PklcW1.f6rOkeW;
                        long j5 = ((this.efpUr - round) * 1000) / this.pCMOplmOO;
                        String str = this.f6rOkeW;
                        u0PklcW1.f6rOkeW("seek landed " + j5 + "ms early on " + FrFCZD.qKXwb9(str, '/', str) + "; continuing decode");
                    }
                }
                synchronized (this.ezDzCv6) {
                    try {
                        long j6 = mhygwg.whjgU;
                        long j7 = mhygwg.ezDzCv6;
                        long j8 = this.kYyJL6z;
                        if (j7 != j6 && Math.abs(round - j7) <= j8) {
                            round = j7;
                        }
                        long j9 = mhygwg.ezDzCv6;
                        if (j9 == mhygwg.whjgU) {
                            mhygwg.ezDzCv6(round);
                        } else {
                            if (round > j9) {
                                long j10 = round - j9;
                                if (j10 <= this.u7AVZt5) {
                                    while (true) {
                                        long j11 = (-1) + j10;
                                        if (j10 <= 0) {
                                            break;
                                        }
                                        mhygwg.f6rOkeW(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                        j10 = j11;
                                    }
                                    this.nccOKIk2y.incrementAndGet();
                                }
                            }
                            if (round > j9) {
                                this.K9OlLG.incrementAndGet();
                                int i11 = this.Nz1TwXGk;
                                this.Nz1TwXGk = i11 + 1;
                                if (i11 < 3) {
                                    JAvXTOIr7 jAvXTOIr72 = u0PklcW1.f6rOkeW;
                                    String str2 = this.f6rOkeW;
                                    i2 = i7;
                                    i3 = remaining;
                                    i4 = i;
                                    u0PklcW1.f6rOkeW("ring re-anchored on " + FrFCZD.qKXwb9(str2, '/', str2) + ": gap " + (((round - mhygwg.ezDzCv6) * j2) / this.pCMOplmOO) + "ms at " + (j / j2) + "ms (window held " + (((mhygwg.ezDzCv6 - mhygwg.whjgU) * j2) / this.pCMOplmOO) + "ms)");
                                } else {
                                    i2 = i7;
                                    i3 = remaining;
                                    i4 = i;
                                }
                                mhygwg.ezDzCv6(round);
                                int i12 = (int) (mhygwg.ezDzCv6 - round);
                                i5 = i12 >= 0 ? 0 : i12;
                                i6 = i3;
                                if (i5 < i6) {
                                    return;
                                }
                                int i13 = (i5 * i2) + i4;
                                while (i5 < i6) {
                                    short s = shortBuffer.get(i13);
                                    short s2 = i2 >= 2 ? shortBuffer.get(i13 + 1) : s;
                                    this.l844Z.HFMOOd6dn(mhygwg.ezDzCv6, s, s2);
                                    mhygwg.f6rOkeW(s / 32768.0f, s2 / 32768.0f);
                                    i13 += i2;
                                    i5++;
                                }
                                return;
                            }
                        }
                        i2 = i7;
                        i3 = remaining;
                        i4 = i;
                        int i122 = (int) (mhygwg.ezDzCv6 - round);
                        if (i122 >= 0) {
                        }
                        i6 = i3;
                        if (i5 < i6) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        j2 = 1000;
        synchronized (this.ezDzCv6) {
        }
    }

    public final void l844Z(MediaExtractor mediaExtractor, MediaCodec mediaCodec) {
        if (mediaExtractor == null && mediaCodec == null) {
            return;
        }
        udFZ2CUi.execute(new Graphics_gSRIzyH7(this, mediaCodec, mediaExtractor));
    }

    public final void pCMOplmOO() {
        if (this.UgSSdblux != null) {
            return;
        }
        synchronized (this.ezDzCv6) {
            this.ul9uLJUM = null;
            this.l844Z.whjgU();
        }
        this.AAWjF6fH = true;
    }

    public final void ul9uLJUM() {
        this.ETXmI = true;
        MediaCodec mediaCodec = this.rj2oTU;
        MediaExtractor mediaExtractor = this.qLct9R1Ik;
        this.rj2oTU = null;
        this.qLct9R1Ik = null;
        l844Z(mediaExtractor, mediaCodec);
        DataModel_ghIqyIBc ghiqyibc = (DataModel_ghIqyIBc) this.jFnKp.getAndSet(null);
        if (ghiqyibc != null) {
            l844Z((MediaExtractor) ghiqyibc.ADIKda, (MediaCodec) ghiqyibc.AAWjF6fH);
        }
        synchronized (this.ezDzCv6) {
            this.ul9uLJUM = null;
            this.l844Z.whjgU();
        }
        this.UgSSdblux = null;
        this.pCMOplmOO = 0;
        this.v1apS = 0;
        this.LjzdkTaiR = false;
        this.ADIKda = false;
        this.efpUr = 0L;
        this.wG8XtF = -1L;
        this.YjE2wtb2 = 0;
        this.wDcZsq = false;
        this.JDp16 = Double.NaN;
    }

    public final void whjgU() {
        MediaCodec mediaCodec;
        int dequeueInputBuffer;
        MediaExtractor mediaExtractor = this.qLct9R1Ik;
        if (mediaExtractor == null || (mediaCodec = this.rj2oTU) == null) {
            return;
        }
        int i = 0;
        while (!this.LjzdkTaiR) {
            try {
                int i2 = i + 1;
                if (i >= 8 || (dequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L)) < 0) {
                    break;
                }
                if (dequeueInputBuffer >= 0) {
                    ByteBuffer inputBuffer = mediaCodec.getInputBuffer(dequeueInputBuffer);
                    int readSampleData = inputBuffer != null ? mediaExtractor.readSampleData(inputBuffer, 0) : -1;
                    if (readSampleData < 0) {
                        mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                        this.LjzdkTaiR = true;
                    } else {
                        mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, mediaExtractor.getSampleTime(), 0);
                        mediaExtractor.advance();
                    }
                }
                i = i2;
            } catch (Exception unused) {
                this.AAWjF6fH = true;
                return;
            }
        }
        int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(this.O6GpiiET, 2000L);
        if (dequeueOutputBuffer == -2) {
            AAWjF6fH();
            return;
        }
        if (dequeueOutputBuffer < 0) {
            return;
        }
        if (this.pCMOplmOO <= 0) {
            AAWjF6fH();
        }
        ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(dequeueOutputBuffer);
        if (outputBuffer != null && this.O6GpiiET.size > 0 && this.pCMOplmOO > 0) {
            outputBuffer.position(this.O6GpiiET.offset);
            MediaCodec.BufferInfo bufferInfo = this.O6GpiiET;
            outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
            ShortBuffer asShortBuffer = outputBuffer.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
            asShortBuffer.getClass();
            f6rOkeW(asShortBuffer, this.O6GpiiET.presentationTimeUs);
        }
        mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
        if ((this.O6GpiiET.flags & 4) != 0) {
            this.ADIKda = true;
        }
    }

    public final long yzolvGg() {
        long j = this.wZgCypW;
        this.wZgCypW = 0L;
        return j;
    }
}
