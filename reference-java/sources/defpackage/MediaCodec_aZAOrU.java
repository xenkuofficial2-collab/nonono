package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* loaded from: classes.dex */
public final class MediaCodec_aZAOrU implements w05LRU5 {
    public final MediaExtractor AAWjF6fH;
    public final String ADIKda;
    public final Uu1AN ETXmI;
    public final StringBuilder JDp16;
    public int K9OlLG;
    public long LjzdkTaiR;
    public final boolean LyrUgTu;
    public boolean O6GpiiET;
    public final MediaCodec QVd7WzeM;
    public int YjE2wtb2;
    public long kYyJL6z;
    public int nccOKIk2y;
    public boolean qLct9R1Ik;
    public boolean rGxYDgGQl;
    public boolean rj2oTU;
    public long v1apS;
    public long wDcZsq;
    public int wG8XtF;
    public int wZgCypW;
    public mhYgwG yzolvGg;
    public final MediaCodec.BufferInfo VqSO4Lt = new MediaCodec.BufferInfo();
    public long u7AVZt5 = -1;
    public long efpUr = -1;

    public MediaCodec_aZAOrU(String str, MediaExtractor mediaExtractor, MediaCodec mediaCodec, String str2, Uu1AN uu1AN) {
        this.ADIKda = str;
        this.AAWjF6fH = mediaExtractor;
        this.QVd7WzeM = mediaCodec;
        this.ETXmI = uu1AN;
        this.LyrUgTu = str2.equals("audio/mpeg");
        System.nanoTime();
        this.wDcZsq = -1L;
        this.JDp16 = new StringBuilder();
    }

    public static final boolean f6rOkeW(MediaCodec_aZAOrU azaoru) {
        int i = 0;
        while (true) {
            if (azaoru.wZgCypW <= 0 && !azaoru.rj2oTU && !azaoru.rGxYDgGQl) {
                i = azaoru.ezDzCv6() ? 0 : i + 1;
                if (i >= 200) {
                    azaoru.rGxYDgGQl = true;
                    break;
                }
            } else {
                break;
            }
        }
        return azaoru.wZgCypW > 0 && !azaoru.rGxYDgGQl;
    }

    @Override // defpackage.w05LRU5
    public final boolean ADIKda() {
        return this.rGxYDgGQl && !this.O6GpiiET;
    }

    public final void UgSSdblux() {
        Object qTFpCLH;
        Object qTFpCLH2;
        Object qTFpCLH3;
        int intValue;
        try {
            qTFpCLH = this.QVd7WzeM.getOutputFormat();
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
            this.K9OlLG = intValue;
        }
        if (intValue2 <= 0) {
            return;
        }
        long j = intValue2;
        this.v1apS = (10 * j) / 1000;
        this.LjzdkTaiR = (60 * j) / 1000;
        int i = this.wZgCypW;
        mhYgwG mhygwg = this.yzolvGg;
        if (mhygwg == null) {
            int max = (int) (Math.max(intValue2, 48000) * 2.5d);
            if (max < 1024) {
                max = 1024;
            }
            this.yzolvGg = new mhYgwG(max);
        } else if (i > 0 && intValue2 != i) {
            mhygwg.ezDzCv6((mhygwg.whjgU * j) / i);
            long j2 = i;
            this.kYyJL6z = (this.kYyJL6z * j) / j2;
            long j3 = this.efpUr;
            if (j3 > 0) {
                this.efpUr = (j3 * j) / j2;
            }
            this.u7AVZt5 = -1L;
        }
        this.wZgCypW = intValue2;
    }

    @Override // defpackage.w05LRU5
    public final void close() {
        MediaCodec mediaCodec = this.QVd7WzeM;
        if (this.O6GpiiET) {
            return;
        }
        this.O6GpiiET = true;
        String str = this.ADIKda;
        FrFCZD.qKXwb9(str, '/', str);
        System.nanoTime();
        try {
            mediaCodec.stop();
        } catch (Throwable unused) {
        }
        try {
            mediaCodec.release();
        } catch (Throwable unused2) {
        }
        try {
            this.AAWjF6fH.release();
        } catch (Throwable unused3) {
        }
    }

    public final boolean ezDzCv6() {
        MediaCodec mediaCodec;
        int dequeueInputBuffer;
        MediaCodec.BufferInfo bufferInfo = this.VqSO4Lt;
        this.ETXmI.f6rOkeW();
        boolean Ads_z = false;
        try {
            System.nanoTime();
            boolean z2 = false;
            while (true) {
                try {
                    boolean z3 = this.qLct9R1Ik;
                    mediaCodec = this.QVd7WzeM;
                    if (z3 || (dequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L)) < 0) {
                        break;
                    }
                    try {
                        ByteBuffer inputBuffer = mediaCodec.getInputBuffer(dequeueInputBuffer);
                        MediaExtractor mediaExtractor = this.AAWjF6fH;
                        int readSampleData = inputBuffer != null ? mediaExtractor.readSampleData(inputBuffer, 0) : -1;
                        if (readSampleData < 0) {
                            mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                            this.qLct9R1Ik = true;
                        } else {
                            mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, mediaExtractor.getSampleTime(), 0);
                            mediaExtractor.advance();
                        }
                        z2 = true;
                    } catch (Exception unused) {
                        Ads_z = true;
                        this.rGxYDgGQl = true;
                        return Ads_z;
                    }
                } catch (Exception unused2) {
                    Ads_z = z2;
                }
            }
            System.nanoTime();
            System.nanoTime();
            int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 10000L);
            System.nanoTime();
            if (dequeueOutputBuffer == -2) {
                UgSSdblux();
                return true;
            }
            if (dequeueOutputBuffer < 0) {
                return z2;
            }
            if (this.wZgCypW <= 0) {
                UgSSdblux();
            }
            ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(dequeueOutputBuffer);
            if (outputBuffer != null && bufferInfo.size > 0 && this.wZgCypW > 0) {
                outputBuffer.position(bufferInfo.offset);
                outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                System.nanoTime();
                ShortBuffer asShortBuffer = outputBuffer.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
                asShortBuffer.getClass();
                whjgU(asShortBuffer, bufferInfo.presentationTimeUs);
                System.nanoTime();
            }
            System.nanoTime();
            mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
            System.nanoTime();
            if ((bufferInfo.flags & 4) != 0) {
                this.rj2oTU = true;
            }
            return true;
        } catch (Exception unused3) {
        }
    }

    public final void l844Z(long j) {
        int i = this.wZgCypW;
        if (i <= 0) {
            return;
        }
        try {
            boolean Ads_z = this.LyrUgTu;
            long j2 = 0;
            if (Ads_z) {
                j = 0;
            }
            if (!Ads_z && this.efpUr < 0) {
                this.efpUr = (i * 50) / 1000;
            }
            if (!Ads_z) {
                long j3 = j - this.efpUr;
                if (j3 >= 0) {
                    j2 = j3;
                }
                j2 = (j2 * 1000000) / i;
            }
            this.AAWjF6fH.seekTo(j2, 0);
            this.QVd7WzeM.flush();
            int i2 = this.YjE2wtb2 + 1;
            this.YjE2wtb2 = i2;
            this.qLct9R1Ik = false;
            this.rj2oTU = false;
            this.kYyJL6z = j;
            this.u7AVZt5 = -1L;
            if (i2 <= 4) {
                this.JDp16.append(" " + ((1000 * j) / i) + "ms->");
            }
            mhYgwG mhygwg = this.yzolvGg;
            if (mhygwg != null) {
                mhygwg.ezDzCv6(j);
            }
        } catch (Exception unused) {
            this.rGxYDgGQl = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x024c, code lost:
    
        r29.nccOKIk2y = r18 ? 1 : 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x024e A[EDGE_INSN: B:56:0x024e->B:75:0x024e BREAK  A[LOOP:0: B:33:0x00ab->B:46:0x0107], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0252  */
    @Override // defpackage.w05LRU5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean pCMOplmOO(double d, float[] fArr) {
        int i;
        double d2;
        boolean Ads_z;
        mhYgwG mhygwg;
        aDJS8pYH adjs8pyh;
        int ordinal;
        aDJS8pYH adjs8pyh2;
        int ordinal2;
        if (!this.rGxYDgGQl && !this.O6GpiiET && Math.abs(d) <= Double.MAX_VALUE && d >= 0.0d && (i = this.wZgCypW) > 0) {
            double d3 = (i * d) / 1000.0d;
            long floor = (long) Math.floor(d3);
            long j = 0;
            if (this.wDcZsq < 0) {
                this.wDcZsq = (long) d;
            }
            mhYgwG mhygwg2 = this.yzolvGg;
            if (mhygwg2 != null) {
                if (!this.LyrUgTu) {
                    d2 = d3;
                    Ads_z = false;
                    int i2 = 0;
                    while (true) {
                        int i3 = i2 + 1;
                        if (i2 >= 16) {
                            break;
                        }
                        long j2 = floor + 1;
                        if (!mhygwg2.whjgU(j2) && (!this.rj2oTU || !mhygwg2.whjgU(floor))) {
                            if (this.rGxYDgGQl || (this.rj2oTU && floor >= mhygwg2.ezDzCv6 && floor >= this.kYyJL6z)) {
                                break;
                            }
                            long j3 = (long) (this.wZgCypW * 2.0d);
                            long j4 = mhygwg2.whjgU;
                            long j5 = floor;
                            long j6 = mhygwg2.ezDzCv6;
                            long j7 = this.kYyJL6z;
                            long j8 = this.u7AVZt5;
                            int ordinal3 = ((j5 < j4 || j5 > j6 + j3) ? (j8 < 0 || j5 < j7 || j5 >= j8) ? V3bMq1.AAWjF6fH : j7 <= 0 ? V3bMq1.ETXmI : V3bMq1.QVd7WzeM : V3bMq1.ADIKda).ordinal();
                            if (ordinal3 != 0) {
                                if (ordinal3 == 1) {
                                    this.nccOKIk2y = Ads_z ? 1 : 0;
                                    long j9 = j5 - (j5 < mhygwg2.whjgU ? (long) (this.wZgCypW * 1.5d) : 0L);
                                    if (j9 < 0) {
                                        j9 = 0;
                                    }
                                    l844Z(j9);
                                } else if (ordinal3 == 2) {
                                    this.nccOKIk2y++;
                                    long j10 = this.u7AVZt5 - j5;
                                    if (j10 < 1) {
                                        j10 = 1;
                                    }
                                    long j11 = this.wZgCypW;
                                    long j12 = (50 * j11) / 1000;
                                    long j13 = this.efpUr;
                                    if (j13 < 0) {
                                        j13 = 0;
                                    }
                                    long j14 = j13 + j10 + j12;
                                    long j15 = (500 * j11) / 1000;
                                    if (j14 > j15) {
                                        j14 = j15;
                                    }
                                    this.efpUr = j14;
                                    int i4 = this.wG8XtF;
                                    this.wG8XtF = i4 + 1;
                                    if (i4 < 3) {
                                        long j16 = (j10 * 1000) / j11;
                                        String str = this.ADIKda;
                                        FrFCZD.qKXwb9(str, '/', str);
                                    }
                                    long max = j5 - (Math.max(j10 * 2, (long) (this.wZgCypW * 0.1d)) << EffectDef_p54LN8d.Nz1TwXGk(this.nccOKIk2y - 1, Ads_z ? 1 : 0, 12));
                                    if (max < 0) {
                                        max = 0;
                                    }
                                    l844Z(max);
                                } else if (ordinal3 != 3) {
                                    Analytics_hLre3N.ADIKda();
                                    return Ads_z;
                                }
                            }
                            int i5 = 0;
                            while (!mhygwg2.whjgU(j2) && !this.rj2oTU && !this.rGxYDgGQl) {
                                i5 = ezDzCv6() ? 0 : i5 + 1;
                                if (i5 >= 200) {
                                    this.rGxYDgGQl = true;
                                    break;
                                }
                            }
                            i2 = i3;
                            floor = j5;
                            Ads_z = false;
                        } else {
                            break;
                        }
                    }
                    return Ads_z;
                }
                long j17 = mhygwg2.whjgU;
                d2 = d3;
                long j18 = mhygwg2.ezDzCv6;
                Ads_z = false;
                long j19 = this.u7AVZt5;
                boolean z2 = this.rj2oTU;
                aDJS8pYH adjs8pyh3 = aDJS8pYH.AAWjF6fH;
                aDJS8pYH adjs8pyh4 = aDJS8pYH.QVd7WzeM;
                aDJS8pYH adjs8pyh5 = aDJS8pYH.ADIKda;
                aDJS8pYH adjs8pyh6 = aDJS8pYH.ETXmI;
                if (floor >= 0) {
                    if ((floor >= j17 && floor + 1 < j18) || (z2 && floor >= j17 && floor < j18)) {
                        adjs8pyh = adjs8pyh5;
                    } else if (j19 < 0 || floor >= j19) {
                        if (floor < j17) {
                            adjs8pyh = adjs8pyh4;
                        } else if (!z2) {
                            adjs8pyh = adjs8pyh3;
                        }
                    }
                    ordinal = adjs8pyh.ordinal();
                    if (ordinal != 0) {
                        if (ordinal != 1) {
                            if (ordinal != 2) {
                                if (ordinal != 3) {
                                    Analytics_hLre3N.ADIKda();
                                    return false;
                                }
                                return Ads_z;
                            }
                            l844Z(0L);
                        }
                        int i6 = 0;
                        while (true) {
                            if (this.rGxYDgGQl) {
                                break;
                            }
                            long j20 = mhygwg2.whjgU;
                            long DataModel_j21 = mhygwg2.ezDzCv6;
                            long j22 = this.u7AVZt5;
                            long j23 = j;
                            boolean z3 = this.rj2oTU;
                            if (floor >= 0) {
                                if ((floor >= j20 && floor + 1 < DataModel_j21) || (z3 && floor >= j20 && floor < DataModel_j21)) {
                                    adjs8pyh2 = adjs8pyh5;
                                } else if (j22 < j23 || floor >= j22) {
                                    if (floor < j20) {
                                        adjs8pyh2 = adjs8pyh4;
                                    } else if (!z3) {
                                        adjs8pyh2 = adjs8pyh3;
                                    }
                                }
                                ordinal2 = adjs8pyh2.ordinal();
                                if (ordinal2 != 0) {
                                    break;
                                }
                                if (ordinal2 == 1) {
                                    i6 = ezDzCv6() ? 0 : i6 + 1;
                                    if (i6 >= 200) {
                                        this.rGxYDgGQl = true;
                                        return false;
                                    }
                                    j = j23;
                                } else if (ordinal2 != 2 && ordinal2 != 3) {
                                    Analytics_hLre3N.ADIKda();
                                    return false;
                                }
                            }
                            adjs8pyh2 = adjs8pyh6;
                            ordinal2 = adjs8pyh2.ordinal();
                            if (ordinal2 != 0) {
                            }
                        }
                        return Ads_z;
                    }
                    mhygwg = this.yzolvGg;
                    if (mhygwg != null) {
                        return mhygwg.l844Z(d2, fArr, this.rj2oTU);
                    }
                }
                adjs8pyh = adjs8pyh6;
                ordinal = adjs8pyh.ordinal();
                if (ordinal != 0) {
                }
                mhygwg = this.yzolvGg;
                if (mhygwg != null) {
                }
            }
        }
        return false;
    }

    @Override // defpackage.w05LRU5
    public final boolean ul9uLJUM() {
        return !this.O6GpiiET;
    }

    public final void whjgU(ShortBuffer shortBuffer, long j) {
        int i;
        int i2;
        mhYgwG mhygwg = this.yzolvGg;
        if (mhygwg == null) {
            return;
        }
        int i3 = this.K9OlLG;
        if (i3 < 1) {
            i3 = 1;
        }
        int remaining = shortBuffer.remaining() / i3;
        if (remaining <= 0) {
            return;
        }
        long round = Math.round((this.wZgCypW * j) / 1000000.0d);
        if (round < 0) {
            long j2 = -round;
            long j3 = remaining;
            if (j2 > j3) {
                j2 = j3;
            }
            int i4 = (int) j2;
            int i5 = i4 * i3;
            remaining -= i4;
            if (remaining <= 0) {
                return;
            }
            i = i5;
            round = 0;
        } else {
            i = 0;
        }
        if (this.u7AVZt5 < 0) {
            this.u7AVZt5 = round;
            int i6 = this.YjE2wtb2;
            if (1 <= i6 && i6 < 5 && (i2 = this.wZgCypW) > 0) {
                this.JDp16.append(((1000 * round) / i2) + "ms");
            }
        }
        long j4 = mhygwg.whjgU;
        long j5 = mhygwg.ezDzCv6;
        long j6 = this.v1apS;
        if (j5 != j4 && Math.abs(round - j5) <= j6) {
            round = j5;
        }
        long j7 = mhygwg.ezDzCv6;
        if (j7 == mhygwg.whjgU) {
            mhygwg.ezDzCv6(round);
        } else {
            if (round > j7) {
                long j8 = round - j7;
                if (j8 <= this.LjzdkTaiR) {
                    while (true) {
                        long j9 = (-1) + j8;
                        if (j8 <= 0) {
                            break;
                        }
                        mhygwg.f6rOkeW(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                        j8 = j9;
                    }
                }
            }
            if (round > j7) {
                mhygwg.ezDzCv6(round);
            }
        }
        int i7 = (int) (mhygwg.ezDzCv6 - round);
        int Ads_i8 = i7 >= 0 ? i7 : 0;
        if (Ads_i8 >= remaining) {
            return;
        }
        int UI_i9 = (Ads_i8 * i3) + i;
        while (Ads_i8 < remaining) {
            float f = shortBuffer.get(UI_i9) / 32768.0f;
            mhygwg.f6rOkeW(f, i3 >= 2 ? shortBuffer.get(UI_i9 + 1) / 32768.0f : f);
            UI_i9 += i3;
            Ads_i8++;
        }
    }
}
