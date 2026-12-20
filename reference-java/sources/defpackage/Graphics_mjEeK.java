package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class Graphics_mjEeK {
    public boolean HFMOOd6dn;
    public long UgSSdblux = -1;
    public MediaExtractor ezDzCv6;
    public final String f6rOkeW;
    public NAQmzX l844Z;
    public float pCMOplmOO;
    public MediaCodec ul9uLJUM;
    public final int whjgU;

    public Graphics_mjEeK(String str, int i, dkKfU6DeM dkkfu6dem) {
        this.f6rOkeW = str;
        this.whjgU = i;
    }

    public static final a42 pCMOplmOO(Image.Plane[] planeArr, int i) {
        ByteBuffer buffer = planeArr[i].getBuffer();
        buffer.getClass();
        int rowStride = planeArr[i].getRowStride();
        int pixelStride = planeArr[i].getPixelStride();
        a42 a42Var = new a42();
        a42Var.f6rOkeW = buffer;
        a42Var.whjgU = rowStride;
        a42Var.ezDzCv6 = pixelStride;
        return a42Var;
    }

    public static final Integer whjgU(MediaFormat mediaFormat, String str) {
        Object qTFpCLH;
        if (mediaFormat == null) {
            return null;
        }
        try {
            qTFpCLH = Integer.valueOf(mediaFormat.getInteger(str));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        return (Integer) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
    }

    public final Bitmap HFMOOd6dn(Image image) {
        int i;
        float f;
        if (image.getFormat() != 35) {
            Analytics_xd5R7wH.UgSSdblux(lwH0w.pCMOplmOO(image.getFormat(), "unsupported output image format "));
            return null;
        }
        Rect cropRect = image.getCropRect();
        int width = cropRect.width();
        int height = cropRect.height();
        int i2 = this.whjgU;
        DataModel_yluye w1oFEcp8 = EffectDef_ts0.w1oFEcp8(width, height, i2);
        int intValue = ((Number) w1oFEcp8.ADIKda).intValue();
        int intValue2 = ((Number) w1oFEcp8.AAWjF6fH).intValue();
        float f2 = 48.0f * intValue;
        if (intValue2 < 1) {
            intValue2 = 1;
        }
        Integer valueOf = Integer.valueOf(EffectDef_p54LN8d.Nz1TwXGk(Math.round(f2 / intValue2), 1, 192));
        Integer num = 48;
        int intValue3 = valueOf.intValue();
        int intValue4 = num.intValue();
        DataModel_yluye w1oFEcp82 = EffectDef_ts0.w1oFEcp8(cropRect.width(), cropRect.height(), i2);
        int intValue5 = ((Number) w1oFEcp82.ADIKda).intValue();
        int intValue6 = ((Number) w1oFEcp82.AAWjF6fH).intValue();
        if (this.pCMOplmOO <= TimelineKeyframeEngine.ezDzCv6 && intValue6 > 0) {
            this.pCMOplmOO = intValue5 / intValue6;
        }
        Image.Plane[] planes = image.getPlanes();
        a42 pCMOplmOO = pCMOplmOO(planes, 0);
        a42 pCMOplmOO2 = pCMOplmOO(planes, 1);
        a42 pCMOplmOO3 = pCMOplmOO(planes, 2);
        int i3 = cropRect.left;
        int i4 = cropRect.top;
        int width2 = cropRect.width();
        int height2 = cropRect.height();
        NAQmzX nAQmzX = this.l844Z;
        if (nAQmzX == null) {
            MediaCodec mediaCodec = this.ul9uLJUM;
            nAQmzX = f6rOkeW(mediaCodec != null ? mediaCodec.getOutputFormat() : null);
        }
        int i5 = (((i2 / 90) % 4) + 4) % 4;
        DataModel_yluye w1oFEcp83 = EffectDef_ts0.w1oFEcp8(width2, height2, i2);
        int intValue7 = ((Number) w1oFEcp83.ADIKda).intValue();
        int intValue8 = ((Number) w1oFEcp83.AAWjF6fH).intValue();
        int[] iArr = new int[intValue3 * intValue4];
        int i6 = 0;
        while (i6 < intValue4) {
            int i7 = 0;
            while (i7 < intValue3) {
                int[] iArr2 = iArr;
                int Ads_i8 = i3;
                int UI_i9 = i4;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    i = i11;
                    if (i10 < 3) {
                        float f3 = ((((i10 + 0.5f) / 3.0f) + i6) * intValue8) / intValue4;
                        int i14 = intValue8;
                        i11 = i;
                        int i15 = 0;
                        while (i15 < 3) {
                            int i16 = i7;
                            float f4 = ((((i15 + 0.5f) / 3.0f) + i7) * intValue7) / intValue3;
                            if (i5 == 1) {
                                f = height2 - f4;
                                f4 = f3;
                            } else if (i5 == 2) {
                                f4 = width2 - f4;
                                f = height2 - f3;
                            } else if (i5 != 3) {
                                f = f3;
                            } else {
                                float f5 = width2 - f3;
                                f = f4;
                                f4 = f5;
                            }
                            int i17 = i5;
                            int i18 = height2;
                            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) f4, 0, width2 - 1) + Ads_i8;
                            int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) f, 0, i18 - 1) + UI_i9;
                            i11 += pCMOplmOO.f6rOkeW.get((pCMOplmOO.ezDzCv6 * Nz1TwXGk) + (pCMOplmOO.whjgU * Nz1TwXGk2)) & 255;
                            int i19 = Nz1TwXGk2 / 2;
                            int i20 = Nz1TwXGk / 2;
                            i13 += pCMOplmOO2.f6rOkeW.get((pCMOplmOO2.ezDzCv6 * i20) + (pCMOplmOO2.whjgU * i19)) & 255;
                            i12 += pCMOplmOO3.f6rOkeW.get((pCMOplmOO3.ezDzCv6 * i20) + (i19 * pCMOplmOO3.whjgU)) & 255;
                            i15++;
                            i7 = i16;
                            i5 = i17;
                            height2 = i18;
                        }
                        i10++;
                        intValue8 = i14;
                    }
                }
                int DataModel_i21 = i5;
                int i22 = height2;
                int i23 = i7;
                float f6 = ((i / 9.0f) - nAQmzX.whjgU) * nAQmzX.f6rOkeW;
                float UI_f7 = (i13 / 9.0f) - 128.0f;
                float f8 = (i12 / 9.0f) - 128.0f;
                iArr2[(i6 * intValue3) + i23] = EffectDef_p54LN8d.Nz1TwXGk((int) ((nAQmzX.UgSSdblux * UI_f7) + f6), 0, 255) | (EffectDef_p54LN8d.Nz1TwXGk((int) ((nAQmzX.ezDzCv6 * f8) + f6), 0, 255) << 16) | (-16777216) | (EffectDef_p54LN8d.Nz1TwXGk((int) ((nAQmzX.l844Z * f8) + ((nAQmzX.ul9uLJUM * UI_f7) + f6)), 0, 255) << 8);
                i7 = i23 + 1;
                iArr = iArr2;
                i3 = Ads_i8;
                i4 = UI_i9;
                intValue8 = intValue8;
                i5 = DataModel_i21;
                height2 = i22;
            }
            i6++;
            iArr = iArr;
        }
        Bitmap createBitmap = Bitmap.createBitmap(iArr, intValue3, intValue4, Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        return createBitmap;
    }

    public final Bitmap UgSSdblux(long j, boolean Ads_z) {
        MediaExtractor mediaExtractor;
        MediaExtractor mediaExtractor2;
        Bitmap bitmap;
        long j2;
        Bitmap HFMOOd6dn;
        int dequeueInputBuffer;
        MediaCodec mediaCodec = this.ul9uLJUM;
        if (mediaCodec == null || (mediaExtractor = this.ezDzCv6) == null) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        long uptimeMillis = SystemClock.uptimeMillis() + 6000;
        while (!Boolean.valueOf(Graphics_gYBOG.ul9uLJUM).booleanValue()) {
            if (SystemClock.uptimeMillis() > uptimeMillis) {
                throw new IllegalStateException("filmstrip decoder stuck on " + j + "us");
            }
            if (this.HFMOOd6dn || (dequeueInputBuffer = mediaCodec.dequeueInputBuffer(5000L)) < 0) {
                mediaExtractor2 = mediaExtractor;
                bitmap = null;
                j2 = 5000;
            } else {
                ByteBuffer inputBuffer = mediaCodec.getInputBuffer(dequeueInputBuffer);
                int readSampleData = inputBuffer != null ? mediaExtractor.readSampleData(inputBuffer, 0) : -1;
                if (readSampleData < 0) {
                    mediaExtractor2 = mediaExtractor;
                    j2 = 5000;
                    bitmap = null;
                    mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                    this.HFMOOd6dn = true;
                } else {
                    mediaExtractor2 = mediaExtractor;
                    bitmap = null;
                    j2 = 5000;
                    mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, mediaExtractor2.getSampleTime(), 0);
                    mediaExtractor2.advance();
                }
            }
            int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j2);
            if (dequeueOutputBuffer >= 0) {
                boolean z2 = (bufferInfo.flags & 4) != 0;
                if (bufferInfo.size > 0) {
                    long j3 = bufferInfo.presentationTimeUs;
                    this.UgSSdblux = j3;
                    if (Ads_z || j3 >= j) {
                        try {
                            Image outputImage = mediaCodec.getOutputImage(dequeueOutputBuffer);
                            if (outputImage != null) {
                                try {
                                    HFMOOd6dn = HFMOOd6dn(outputImage);
                                } finally {
                                    outputImage.close();
                                }
                            } else {
                                HFMOOd6dn = bitmap;
                            }
                            if (HFMOOd6dn != null) {
                                return HFMOOd6dn;
                            }
                            Analytics_xd5R7wH.UgSSdblux("Ads_no output image");
                            return bitmap;
                        } finally {
                            mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                        }
                    }
                }
                mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                if (z2) {
                    return bitmap;
                }
            } else if (dequeueOutputBuffer == -2) {
                this.l844Z = f6rOkeW(mediaCodec.getOutputFormat());
            }
            mediaExtractor = mediaExtractor2;
        }
        throw new PsXuvKXjP();
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x018c, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01cb A[Catch: all -> 0x0055, TRY_ENTER, TryCatch #5 {all -> 0x0055, blocks: (B:3:0x0013, B:4:0x002a, B:6:0x0032, B:9:0x004c, B:13:0x0059, B:15:0x005d, B:18:0x0083, B:21:0x0089, B:23:0x008d, B:29:0x009b, B:30:0x00a2, B:33:0x00b1, B:36:0x00c2, B:38:0x00c7, B:42:0x00d1, B:45:0x00d7, B:47:0x00e0, B:49:0x00ec, B:50:0x00ef, B:52:0x00fb, B:57:0x0109, B:59:0x010d, B:60:0x0110, B:64:0x0127, B:68:0x0164, B:73:0x019f, B:74:0x01a3, B:77:0x0172, B:80:0x0177, B:82:0x017b, B:83:0x0181, B:88:0x018f, B:91:0x019a, B:93:0x01af, B:97:0x013b, B:102:0x014c, B:106:0x0154, B:115:0x01b3, B:131:0x01cb, B:134:0x01ed, B:149:0x01d5, B:154:0x007d, B:17:0x0071), top: B:2:0x0013, inners: #1, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7 A[Catch: all -> 0x0055, TryCatch #5 {all -> 0x0055, blocks: (B:3:0x0013, B:4:0x002a, B:6:0x0032, B:9:0x004c, B:13:0x0059, B:15:0x005d, B:18:0x0083, B:21:0x0089, B:23:0x008d, B:29:0x009b, B:30:0x00a2, B:33:0x00b1, B:36:0x00c2, B:38:0x00c7, B:42:0x00d1, B:45:0x00d7, B:47:0x00e0, B:49:0x00ec, B:50:0x00ef, B:52:0x00fb, B:57:0x0109, B:59:0x010d, B:60:0x0110, B:64:0x0127, B:68:0x0164, B:73:0x019f, B:74:0x01a3, B:77:0x0172, B:80:0x0177, B:82:0x017b, B:83:0x0181, B:88:0x018f, B:91:0x019a, B:93:0x01af, B:97:0x013b, B:102:0x014c, B:106:0x0154, B:115:0x01b3, B:131:0x01cb, B:134:0x01ed, B:149:0x01d5, B:154:0x007d, B:17:0x0071), top: B:2:0x0013, inners: #1, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e0 A[Catch: all -> 0x0055, TryCatch #5 {all -> 0x0055, blocks: (B:3:0x0013, B:4:0x002a, B:6:0x0032, B:9:0x004c, B:13:0x0059, B:15:0x005d, B:18:0x0083, B:21:0x0089, B:23:0x008d, B:29:0x009b, B:30:0x00a2, B:33:0x00b1, B:36:0x00c2, B:38:0x00c7, B:42:0x00d1, B:45:0x00d7, B:47:0x00e0, B:49:0x00ec, B:50:0x00ef, B:52:0x00fb, B:57:0x0109, B:59:0x010d, B:60:0x0110, B:64:0x0127, B:68:0x0164, B:73:0x019f, B:74:0x01a3, B:77:0x0172, B:80:0x0177, B:82:0x017b, B:83:0x0181, B:88:0x018f, B:91:0x019a, B:93:0x01af, B:97:0x013b, B:102:0x014c, B:106:0x0154, B:115:0x01b3, B:131:0x01cb, B:134:0x01ed, B:149:0x01d5, B:154:0x007d, B:17:0x0071), top: B:2:0x0013, inners: #1, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019f A[Catch: all -> 0x0055, TryCatch #5 {all -> 0x0055, blocks: (B:3:0x0013, B:4:0x002a, B:6:0x0032, B:9:0x004c, B:13:0x0059, B:15:0x005d, B:18:0x0083, B:21:0x0089, B:23:0x008d, B:29:0x009b, B:30:0x00a2, B:33:0x00b1, B:36:0x00c2, B:38:0x00c7, B:42:0x00d1, B:45:0x00d7, B:47:0x00e0, B:49:0x00ec, B:50:0x00ef, B:52:0x00fb, B:57:0x0109, B:59:0x010d, B:60:0x0110, B:64:0x0127, B:68:0x0164, B:73:0x019f, B:74:0x01a3, B:77:0x0172, B:80:0x0177, B:82:0x017b, B:83:0x0181, B:88:0x018f, B:91:0x019a, B:93:0x01af, B:97:0x013b, B:102:0x014c, B:106:0x0154, B:115:0x01b3, B:131:0x01cb, B:134:0x01ed, B:149:0x01d5, B:154:0x007d, B:17:0x0071), top: B:2:0x0013, inners: #1, #10 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AMJkj ezDzCv6(int i, long j) {
        Object obj;
        Object qTFpCLH;
        int i2;
        int i3;
        long j2;
        int i4;
        ArrayList arrayList;
        int i5;
        MediaFormat mediaFormat;
        almL4scib alml4scib;
        almL4scib alml4scib2;
        almL4scib alml4scib3;
        Bitmap UgSSdblux;
        MediaCodec mediaCodec;
        boolean Ads_z;
        int i6 = i;
        almL4scib alml4scib4 = almL4scib.AAWjF6fH;
        almL4scib alml4scib5 = almL4scib.ADIKda;
        almL4scib alml4scib6 = almL4scib.QVd7WzeM;
        almL4scib alml4scib7 = almL4scib.ETXmI;
        String str = this.f6rOkeW;
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            MediaExtractor mediaExtractor2 = new MediaExtractor();
            this.ezDzCv6 = mediaExtractor2;
            mediaExtractor2.setDataSource(str);
            Iterator it = EffectDef_p54LN8d.rinpGNjq6(0, mediaExtractor2.getTrackCount()).iterator();
            while (true) {
                if (!((vga4y9f) it).QVd7WzeM) {
                    obj = null;
                    break;
                }
                obj = ((vga4y9f) it).next();
                String string = mediaExtractor2.getTrackFormat(((Number) obj).intValue()).getString("mime");
                if (string != null && string.startsWith("video/")) {
                    break;
                }
            }
            Integer num = (Integer) obj;
            if (num == null) {
                l844Z();
                try {
                    MediaExtractor mediaExtractor3 = this.ezDzCv6;
                    if (mediaExtractor3 != null) {
                        mediaExtractor3.release();
                    }
                } catch (Throwable unused) {
                }
                this.ezDzCv6 = null;
                try {
                    mediaExtractor.release();
                    return null;
                } catch (Throwable unused2) {
                    return null;
                }
            }
            int intValue = num.intValue();
            mediaExtractor2.selectTrack(intValue);
            MediaFormat trackFormat = mediaExtractor2.getTrackFormat(intValue);
            trackFormat.getClass();
            mediaExtractor.setDataSource(str);
            mediaExtractor.selectTrack(intValue);
            try {
                qTFpCLH = Integer.valueOf(trackFormat.getInteger("frame-rate"));
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = null;
            }
            Integer num2 = (Integer) qTFpCLH;
            if (num2 != null) {
                int intValue2 = num2.intValue();
                if (1 > intValue2 || intValue2 >= 481) {
                    num2 = null;
                }
                if (num2 != null) {
                    i2 = num2.intValue();
                    long j3 = 1000000 / i2;
                    long j4 = 48 * j3;
                    i3 = i6 - 1;
                    if (i3 < 1) {
                        i3 = 1;
                    }
                    long j5 = i3;
                    long j6 = 1000 * j;
                    j2 = j6 - j3;
                    if (j2 < 0) {
                        j2 = 0;
                    }
                    long[] jArr = new long[i6];
                    for (i4 = 0; i4 < i6; i4++) {
                        long j7 = (i4 * j6) / j5;
                        if (j7 > j2) {
                            j7 = j2;
                        }
                        jArr[i4] = j7;
                    }
                    arrayList = new ArrayList(i6);
                    i5 = 0;
                    Bitmap bitmap = null;
                    while (i5 < i6) {
                        if (Boolean.valueOf(Graphics_gYBOG.ul9uLJUM).booleanValue()) {
                            l844Z();
                            while (Boolean.valueOf(Graphics_gYBOG.ul9uLJUM).booleanValue()) {
                                Thread.sleep(100L);
                            }
                            alml4scib = alml4scib5;
                            alml4scib2 = alml4scib6;
                            mediaFormat = trackFormat;
                        } else {
                            if (this.ul9uLJUM == null) {
                                ul9uLJUM(trackFormat);
                            }
                            long j8 = jArr[i5];
                            mediaExtractor.seekTo(j8, 0);
                            long sampleTime = mediaExtractor.getSampleTime();
                            mediaFormat = trackFormat;
                            long j9 = sampleTime < 0 ? 0L : sampleTime;
                            if (bitmap == null) {
                                alml4scib = alml4scib5;
                                alml4scib3 = j8 - j9 <= j4 ? alml4scib6 : alml4scib7;
                                alml4scib2 = alml4scib6;
                            } else {
                                alml4scib = alml4scib5;
                                alml4scib2 = alml4scib6;
                                long j10 = this.UgSSdblux;
                                if (j10 < 0 || j10 < j8) {
                                    long j11 = j8 - j9;
                                    if (j10 < 0 || j9 > j10) {
                                        alml4scib3 = j11 <= j4 ? alml4scib2 : alml4scib7;
                                    } else if (j8 - j10 <= j4) {
                                        alml4scib3 = alml4scib4;
                                    }
                                }
                                alml4scib3 = alml4scib;
                            }
                            if (ZxWNDXU93.f6rOkeW[alml4scib3.ordinal()] != 1) {
                                if (alml4scib3 != alml4scib4 && (mediaCodec = this.ul9uLJUM) != null) {
                                    MediaExtractor mediaExtractor4 = this.ezDzCv6;
                                    if (mediaExtractor4 != null) {
                                        Ads_z = false;
                                        mediaExtractor4.seekTo(j9, 0);
                                    } else {
                                        Ads_z = false;
                                    }
                                    mediaCodec.flush();
                                    this.UgSSdblux = -1L;
                                    this.HFMOOd6dn = Ads_z;
                                }
                                boolean z2 = false;
                                try {
                                    UgSSdblux = UgSSdblux(j8, z2);
                                    if (UgSSdblux == null) {
                                        this.UgSSdblux = Long.MAX_VALUE;
                                    }
                                    if (UgSSdblux != null) {
                                        arrayList.add(UgSSdblux);
                                        bitmap = UgSSdblux;
                                    }
                                    i5++;
                                } catch (PsXuvKXjP unused3) {
                                    l844Z();
                                }
                            }
                            UgSSdblux = bitmap;
                            if (UgSSdblux != null) {
                            }
                            i5++;
                        }
                        i6 = i;
                        alml4scib5 = alml4scib;
                        alml4scib6 = alml4scib2;
                        trackFormat = mediaFormat;
                    }
                    if (!arrayList.isEmpty()) {
                        l844Z();
                        try {
                            MediaExtractor mediaExtractor5 = this.ezDzCv6;
                            if (mediaExtractor5 != null) {
                                mediaExtractor5.release();
                            }
                        } catch (Throwable unused4) {
                        }
                        this.ezDzCv6 = null;
                        try {
                            mediaExtractor.release();
                        } catch (Throwable unused5) {
                        }
                        return null;
                    }
                    float f = this.pCMOplmOO;
                    if (f <= TimelineKeyframeEngine.ezDzCv6) {
                        f = ((Bitmap) arrayList.get(0)).getWidth() / ((Bitmap) arrayList.get(0)).getHeight();
                    }
                    AMJkj aMJkj = new AMJkj(arrayList, f);
                    l844Z();
                    try {
                        MediaExtractor mediaExtractor6 = this.ezDzCv6;
                        if (mediaExtractor6 != null) {
                            mediaExtractor6.release();
                        }
                    } catch (Throwable unused6) {
                    }
                    this.ezDzCv6 = null;
                    try {
                        mediaExtractor.release();
                    } catch (Throwable unused7) {
                    }
                    return aMJkj;
                }
            }
            i2 = 30;
            long j32 = 1000000 / i2;
            long j42 = 48 * j32;
            i3 = i6 - 1;
            if (i3 < 1) {
            }
            long j52 = i3;
            long j62 = 1000 * j;
            j2 = j62 - j32;
            if (j2 < 0) {
            }
            long[] jArr2 = new long[i6];
            while (i4 < i6) {
            }
            arrayList = new ArrayList(i6);
            i5 = 0;
            Bitmap bitmap2 = null;
            while (i5 < i6) {
            }
            if (!arrayList.isEmpty()) {
            }
        } finally {
        }
    }

    public final NAQmzX f6rOkeW(MediaFormat mediaFormat) {
        int max;
        Integer whjgU = whjgU(mediaFormat, "width");
        boolean Ads_z = false;
        int intValue = whjgU != null ? whjgU.intValue() : 0;
        Integer whjgU2 = whjgU(mediaFormat, "height");
        int intValue2 = whjgU2 != null ? whjgU2.intValue() : 0;
        Integer whjgU3 = whjgU(mediaFormat, "color-standard");
        boolean z2 = (whjgU3 != null && whjgU3.intValue() == 2) || (whjgU3 != null && whjgU3.intValue() == 4) || ((whjgU3 == null || whjgU3.intValue() != 1) && ((whjgU3 == null || whjgU3.intValue() != 6) && 1 <= (max = Math.max(intValue, intValue2)) && max < 1280));
        Integer whjgU4 = whjgU(mediaFormat, "color-range");
        if (whjgU4 != null && whjgU4.intValue() == 1) {
            Ads_z = true;
        }
        NAQmzX nAQmzX = (z2 && Ads_z) ? EffectDef_ts0.LyrUgTu : z2 ? EffectDef_ts0.ETXmI : Ads_z ? EffectDef_ts0.wZgCypW : EffectDef_ts0.yzolvGg;
        this.l844Z = nAQmzX;
        return nAQmzX;
    }

    public final void l844Z() {
        MediaCodec mediaCodec = this.ul9uLJUM;
        if (mediaCodec == null) {
            return;
        }
        this.ul9uLJUM = null;
        try {
            mediaCodec.stop();
        } catch (Throwable unused) {
        }
        try {
            mediaCodec.release();
        } catch (Throwable unused2) {
        }
        this.UgSSdblux = -1L;
        this.HFMOOd6dn = false;
    }

    public final void ul9uLJUM(MediaFormat mediaFormat) {
        String string = mediaFormat.getString("mime");
        if (string == null) {
            Analytics_xd5R7wH.UgSSdblux("Ads_no mime");
            return;
        }
        mediaFormat.setInteger("color-format", 2135033992);
        mediaFormat.setInteger("priority", 1);
        MediaCodec createDecoderByType = MediaCodec.createDecoderByType(string);
        createDecoderByType.getClass();
        try {
            createDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
            createDecoderByType.start();
            this.ul9uLJUM = createDecoderByType;
            this.UgSSdblux = -1L;
            this.HFMOOd6dn = false;
        } catch (Exception e) {
            try {
                createDecoderByType.release();
            } catch (Throwable unused) {
            }
            throw e;
        }
    }
}
