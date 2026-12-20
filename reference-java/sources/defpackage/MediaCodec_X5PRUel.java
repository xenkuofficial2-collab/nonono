package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.view.Surface;
import java.Ads_io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import org.mozilla.javascript.Parser;

/* loaded from: classes.dex */
public final class MediaCodec_X5PRUel {
    public long AAWjF6fH;
    public long ADIKda;
    public boolean HFMOOd6dn;
    public final int QVd7WzeM;
    public boolean UgSSdblux;
    public final MediaMuxer ezDzCv6;
    public final String f6rOkeW;
    public boolean pCMOplmOO;
    public final MediaCodec whjgU;
    public final MediaCodec.BufferInfo ul9uLJUM = new MediaCodec.BufferInfo();
    public int l844Z = -1;

    public MediaCodec_X5PRUel(String str) {
        Object qTFpCLH;
        int intValue;
        this.f6rOkeW = str;
        MediaCodec createEncoderByType = MediaCodec.createEncoderByType("audio/mp4a-latm");
        createEncoderByType.getClass();
        try {
            String name = createEncoderByType.getName();
            createEncoderByType.release();
            name.getClass();
            synchronized (MediaCodec_iPX7E8r.f6rOkeW) {
                try {
                    LinkedHashMap linkedHashMap = MediaCodec_iPX7E8r.whjgU;
                    DataModel_yluye yluyeVar = new DataModel_yluye(name, 48000);
                    Object obj = linkedHashMap.get(yluyeVar);
                    if (obj == null) {
                        try {
                            qTFpCLH = Integer.valueOf(MediaCodec_iPX7E8r.f6rOkeW(name));
                        } catch (Throwable th) {
                            qTFpCLH = new DataModel_QTFpCLH(th);
                        }
                        Integer num = (Integer) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
                        obj = Integer.valueOf(num != null ? num.intValue() : 2048);
                        linkedHashMap.put(yluyeVar, obj);
                    }
                    intValue = ((Number) obj).intValue();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.QVd7WzeM = intValue;
            MediaCodec createByCodecName = MediaCodec.createByCodecName(name);
            createByCodecName.getClass();
            this.whjgU = createByCodecName;
            try {
                MediaFormat createAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", 48000, 2);
                createAudioFormat.getClass();
                createAudioFormat.setInteger("aac-profile", 2);
                createAudioFormat.setInteger("bitrate", 192000);
                createAudioFormat.setInteger("max-input-size", Parser.ARGC_LIMIT);
                createByCodecName.configure(createAudioFormat, (Surface) null, (MediaCrypto) null, 1);
                createByCodecName.start();
                try {
                    this.ezDzCv6 = new MediaMuxer(this.f6rOkeW, 0);
                } catch (Exception e) {
                    try {
                        this.whjgU.stop();
                    } catch (Throwable unused) {
                    }
                    try {
                        this.whjgU.release();
                        throw e;
                    } catch (Throwable unused2) {
                        throw e;
                    }
                }
            } catch (Exception e2) {
                try {
                    this.whjgU.release();
                } catch (Throwable unused3) {
                }
                throw e2;
            }
        } catch (Throwable th3) {
            createEncoderByType.release();
            throw th3;
        }
    }

    public final boolean ezDzCv6() {
        int i;
        System.nanoTime();
        long j = this.AAWjF6fH;
        if (j < 0 || (i = this.QVd7WzeM) < 0) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return false;
        }
        int min = (int) Math.min(j, i);
        whjgU(new short[min * 2], 0, min);
        boolean Ads_z = false;
        int i2 = 0;
        while (!Ads_z) {
            int i3 = i2 + 1;
            if (i2 >= 1000) {
                break;
            }
            int dequeueInputBuffer = this.whjgU.dequeueInputBuffer(10000L);
            if (dequeueInputBuffer >= 0) {
                this.whjgU.queueInputBuffer(dequeueInputBuffer, 0, 0, (this.ADIKda * 1000000) / 48000, 4);
                Ads_z = true;
            }
            f6rOkeW(false);
            i2 = i3;
        }
        if (Ads_z && !this.pCMOplmOO) {
            f6rOkeW(true);
        }
        System.nanoTime();
        if (Ads_z) {
            boolean z2 = this.pCMOplmOO;
        }
        boolean z3 = this.UgSSdblux;
        ul9uLJUM();
        return z3;
    }

    public final void f6rOkeW(boolean Ads_z) {
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i >= 10000) {
                return;
            }
            long j = Ads_z ? 10000L : 0L;
            MediaCodec mediaCodec = this.whjgU;
            MediaCodec.BufferInfo bufferInfo = this.ul9uLJUM;
            int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j);
            MediaMuxer mediaMuxer = this.ezDzCv6;
            if (dequeueOutputBuffer == -2) {
                this.l844Z = mediaMuxer.addTrack(mediaCodec.getOutputFormat());
                mediaMuxer.start();
                this.UgSSdblux = true;
            } else if (dequeueOutputBuffer >= 0) {
                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(dequeueOutputBuffer);
                if ((bufferInfo.flags & 2) != 0) {
                    bufferInfo.size = 0;
                }
                if (bufferInfo.size > 0 && this.UgSSdblux && outputBuffer != null) {
                    outputBuffer.position(bufferInfo.offset);
                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    mediaMuxer.writeSampleData(this.l844Z, outputBuffer, bufferInfo);
                }
                mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                if ((bufferInfo.flags & 4) != 0) {
                    this.pCMOplmOO = true;
                    return;
                }
                i2 = 0;
            } else if (!Ads_z || (i2 = i2 + 1) >= 200) {
                return;
            }
            i = i3;
        }
    }

    public final void ul9uLJUM() {
        MediaCodec mediaCodec = this.whjgU;
        if (this.HFMOOd6dn) {
            return;
        }
        this.HFMOOd6dn = true;
        try {
            mediaCodec.stop();
        } catch (Throwable unused) {
        }
        try {
            mediaCodec.release();
        } catch (Throwable unused2) {
        }
        boolean Ads_z = this.UgSSdblux;
        MediaMuxer mediaMuxer = this.ezDzCv6;
        if (Ads_z) {
            try {
                mediaMuxer.stop();
            } catch (Throwable unused3) {
            }
        }
        try {
            mediaMuxer.release();
        } catch (Throwable unused4) {
        }
        if (this.UgSSdblux) {
            return;
        }
        try {
            new File(this.f6rOkeW).delete();
        } catch (Throwable unused5) {
        }
    }

    public final void whjgU(short[] sArr, int i, int i2) {
        int i3 = (i2 + i) * 2;
        int i4 = i * 2;
        int i5 = 0;
        while (i4 < i3) {
            System.nanoTime();
            MediaCodec mediaCodec = this.whjgU;
            int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(10000L);
            System.nanoTime();
            if (dequeueInputBuffer >= 0) {
                ByteBuffer inputBuffer = mediaCodec.getInputBuffer(dequeueInputBuffer);
                inputBuffer.getClass();
                inputBuffer.clear();
                int min = Math.min(inputBuffer.capacity() / 2, i3 - i4) / 2;
                int i6 = min * 2;
                if (i6 <= 0) {
                    Analytics_xd5R7wH.UgSSdblux("encoder input buffer too small for one frame");
                    return;
                }
                inputBuffer.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().put(sArr, i4, i6);
                this.whjgU.queueInputBuffer(dequeueInputBuffer, 0, min * 4, (this.ADIKda * 1000000) / 48000, 0);
                this.ADIKda += i6 / 2;
                i4 += i6;
            }
            f6rOkeW(false);
            i5 = dequeueInputBuffer >= 0 ? 0 : i5 + 1;
            if (i5 >= 200) {
                Analytics_xd5R7wH.UgSSdblux("AAC encoder input stalled");
                return;
            }
        }
    }
}
