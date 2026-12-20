package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.mozilla.javascript.Parser;

/* loaded from: classes.dex */
public final class MediaCodec_iPX7E8r {
    public static final MediaCodec_iPX7E8r f6rOkeW = new MediaCodec_iPX7E8r();
    public static final LinkedHashMap whjgU = new LinkedHashMap();

    /* JADX WARN: Removed duplicated region for block: B:36:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0177 A[LOOP:0: B:5:0x0046->B:39:0x0177, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0170 A[Catch: all -> 0x009e, TryCatch #7 {all -> 0x009e, blocks: (B:3:0x000f, B:8:0x0050, B:10:0x0056, B:12:0x006a, B:14:0x007a, B:18:0x008a, B:22:0x0094, B:26:0x00a1, B:28:0x00a8, B:30:0x00ee, B:32:0x00f5, B:41:0x0183, B:42:0x018a, B:44:0x0170, B:64:0x0162, B:68:0x0166, B:69:0x0169, B:71:0x00c2, B:72:0x00c7, B:73:0x00c8, B:76:0x018b, B:79:0x0364, B:80:0x036b, B:205:0x036c, B:206:0x0371, B:47:0x0116, B:49:0x011c, B:51:0x0120, B:53:0x0126, B:57:0x014d, B:58:0x0154, B:60:0x0157), top: B:2:0x000f, inners: #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int f6rOkeW(String str) {
        long j;
        boolean Ads_z;
        String str2;
        int i;
        int dequeueInputBuffer;
        String str3;
        int i2;
        boolean z2;
        long j2;
        boolean z3;
        int i3;
        int dequeueInputBuffer2;
        String str4 = "pcm-encoding";
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        createByCodecName.getClass();
        int i4 = 2;
        try {
            MediaFormat createAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", 48000, 2);
            createAudioFormat.getClass();
            createAudioFormat.setInteger("aac-profile", 2);
            createAudioFormat.setInteger("bitrate", 192000);
            createAudioFormat.setInteger("max-input-size", Parser.ARGC_LIMIT);
            boolean Ads_z4 = true;
            createByCodecName.configure(createAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            createByCodecName.start();
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            ArrayList arrayList = new ArrayList();
            byte[] bArr = null;
            int i5 = 0;
            boolean z5 = false;
            boolean z6 = false;
            int i6 = 0;
            while (true) {
                long j3 = 0;
                if (z5) {
                    int i7 = i4;
                    boolean z7 = Ads_z4;
                    if (arrayList.isEmpty()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (bArr == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    try {
                        createByCodecName.stop();
                    } catch (Throwable unused) {
                    }
                    createByCodecName.release();
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType("audio/mp4a-latm");
                    createDecoderByType.getClass();
                    try {
                        MediaFormat createAudioFormat2 = MediaFormat.createAudioFormat("audio/mp4a-latm", 48000, i7);
                        createAudioFormat2.getClass();
                        createAudioFormat2.setByteBuffer("csd-0", ByteBuffer.wrap(bArr));
                        createDecoderByType.configure(createAudioFormat2, (Surface) null, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                        long j4 = -1;
                        long j5 = 0;
                        int Ads_i8 = 0;
                        boolean z8 = false;
                        boolean z9 = false;
                        int UI_i9 = 0;
                        int i10 = 0;
                        int i11 = 2;
                        while (!z8) {
                            if (z9 || (dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(j3)) < 0) {
                                j = j3;
                                Ads_z = false;
                            } else {
                                j = j3;
                                ByteBuffer inputBuffer = createDecoderByType.getInputBuffer(dequeueInputBuffer);
                                inputBuffer.getClass();
                                inputBuffer.clear();
                                if (Ads_i8 < arrayList.size()) {
                                    int i12 = Ads_i8 + 1;
                                    try {
                                        BJ6if9D7 bJ6if9D7 = (BJ6if9D7) arrayList.get(Ads_i8);
                                        inputBuffer.put(bJ6if9D7.f6rOkeW);
                                        MediaCodec mediaCodec = createDecoderByType;
                                        try {
                                            mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, bJ6if9D7.f6rOkeW.length, bJ6if9D7.whjgU, 0);
                                            Ads_i8 = i12;
                                            createDecoderByType = mediaCodec;
                                        } catch (Throwable th) {
                                            th = th;
                                            createDecoderByType = mediaCodec;
                                            try {
                                                createDecoderByType.stop();
                                            } catch (Throwable unused2) {
                                            }
                                            createDecoderByType.release();
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                } else {
                                    MediaCodec mediaCodec2 = createDecoderByType;
                                    mediaCodec2.queueInputBuffer(dequeueInputBuffer, 0, 0, ((BJ6if9D7) BVWVeKmIb.Kw4VCW3(arrayList)).whjgU + 21333, 4);
                                    createDecoderByType = mediaCodec2;
                                    z9 = z7;
                                }
                                Ads_z = z7;
                            }
                            int dequeueOutputBuffer = createDecoderByType.dequeueOutputBuffer(bufferInfo2, 10000L);
                            if (dequeueOutputBuffer == -2) {
                                MediaFormat outputFormat = createDecoderByType.getOutputFormat();
                                outputFormat.getClass();
                                if (outputFormat.getInteger("sample-rate") != 48000) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                int integer = outputFormat.getInteger("channel-count");
                                if (integer <= 0) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                if (outputFormat.containsKey(str4) && outputFormat.getInteger(str4) != 2) {
                                    throw new IllegalStateException("Probe needs s16 PCM");
                                }
                                str2 = str4;
                                Ads_z = z7;
                                i = 0;
                                i11 = integer;
                            } else if (dequeueOutputBuffer >= 0) {
                                try {
                                    ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(dequeueOutputBuffer);
                                    if (outputBuffer == null || bufferInfo2.size <= 0) {
                                        str2 = str4;
                                    } else {
                                        outputBuffer.position(bufferInfo2.offset);
                                        outputBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                                        ShortBuffer asShortBuffer = outputBuffer.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
                                        int remaining = asShortBuffer.remaining() / i11;
                                        int i13 = 0;
                                        while (i13 < remaining) {
                                            int i14 = i10;
                                            int i15 = 0;
                                            while (i15 < i11) {
                                                String str5 = str4;
                                                int abs = Math.abs((int) asShortBuffer.get());
                                                if (abs > i14) {
                                                    j4 = j5 + i13;
                                                    i14 = abs;
                                                }
                                                i15++;
                                                str4 = str5;
                                            }
                                            i13++;
                                            i10 = i14;
                                        }
                                        str2 = str4;
                                        j5 += remaining;
                                        if (j5 > 28672) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                    }
                                    z8 = (bufferInfo2.flags & 4) != 0 ? z7 : false;
                                    i = 0;
                                    createDecoderByType.releaseOutputBuffer(dequeueOutputBuffer, false);
                                    Ads_z = z7;
                                } finally {
                                    createDecoderByType.releaseOutputBuffer(dequeueOutputBuffer, false);
                                }
                            } else {
                                str2 = str4;
                                i = 0;
                            }
                            int i16 = Ads_z ? i : UI_i9 + 1;
                            if (i16 >= 200) {
                                throw new IllegalStateException("AAC priming decoder stalled");
                            }
                            UI_i9 = i16;
                            j3 = j;
                            str4 = str2;
                        }
                        long j6 = j3;
                        long j7 = j4 - 4096;
                        if (i10 < 1024 || j6 > j7 || j7 >= 8193) {
                            throw new IllegalStateException("AAC priming click not found");
                        }
                        int i17 = (int) j7;
                        try {
                            createDecoderByType.stop();
                        } catch (Throwable unused3) {
                        }
                        createDecoderByType.release();
                        return i17;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } else {
                    if (z6 || (dequeueInputBuffer2 = createByCodecName.dequeueInputBuffer(0L)) < 0) {
                        str3 = "csd-0";
                        i2 = i4;
                        z2 = Ads_z4;
                        j2 = 10000;
                        i5 = i5;
                        z3 = false;
                    } else {
                        ByteBuffer inputBuffer2 = createByCodecName.getInputBuffer(dequeueInputBuffer2);
                        inputBuffer2.getClass();
                        inputBuffer2.clear();
                        if (i5 < 16384) {
                            z2 = Ads_z4;
                            int min = Math.min(inputBuffer2.capacity() / 4, 16384 - i5);
                            if (min <= 0) {
                                throw new IllegalStateException("Check failed.");
                            }
                            ShortBuffer asShortBuffer2 = inputBuffer2.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
                            int i18 = 0;
                            while (i18 < min) {
                                int i19 = 0;
                                while (i19 < i4) {
                                    asShortBuffer2.put(i5 + i18 == 4096 ? (short) 28000 : (short) 0);
                                    i19++;
                                }
                                i18++;
                            }
                            i2 = i4;
                            str3 = "csd-0";
                            j2 = 10000;
                            createByCodecName.queueInputBuffer(dequeueInputBuffer2, 0, min * 4, (i5 * 1000000) / 48000, 0);
                            i5 += min;
                        } else {
                            int i20 = i5;
                            str3 = "csd-0";
                            i2 = i4;
                            z2 = Ads_z4;
                            j2 = 10000;
                            createByCodecName.queueInputBuffer(dequeueInputBuffer2, 0, 0, (i20 * 1000000) / 48000, 4);
                            i5 = i20;
                            z6 = z2;
                        }
                        z3 = z2;
                    }
                    int dequeueOutputBuffer2 = createByCodecName.dequeueOutputBuffer(bufferInfo, j2);
                    if (dequeueOutputBuffer2 == -2) {
                        ByteBuffer byteBuffer = createByCodecName.getOutputFormat().getByteBuffer(str3);
                        byteBuffer.getClass();
                        ByteBuffer duplicate = byteBuffer.duplicate();
                        byte[] bArr2 = new byte[duplicate.remaining()];
                        duplicate.get(bArr2);
                        bArr = bArr2;
                    } else {
                        if (dequeueOutputBuffer2 >= 0) {
                            try {
                                ByteBuffer outputBuffer2 = createByCodecName.getOutputBuffer(dequeueOutputBuffer2);
                                if (outputBuffer2 != null && bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                                    outputBuffer2.position(bufferInfo.offset);
                                    outputBuffer2.limit(bufferInfo.offset + bufferInfo.size);
                                    byte[] bArr3 = new byte[bufferInfo.size];
                                    outputBuffer2.get(bArr3);
                                    arrayList.add(new BJ6if9D7(bufferInfo.presentationTimeUs, bArr3));
                                    if (arrayList.size() > 256) {
                                        throw new IllegalStateException("Unbounded AAC priming probe");
                                    }
                                }
                                z5 = (bufferInfo.flags & 4) != 0 ? z2 : false;
                                createByCodecName.releaseOutputBuffer(dequeueOutputBuffer2, false);
                            } finally {
                                createByCodecName.releaseOutputBuffer(dequeueOutputBuffer2, false);
                            }
                        }
                        i3 = !z3 ? 0 : i6 + 1;
                        if (i3 < 200) {
                            throw new IllegalStateException("AAC priming encoder stalled");
                        }
                        i4 = i2;
                        i6 = i3;
                        Ads_z4 = z2;
                    }
                    z3 = z2;
                    if (!z3) {
                    }
                    if (i3 < 200) {
                    }
                }
            }
        } finally {
            try {
                createByCodecName.stop();
            } catch (Throwable unused4) {
            }
            createByCodecName.release();
        }
    }
}
