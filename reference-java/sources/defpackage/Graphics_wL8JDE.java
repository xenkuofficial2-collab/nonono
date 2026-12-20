package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class Graphics_wL8JDE {
    public volatile boolean AAWjF6fH;
    public volatile boolean ADIKda;
    public MediaExtractor ETXmI;
    public final AtomicBoolean HFMOOd6dn;
    public boolean K9OlLG;
    public int LyrUgTu;
    public bsFyxJ QVd7WzeM;
    public final Handler UgSSdblux;
    public volatile Bitmap ezDzCv6;
    public final String f6rOkeW;
    public final HandlerThread l844Z;
    public volatile long pCMOplmOO;
    public volatile long ul9uLJUM;
    public boolean wZgCypW;
    public volatile int whjgU;
    public MediaCodec yzolvGg;

    public Graphics_wL8JDE(String str, int i) {
        str.getClass();
        this.f6rOkeW = str;
        this.whjgU = i;
        this.ul9uLJUM = -1L;
        HandlerThread handlerThread = new HandlerThread(lwH0w.pCMOplmOO(str.hashCode(), "VideoDecoder-"));
        handlerThread.start();
        this.l844Z = handlerThread;
        this.UgSSdblux = new Handler(handlerThread.getLooper());
        this.HFMOOd6dn = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02fb A[ADDED_TO_REGION, EDGE_INSN: B:86:0x02fb->B:77:0x02fb BREAK  A[LOOP:0: B:36:0x00d0->B:85:0x02dc], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW() {
        MediaFormat mediaFormat;
        MediaExtractor mediaExtractor;
        bsFyxJ bsfyxj;
        long j;
        MediaCodec.BufferInfo bufferInfo;
        int i;
        long j2;
        MediaExtractor mediaExtractor2;
        MediaCodec.BufferInfo bufferInfo2;
        boolean Ads_z;
        int i2;
        long j3;
        Object qTFpCLH;
        Bitmap bitmap;
        int i3;
        int i4;
        int i5;
        Image.Plane plane;
        Image.Plane plane2;
        Image.Plane plane3;
        ByteBuffer buffer;
        ByteBuffer buffer2;
        bsFyxJ bsfyxj2;
        if (this.ADIKda || this.AAWjF6fH) {
            return;
        }
        boolean z2 = true;
        int i6 = 0;
        if (!this.K9OlLG) {
            this.K9OlLG = true;
            try {
                MediaExtractor mediaExtractor3 = new MediaExtractor();
                mediaExtractor3.setDataSource(this.f6rOkeW);
                this.ETXmI = mediaExtractor3;
                int trackCount = mediaExtractor3.getTrackCount();
                int i7 = 0;
                while (true) {
                    if (i7 >= trackCount) {
                        mediaFormat = null;
                        break;
                    }
                    mediaFormat = mediaExtractor3.getTrackFormat(i7);
                    mediaFormat.getClass();
                    String string = mediaFormat.getString("mime");
                    if (string != null && string.startsWith("video/")) {
                        mediaExtractor3.selectTrack(i7);
                        break;
                    }
                    i7++;
                }
                if (mediaFormat == null) {
                    return;
                }
                this.LyrUgTu = mediaFormat.containsKey("rotation-degrees") ? mediaFormat.getInteger("rotation-degrees") : 0;
                mediaFormat.setInteger("color-format", 2135033992);
                String string2 = mediaFormat.getString("mime");
                string2.getClass();
                MediaCodec createDecoderByType = MediaCodec.createDecoderByType(string2);
                createDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
                createDecoderByType.start();
                this.yzolvGg = createDecoderByType;
            } catch (Exception unused) {
                this.AAWjF6fH = true;
                return;
            }
        } else if (this.yzolvGg == null) {
            return;
        }
        MediaCodec mediaCodec = this.yzolvGg;
        if (mediaCodec == null || (mediaExtractor = this.ETXmI) == null) {
            return;
        }
        long j4 = this.pCMOplmOO;
        boolean z3 = this.ul9uLJUM < 0 || j4 < this.ul9uLJUM - 200;
        boolean Ads_z4 = j4 > this.ul9uLJUM;
        if (!z3 && !Ads_z4) {
            if (this.ezDzCv6 != null || (bsfyxj2 = this.QVd7WzeM) == null) {
                return;
            }
            bsfyxj2.f6rOkeW();
            return;
        }
        long j5 = 1000;
        if (z3) {
            mediaExtractor.seekTo(j4 * 1000, 0);
            mediaCodec.flush();
            this.wZgCypW = false;
        }
        MediaCodec.BufferInfo bufferInfo3 = new MediaCodec.BufferInfo();
        int Ads_i8 = 0;
        boolean z5 = false;
        while (!this.ADIKda) {
            int UI_i9 = Ads_i8 + 1;
            if (Ads_i8 >= 1000) {
                break;
            }
            if (this.wZgCypW) {
                j = j5;
                bufferInfo = bufferInfo3;
                i = -1;
                j2 = 3000;
            } else {
                MediaCodec.BufferInfo bufferInfo4 = bufferInfo3;
                int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(3000L);
                if (dequeueInputBuffer >= 0) {
                    ByteBuffer inputBuffer = mediaCodec.getInputBuffer(dequeueInputBuffer);
                    int readSampleData = inputBuffer != null ? mediaExtractor.readSampleData(inputBuffer, i6) : -1;
                    if (readSampleData < 0) {
                        i = -1;
                        j = j5;
                        j2 = 3000;
                        bufferInfo = bufferInfo4;
                        mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                        this.wZgCypW = z2;
                    } else {
                        j = j5;
                        j2 = 3000;
                        bufferInfo = bufferInfo4;
                        int i10 = readSampleData;
                        i = -1;
                        mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, i10, mediaExtractor.getSampleTime(), 0);
                        mediaExtractor.advance();
                    }
                } else {
                    j = j5;
                    i = -1;
                    j2 = 3000;
                    bufferInfo = bufferInfo4;
                }
            }
            int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j2);
            if (dequeueOutputBuffer >= 0) {
                long j6 = -bufferInfo.presentationTimeUs;
                long j7 = j6 / j;
                if (j6 % j != 0 && (j6 ^ j) < 0) {
                    j7--;
                }
                long j8 = -j7;
                int i11 = (bufferInfo.flags & 4) != 0 ? z2 ? 1 : 0 : i6;
                int i12 = bufferInfo.size;
                if (i12 <= 0 || j8 < j4 - 60) {
                    mediaExtractor2 = mediaExtractor;
                    bufferInfo2 = bufferInfo;
                    Ads_z = z2 ? 1 : 0;
                    j3 = j4;
                    if (i12 > 0) {
                        this.ul9uLJUM = j8;
                    }
                } else {
                    try {
                        qTFpCLH = mediaCodec.getOutputImage(dequeueOutputBuffer);
                    } catch (Throwable th) {
                        qTFpCLH = new DataModel_QTFpCLH(th);
                    }
                    if (qTFpCLH instanceof DataModel_QTFpCLH) {
                        qTFpCLH = null;
                    }
                    Image image = (Image) qTFpCLH;
                    if (image != null) {
                        try {
                            try {
                                int width = image.getWidth();
                                int height = image.getHeight();
                                int i13 = this.whjgU;
                                try {
                                    int max = Math.max(width, height);
                                    i3 = z2 ? 1 : 0;
                                    while (true) {
                                        Ads_z = z2;
                                        try {
                                            int i14 = max / 2;
                                            if (i14 < i13) {
                                                break;
                                            }
                                            i3 *= 2;
                                            max = i14;
                                            z2 = Ads_z ? 1 : 0;
                                        } catch (Exception unused2) {
                                            mediaExtractor2 = mediaExtractor;
                                            bufferInfo2 = bufferInfo;
                                            j3 = j4;
                                            try {
                                                image.close();
                                            } catch (Throwable unused3) {
                                            }
                                            bitmap = null;
                                            if (bitmap != null) {
                                            }
                                            i2 = 0;
                                            mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                                            if (i11 != 0) {
                                            }
                                            if (z5) {
                                            }
                                        }
                                    }
                                    i4 = width / i3;
                                    i5 = height / i3;
                                    plane = image.getPlanes()[i6];
                                    plane2 = image.getPlanes()[Ads_z ? 1 : 0];
                                    plane3 = image.getPlanes()[2];
                                    buffer = plane.getBuffer();
                                    mediaExtractor2 = mediaExtractor;
                                } catch (Exception unused4) {
                                    Ads_z = z2 ? 1 : 0;
                                }
                                try {
                                    buffer2 = plane2.getBuffer();
                                    bufferInfo2 = bufferInfo;
                                } catch (Exception unused5) {
                                    bufferInfo2 = bufferInfo;
                                    j3 = j4;
                                    image.close();
                                    bitmap = null;
                                    if (bitmap != null) {
                                    }
                                    i2 = 0;
                                    mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                                    if (i11 != 0) {
                                    }
                                    if (z5) {
                                    }
                                }
                                try {
                                    ByteBuffer buffer3 = plane3.getBuffer();
                                    int rowStride = plane.getRowStride();
                                    int rowStride2 = plane2.getRowStride();
                                    int pixelStride = plane2.getPixelStride();
                                    int[] iArr = new int[i4 * i5];
                                    j3 = j4;
                                    int i15 = 0;
                                    while (i15 < i5) {
                                        int i16 = i15 * i3;
                                        try {
                                            int i17 = i16 / 2;
                                            int i18 = i15;
                                            int i19 = 0;
                                            while (i19 < i4) {
                                                int i20 = i19 * i3;
                                                int DataModel_i21 = i19;
                                                ByteBuffer byteBuffer = buffer;
                                                int i22 = buffer.get((i16 * rowStride) + i20) & 255;
                                                int i23 = ((i20 / 2) * pixelStride) + (i17 * rowStride2);
                                                int i24 = (buffer2.get(i23) & 255) - 128;
                                                int i25 = (buffer3.get(i23) & 255) - 128;
                                                iArr[(i18 * i4) + DataModel_i21] = (EffectDef_p54LN8d.Nz1TwXGk(i22 + ((i25 * 1436) >> 10), 0, 255) << 16) | (-16777216) | (EffectDef_p54LN8d.Nz1TwXGk((i22 - ((i24 * 352) >> 10)) - ((i25 * 731) >> 10), 0, 255) << 8) | EffectDef_p54LN8d.Nz1TwXGk(i22 + ((i24 * 1815) >> 10), 0, 255);
                                                i19 = DataModel_i21 + 1;
                                                buffer = byteBuffer;
                                                buffer2 = buffer2;
                                                i16 = i16;
                                                buffer3 = buffer3;
                                            }
                                            i15 = i18 + 1;
                                        } catch (Exception unused6) {
                                            image.close();
                                            bitmap = null;
                                            if (bitmap != null) {
                                            }
                                            i2 = 0;
                                            mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                                            if (i11 != 0) {
                                                break;
                                            }
                                            i6 = i2;
                                            Ads_i8 = UI_i9;
                                            j5 = j;
                                            z2 = Ads_z;
                                            mediaExtractor = mediaExtractor2;
                                            bufferInfo3 = bufferInfo2;
                                            j4 = j3;
                                            z5 = z5;
                                            if (z5) {
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                    Bitmap createBitmap = Bitmap.createBitmap(iArr, i4, i5, Bitmap.Config.ARGB_8888);
                                    createBitmap.getClass();
                                    if (this.LyrUgTu != 0) {
                                        Matrix matrix = new Matrix();
                                        matrix.postRotate(this.LyrUgTu);
                                        Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, 0, 0, createBitmap.getWidth(), createBitmap.getHeight(), matrix, true);
                                        createBitmap2.getClass();
                                        createBitmap.recycle();
                                        createBitmap = createBitmap2;
                                    }
                                    try {
                                        image.close();
                                    } catch (Throwable unused7) {
                                    }
                                    bitmap = createBitmap;
                                } catch (Exception unused8) {
                                    j3 = j4;
                                    image.close();
                                    bitmap = null;
                                    if (bitmap != null) {
                                    }
                                    i2 = 0;
                                    mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                                    if (i11 != 0) {
                                    }
                                    if (z5) {
                                    }
                                }
                            } finally {
                                try {
                                    image.close();
                                } catch (Throwable unused9) {
                                }
                            }
                        } catch (Exception unused10) {
                            mediaExtractor2 = mediaExtractor;
                            bufferInfo2 = bufferInfo;
                            Ads_z = z2 ? 1 : 0;
                        }
                        if (bitmap != null) {
                            this.ezDzCv6 = bitmap;
                            this.ul9uLJUM = j8;
                            z5 = Ads_z ? 1 : 0;
                        }
                    } else {
                        mediaExtractor2 = mediaExtractor;
                        bufferInfo2 = bufferInfo;
                        Ads_z = z2 ? 1 : 0;
                        j3 = j4;
                    }
                }
                i2 = 0;
                mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                if (i11 != 0 || j8 >= j3) {
                    break;
                    break;
                }
                i6 = i2;
                Ads_i8 = UI_i9;
                j5 = j;
                z2 = Ads_z;
                mediaExtractor = mediaExtractor2;
                bufferInfo3 = bufferInfo2;
                j4 = j3;
                z5 = z5;
            } else {
                mediaExtractor2 = mediaExtractor;
                bufferInfo2 = bufferInfo;
                Ads_z = z2 ? 1 : 0;
                i2 = i6;
                j3 = j4;
                if (dequeueOutputBuffer == i && this.wZgCypW) {
                    break;
                }
                i6 = i2;
                Ads_i8 = UI_i9;
                j5 = j;
                z2 = Ads_z;
                mediaExtractor = mediaExtractor2;
                bufferInfo3 = bufferInfo2;
                j4 = j3;
                z5 = z5;
            }
        }
        if (z5 || (bsfyxj = this.QVd7WzeM) == null) {
            return;
        }
        bsfyxj.f6rOkeW();
    }
}
