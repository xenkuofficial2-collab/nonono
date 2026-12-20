package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import java.Ads_io.BufferedInputStream;
import java.Ads_io.BufferedOutputStream;
import java.Ads_io.DataInputStream;
import java.Ads_io.DataOutputStream;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.mozilla.javascript.Parser;

/* loaded from: classes.dex */
public final class MediaCodec_mr6Lo5i {
    public static volatile File ADIKda;
    public static final MediaCodec_mr6Lo5i f6rOkeW = new MediaCodec_mr6Lo5i();
    public static final long[] whjgU = {1000, 3000, 8000};
    public static final vqhVF1g ezDzCv6 = new vqhVF1g(new float[0], new float[0], 0, true);
    public static final ConcurrentHashMap ul9uLJUM = new ConcurrentHashMap();
    public static final ConcurrentHashMap.KeySetView l844Z = ConcurrentHashMap.newKeySet();
    public static final ConcurrentHashMap UgSSdblux = new ConcurrentHashMap();
    public static final ScheduledExecutorService HFMOOd6dn = Executors.newSingleThreadScheduledExecutor(new sQ0XsBTfx(2));
    public static final xTCUf4aI pCMOplmOO = new xTCUf4aI(new ADtrlR9(13));

    public static void AAWjF6fH(String str, vqhVF1g vqhvf1g) {
        File l844Z2 = l844Z(str);
        if (l844Z2 == null) {
            return;
        }
        File parentFile = l844Z2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = new File(v9PYFr2V.AAWjF6fH(l844Z2.getPath(), ".tmp"));
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
        try {
            UgSSdblux(vqhvf1g, bufferedOutputStream);
            bufferedOutputStream.close();
            if (file.renameTo(l844Z2)) {
                return;
            }
            file.delete();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                EffectDef_ts0.DeqBrqJkz(bufferedOutputStream, th);
                throw th2;
            }
        }
    }

    public static void ADIKda(String str, vqhVF1g vqhvf1g) {
        List ChGta;
        List list = (List) (vqhvf1g.ul9uLJUM ? UgSSdblux.remove(str) : UgSSdblux.get(str));
        if (list == null) {
            return;
        }
        synchronized (list) {
            ChGta = BVWVeKmIb.ChGta(list);
        }
        if (ChGta.isEmpty()) {
            return;
        }
        ((Handler) pCMOplmOO.getValue()).post(new Graphics_gSRIzyH7(ChGta, 1, vqhvf1g));
    }

    public static Integer HFMOOd6dn(MediaFormat mediaFormat, String str) {
        Object qTFpCLH;
        try {
            qTFpCLH = Integer.valueOf(mediaFormat.getInteger(str));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        Integer num = (Integer) qTFpCLH;
        if (num == null || num.intValue() <= 0) {
            return null;
        }
        return num;
    }

    public static void QVd7WzeM(File file) {
        File[] listFiles = file.listFiles(new VfysDNL(0));
        if (listFiles == null) {
            return;
        }
        long j = 0;
        for (File file2 : listFiles) {
            j += file2.length();
        }
        if (j <= 25165824) {
            return;
        }
        for (File file3 : vgE25n5N.vw9q9qHLp(listFiles, new Z7Ehm3(8))) {
            if (j <= 25165824) {
                return;
            }
            j -= file3.length();
            file3.delete();
        }
    }

    public static void UgSSdblux(vqhVF1g vqhvf1g, BufferedOutputStream bufferedOutputStream) {
        DataOutputStream dataOutputStream = new DataOutputStream(bufferedOutputStream);
        dataOutputStream.writeInt(1262901062);
        dataOutputStream.writeInt(2);
        dataOutputStream.writeLong(vqhvf1g.ezDzCv6);
        float[] fArr = vqhvf1g.f6rOkeW;
        dataOutputStream.writeInt(fArr.length);
        for (float f : fArr) {
            dataOutputStream.writeShort((int) ((EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 1.0f) * 65535.0f) + 0.5f));
        }
        for (float f2 : vqhvf1g.whjgU) {
            dataOutputStream.writeShort((int) ((EffectDef_p54LN8d.j8bBm6Bc(f2, TimelineKeyframeEngine.ezDzCv6, 1.0f) * 65535.0f) + 0.5f));
        }
        dataOutputStream.flush();
    }

    public static final void ezDzCv6(DataModel_xFIPftT xfipftt, DataModel_xFIPftT xfipftt2, GLRender_qv0 qv0Var, DataModel_fWKegs fwkegs, kBLQA7O kblqa7o, ShortBuffer shortBuffer, long j) {
        int i;
        long j2;
        float f;
        int remaining = shortBuffer.remaining();
        long j3 = xfipftt.ADIKda;
        int i2 = 0;
        long j4 = 0;
        while (i2 < remaining) {
            int i3 = 0;
            float f2 = TimelineKeyframeEngine.ezDzCv6;
            float f3 = TimelineKeyframeEngine.ezDzCv6;
            while (i3 < xfipftt2.ADIKda && i2 < remaining) {
                float f4 = shortBuffer.get(i2) / 32768.0f;
                float abs = Math.abs(f4);
                if (abs > f2) {
                    f2 = abs;
                }
                f3 += f4 * f4;
                i2++;
                i3++;
            }
            long j5 = ((1000000 * j4) / j3) + j;
            float f5 = f3 / i3;
            EGmKs eGmKs = (EGmKs) qv0Var.ADIKda;
            if (j5 < 0) {
                j5 = 0;
            }
            int i4 = (int) (j5 / eGmKs.f6rOkeW);
            while (i4 >= 32768) {
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    i = eGmKs.whjgU;
                    if (i5 < i) {
                        int i7 = i5 + 1;
                        boolean Ads_z = i7 < i;
                        int Ads_i8 = remaining;
                        float[] fArr = (float[]) eGmKs.ezDzCv6;
                        float f6 = fArr[i5];
                        if (Ads_z) {
                            long j6 = j3;
                            f = fArr[i7];
                            j2 = j6;
                        } else {
                            j2 = j3;
                            f = TimelineKeyframeEngine.ezDzCv6;
                        }
                        fArr[i6] = Math.max(f6, f);
                        float[] fArr2 = (float[]) eGmKs.ul9uLJUM;
                        fArr2[i6] = fArr2[i5] + (Ads_z ? fArr2[i7] : TimelineKeyframeEngine.ezDzCv6);
                        int[] iArr = (int[]) eGmKs.l844Z;
                        iArr[i6] = iArr[i5] + (Ads_z ? iArr[i7] : 0);
                        i6++;
                        i5 += 2;
                        remaining = Ads_i8;
                        j3 = j2;
                    }
                }
                int UI_i9 = remaining;
                float[] fArr3 = (float[]) eGmKs.ezDzCv6;
                fArr3.getClass();
                Arrays.fill(fArr3, i6, i, TimelineKeyframeEngine.ezDzCv6);
                float[] fArr4 = (float[]) eGmKs.ul9uLJUM;
                int i10 = eGmKs.whjgU;
                fArr4.getClass();
                Arrays.fill(fArr4, i6, i10, TimelineKeyframeEngine.ezDzCv6);
                int[] iArr2 = (int[]) eGmKs.l844Z;
                int i11 = eGmKs.whjgU;
                iArr2.getClass();
                Arrays.fill(iArr2, i6, i11, 0);
                eGmKs.whjgU = i6;
                long j7 = eGmKs.f6rOkeW * 2;
                eGmKs.f6rOkeW = j7;
                i4 = (int) (j5 / j7);
                remaining = UI_i9;
                j3 = j3;
            }
            int i12 = remaining;
            long j8 = j3;
            float[] fArr5 = (float[]) eGmKs.ezDzCv6;
            if (i4 >= fArr5.length) {
                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(fArr5.length * 2, i4 + 1, 32768);
                eGmKs.ezDzCv6 = Arrays.copyOf((float[]) eGmKs.ezDzCv6, Nz1TwXGk);
                eGmKs.ul9uLJUM = Arrays.copyOf((float[]) eGmKs.ul9uLJUM, Nz1TwXGk);
                eGmKs.l844Z = Arrays.copyOf((int[]) eGmKs.l844Z, Nz1TwXGk);
            }
            float[] fArr6 = (float[]) eGmKs.ezDzCv6;
            if (f2 > fArr6[i4]) {
                fArr6[i4] = f2;
            }
            float[] fArr7 = (float[]) eGmKs.ul9uLJUM;
            fArr7[i4] = fArr7[i4] + f5;
            int[] iArr3 = (int[]) eGmKs.l844Z;
            iArr3[i4] = iArr3[i4] + 1;
            if (i4 >= eGmKs.whjgU) {
                eGmKs.whjgU = i4 + 1;
            }
            j4++;
            remaining = i12;
            j3 = j8;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (uptimeMillis - fwkegs.ADIKda < 250) {
            return;
        }
        fwkegs.ADIKda = uptimeMillis;
        kblqa7o.invoke(qv0Var.ETXmI(false));
    }

    public static File l844Z(String str) {
        File file = ADIKda;
        if (file == null) {
            return null;
        }
        File file2 = new File(str);
        if (!file2.isFile()) {
            return null;
        }
        String str2 = str + "|" + file2.length() + "|" + file2.lastModified();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        byte[] bytes = str2.getBytes(ePEtAg9.f6rOkeW);
        bytes.getClass();
        byte[] digest = messageDigest.digest(bytes);
        digest.getClass();
        return new File(file, vgE25n5N.qKXwb9(digest, "", new aCfaIW(26), 30).concat(".wf"));
    }

    public static float pCMOplmOO(float[] fArr, long j, long j2, long j3) {
        fArr.getClass();
        int length = fArr.length;
        float f = TimelineKeyframeEngine.ezDzCv6;
        if (length != 0 && j > 0) {
            int i = length - 1;
            long min = Math.min(j2, j3);
            long max = Math.max(j2, j3);
            double d = j;
            double d2 = length;
            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) ((min / d) * d2), 0, i);
            if (max > min) {
                max--;
            }
            int max2 = Math.max(Nz1TwXGk, EffectDef_p54LN8d.Nz1TwXGk((int) ((max / d) * d2), 0, i));
            if (Nz1TwXGk <= max2) {
                while (true) {
                    float f2 = fArr[Nz1TwXGk];
                    if (f2 > f) {
                        f = f2;
                    }
                    if (Nz1TwXGk == max2) {
                        break;
                    }
                    Nz1TwXGk++;
                }
            }
        }
        return f;
    }

    public static final void ul9uLJUM(DataModel_TXEfk3 tXEfk3, MediaCodec mediaCodec, DataModel_xFIPftT xfipftt, DataModel_xFIPftT xfipftt2) {
        Object qTFpCLH;
        try {
            qTFpCLH = mediaCodec.getOutputFormat();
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
        Integer HFMOOd6dn2 = HFMOOd6dn(mediaFormat, "sample-rate");
        if (HFMOOd6dn2 != null) {
            xfipftt.ADIKda = HFMOOd6dn2.intValue();
        }
        Integer HFMOOd6dn3 = HFMOOd6dn(mediaFormat, "channel-count");
        if (HFMOOd6dn3 != null) {
            xfipftt2.ADIKda = HFMOOd6dn3.intValue();
        }
        tXEfk3.ADIKda = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0130 A[Catch: all -> 0x0101, TryCatch #0 {all -> 0x0101, blocks: (B:36:0x00ce, B:42:0x00eb, B:44:0x00f4, B:46:0x00fa, B:48:0x0109, B:49:0x0129, B:51:0x0130, B:60:0x013b, B:62:0x013f, B:63:0x0142, B:65:0x0148, B:67:0x014c, B:92:0x0116), top: B:35:0x00ce }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static vqhVF1g whjgU(String str, kBLQA7O kblqa7o) {
        MediaFormat mediaFormat;
        MediaCodec mediaCodec;
        int i;
        long j;
        int i2;
        int dequeueOutputBuffer;
        int i3;
        DataModel_TXEfk3 tXEfk3;
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(str);
        int trackCount = mediaExtractor.getTrackCount();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i5 >= trackCount) {
                mediaFormat = null;
                i5 = -1;
                break;
            }
            mediaFormat = mediaExtractor.getTrackFormat(i5);
            mediaFormat.getClass();
            String string = mediaFormat.getString("mime");
            if (string != null && string.startsWith("audio/")) {
                break;
            }
            i5++;
        }
        if (i5 < 0 || mediaFormat == null) {
            mediaExtractor.release();
            return ezDzCv6;
        }
        mediaExtractor.selectTrack(i5);
        String string2 = mediaFormat.getString("mime");
        string2.getClass();
        DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
        Integer HFMOOd6dn2 = HFMOOd6dn(mediaFormat, "sample-rate");
        xfipftt.ADIKda = HFMOOd6dn2 != null ? HFMOOd6dn2.intValue() : 44100;
        DataModel_xFIPftT xfipftt2 = new DataModel_xFIPftT();
        Integer HFMOOd6dn3 = HFMOOd6dn(mediaFormat, "channel-count");
        int intValue = HFMOOd6dn3 != null ? HFMOOd6dn3.intValue() : 1;
        if (intValue < 1) {
            intValue = 1;
        }
        xfipftt2.ADIKda = intValue;
        GLRender_qv0 qv0Var = new GLRender_qv0(3);
        DataModel_fWKegs fwkegs = new DataModel_fWKegs();
        fwkegs.ADIKda = SystemClock.uptimeMillis();
        if (string2.equals("audio/raw")) {
            ByteBuffer allocate = ByteBuffer.allocate(Parser.ARGC_LIMIT);
            while (true) {
                long sampleTime = mediaExtractor.getSampleTime();
                int readSampleData = mediaExtractor.readSampleData(allocate, 0);
                if (readSampleData < 0 || sampleTime < 0) {
                    break;
                }
                allocate.position(0);
                allocate.limit(readSampleData);
                ShortBuffer asShortBuffer = allocate.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
                asShortBuffer.getClass();
                ezDzCv6(xfipftt, xfipftt2, qv0Var, fwkegs, kblqa7o, asShortBuffer, sampleTime);
                allocate.clear();
                mediaExtractor.advance();
            }
            mediaExtractor.release();
            return qv0Var.ETXmI(true);
        }
        try {
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(string2);
            createDecoderByType.getClass();
            try {
                createDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
                createDecoderByType.start();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                DataModel_TXEfk3 tXEfk32 = new DataModel_TXEfk3();
                boolean Ads_z = false;
                int i6 = 0;
                boolean z2 = false;
                while (!Ads_z && i6 < 2000) {
                    if (z2) {
                        i = i6;
                        j = 5000;
                    } else {
                        i = i6;
                        j = 5000;
                        int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(5000L);
                        if (dequeueInputBuffer >= 0) {
                            ByteBuffer inputBuffer = createDecoderByType.getInputBuffer(dequeueInputBuffer);
                            int readSampleData2 = inputBuffer != null ? mediaExtractor.readSampleData(inputBuffer, i4) : -1;
                            if (readSampleData2 < 0) {
                                createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                z2 = true;
                                i2 = 1;
                            } else {
                                createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData2, mediaExtractor.getSampleTime(), 0);
                                mediaExtractor.advance();
                                i2 = 1;
                            }
                            dequeueOutputBuffer = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                            if (dequeueOutputBuffer != -2) {
                                ul9uLJUM(tXEfk32, createDecoderByType, xfipftt, xfipftt2);
                                i3 = i4;
                                tXEfk3 = tXEfk32;
                                i2 = 1;
                            } else if (dequeueOutputBuffer >= 0) {
                                if (!tXEfk32.ADIKda) {
                                    ul9uLJUM(tXEfk32, createDecoderByType, xfipftt, xfipftt2);
                                }
                                ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(dequeueOutputBuffer);
                                if (outputBuffer == null || bufferInfo.size <= 0) {
                                    tXEfk3 = tXEfk32;
                                    mediaCodec = createDecoderByType;
                                } else {
                                    outputBuffer.position(bufferInfo.offset);
                                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                    ShortBuffer asShortBuffer2 = outputBuffer.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
                                    asShortBuffer2.getClass();
                                    tXEfk3 = tXEfk32;
                                    mediaCodec = createDecoderByType;
                                    try {
                                        ezDzCv6(xfipftt, xfipftt2, qv0Var, fwkegs, kblqa7o, asShortBuffer2, bufferInfo.presentationTimeUs);
                                    } catch (Throwable th) {
                                        th = th;
                                        try {
                                            mediaCodec.stop();
                                        } catch (Throwable unused) {
                                        }
                                        try {
                                            mediaCodec.release();
                                        } catch (Throwable unused2) {
                                        }
                                        mediaExtractor.release();
                                        throw th;
                                    }
                                }
                                i3 = 0;
                                mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                                if ((bufferInfo.flags & 4) != 0) {
                                    Ads_z = true;
                                    i2 = 1;
                                } else {
                                    i2 = 1;
                                }
                                createDecoderByType = mediaCodec;
                                i4 = i3;
                                i6 = i2 != 0 ? i3 : i + 1;
                                tXEfk32 = tXEfk3;
                            } else {
                                i3 = i4;
                                tXEfk3 = tXEfk32;
                            }
                            mediaCodec = createDecoderByType;
                            createDecoderByType = mediaCodec;
                            i4 = i3;
                            i6 = i2 != 0 ? i3 : i + 1;
                            tXEfk32 = tXEfk3;
                        }
                    }
                    i2 = i4;
                    dequeueOutputBuffer = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                    if (dequeueOutputBuffer != -2) {
                    }
                    mediaCodec = createDecoderByType;
                    createDecoderByType = mediaCodec;
                    i4 = i3;
                    i6 = i2 != 0 ? i3 : i + 1;
                    tXEfk32 = tXEfk3;
                }
                MediaCodec mediaCodec2 = createDecoderByType;
                try {
                    mediaCodec2.stop();
                } catch (Throwable unused3) {
                }
                try {
                    mediaCodec2.release();
                } catch (Throwable unused4) {
                }
                mediaExtractor.release();
                return qv0Var.ETXmI(true);
            } catch (Throwable th2) {
                th = th2;
                mediaCodec = createDecoderByType;
            }
        } catch (Exception e) {
            mediaExtractor.release();
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW(int i, String str) {
        Object qTFpCLH;
        vqhVF1g vqhvf1g;
        Object qTFpCLH2;
        vqhVF1g vqhvf1g2;
        BufferedInputStream bufferedInputStream;
        DataInputStream dataInputStream;
        ConcurrentHashMap concurrentHashMap = ul9uLJUM;
        vqhVF1g vqhvf1g3 = (vqhVF1g) concurrentHashMap.get(str);
        ConcurrentHashMap.KeySetView keySetView = l844Z;
        if (vqhvf1g3 != null) {
            concurrentHashMap.put(str, vqhvf1g3);
            keySetView.remove(str);
            ADIKda(str, vqhvf1g3);
            return;
        }
        if (i == 0) {
            File l844Z2 = l844Z(str);
            if (l844Z2 != null) {
                File file = l844Z2.isFile() ? l844Z2 : null;
                if (file != null) {
                    try {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                        try {
                            dataInputStream = new DataInputStream(bufferedInputStream);
                        } finally {
                        }
                    } catch (Throwable th) {
                        qTFpCLH2 = new DataModel_QTFpCLH(th);
                    }
                    if (dataInputStream.readInt() == 1262901062 && dataInputStream.readInt() == 2) {
                        long readLong = dataInputStream.readLong();
                        int readInt = dataInputStream.readInt();
                        if (readInt >= 0 && readInt <= 32768 && readLong >= 0) {
                            float[] fArr = new float[readInt];
                            for (int i2 = 0; i2 < readInt; i2++) {
                                fArr[i2] = dataInputStream.readUnsignedShort() / 65535.0f;
                            }
                            float[] fArr2 = new float[readInt];
                            for (int i3 = 0; i3 < readInt; i3++) {
                                fArr2[i3] = dataInputStream.readUnsignedShort() / 65535.0f;
                            }
                            qTFpCLH2 = new vqhVF1g(fArr, fArr2, readLong, true);
                            bufferedInputStream.close();
                            if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                                qTFpCLH2 = null;
                            }
                            vqhvf1g2 = (vqhVF1g) qTFpCLH2;
                            if (vqhvf1g2 != null) {
                                file.delete();
                            } else {
                                file.setLastModified(System.currentTimeMillis());
                                vqhvf1g = vqhvf1g2;
                                if (vqhvf1g != null) {
                                    concurrentHashMap.put(str, vqhvf1g);
                                    keySetView.remove(str);
                                    ADIKda(str, vqhvf1g);
                                    return;
                                }
                            }
                        }
                    }
                    qTFpCLH2 = null;
                    bufferedInputStream.close();
                    if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                    }
                    vqhvf1g2 = (vqhVF1g) qTFpCLH2;
                    if (vqhvf1g2 != null) {
                    }
                }
            }
            vqhvf1g = null;
            if (vqhvf1g != null) {
            }
        }
        try {
            qTFpCLH = whjgU(str, new kBLQA7O(this, str, 0));
        } catch (Throwable th2) {
            qTFpCLH = new DataModel_QTFpCLH(th2);
        }
        if (!(qTFpCLH instanceof DataModel_QTFpCLH)) {
            vqhVF1g vqhvf1g4 = (vqhVF1g) qTFpCLH;
            concurrentHashMap.put(str, vqhvf1g4);
            keySetView.remove(str);
            ADIKda(str, vqhvf1g4);
            if (vqhvf1g4.f6rOkeW.length != 0) {
                try {
                    AAWjF6fH(str, vqhvf1g4);
                } catch (Throwable unused) {
                }
            }
        }
        if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
            if (i < 3) {
                HFMOOd6dn.schedule(new QBrEF(str, i, 0), whjgU[i], TimeUnit.MILLISECONDS);
            } else {
                keySetView.remove(str);
                UgSSdblux.remove(str);
            }
        }
    }
}
