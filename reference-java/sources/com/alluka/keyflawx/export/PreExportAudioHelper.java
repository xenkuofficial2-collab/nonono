package com.alluka.keyflawx.export;

import android.app.ActivityManager;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.SystemClock;
import defpackage.BglaSBzKQ;
import defpackage.CIEeezFy;
import defpackage.DtCPkAhvHS;
import defpackage.GZJKf1Pc;
import defpackage.HyCS97;
import defpackage.KXPxCb4jI;
import defpackage.MPkTA3x;
import defpackage.PdJjGqXh;
import defpackage.SpeIa36AK;
import defpackage.Uu1AN;
import defpackage.X5PRUel;
import defpackage.Xf9BNCqkM;
import defpackage.aCfaIW;
import defpackage.b8UgUGh7;
import defpackage.i5O1gPzb;
import defpackage.ozGmsPj;
import defpackage.vOY1MgJ;
import defpackage.vwu0TyV;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class PreExportAudioHelper {
    public static final ConcurrentHashMap VjuiSz15 = new ConcurrentHashMap();

    /* JADX WARN: Code restructure failed: missing block: B:146:0x0176, code lost:
    
        if (r0 >= 0) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0178, code lost:
    
        if (r22 == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x017a, code lost:
    
        r11 = r3 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x017e, code lost:
    
        r0 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x017f, code lost:
    
        r1 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x017c, code lost:
    
        r16 = r3 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0184, code lost:
    
        r25 = r5.getSampleTime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x018a, code lost:
    
        if (r25 >= r31) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x018c, code lost:
    
        r25 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x018e, code lost:
    
        if (r22 != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0192, code lost:
    
        if (r25 <= r12) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0194, code lost:
    
        r0 = r36;
        r16 = r3 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x019a, code lost:
    
        if (r25 > r17) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x019c, code lost:
    
        r25 = r17 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x01a0, code lost:
    
        r17 = r25;
        r25 = r4;
        r26 = r5;
        r4 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x01b1, code lost:
    
        r6.offset = r3 ? 1 : 0;
        r6.size = r0;
        r6.presentationTimeUs = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x01bd, code lost:
    
        if ((r26.getSampleFlags() & 1) == 0) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x01bf, code lost:
    
        r4 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x01c3, code lost:
    
        r6.flags = r4;
        r36.position(r3 ? 1 : 0);
        r36.limit(r0);
        r7.writeSampleData(r23, r36, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x01d0, code lost:
    
        if (r22 == false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x01d2, code lost:
    
        r20 = r20 + 1;
        r11 = r24.advance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x01d8, code lost:
    
        if (r11 == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x01da, code lost:
    
        r9 = r24.getSampleTime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x01f0, code lost:
    
        if (r9 >= r31) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x01f2, code lost:
    
        r0 = r36;
        r11 = r3 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x01f4, code lost:
    
        r1 = r24;
        r4 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x01f9, code lost:
    
        r0 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x01e9, code lost:
    
        r9 = Long.MAX_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x01fb, code lost:
    
        r21 = r21 + 1;
        r16 = r2.advance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0201, code lost:
    
        if (r16 == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0203, code lost:
    
        r14 = r2.getSampleTime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0210, code lost:
    
        if (r14 < r31) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0214, code lost:
    
        if (r14 <= r12) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0216, code lost:
    
        r0 = r36;
        r16 = r3 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0209, code lost:
    
        r14 = Long.MAX_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x01c2, code lost:
    
        r4 = r3 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x01a9, code lost:
    
        r28 = r25;
        r25 = r4;
        r26 = r5;
        r4 = r28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x013b A[Catch: all -> 0x00ac, CancellationException -> 0x00b1, TRY_ENTER, TryCatch #30 {CancellationException -> 0x00b1, all -> 0x00ac, blocks: (B:78:0x00a6, B:82:0x00c2, B:87:0x00d1, B:106:0x0121, B:126:0x013b, B:130:0x0146, B:131:0x014d), top: B:77:0x00a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0062 A[Catch: all -> 0x0054, CancellationException -> 0x0066, TRY_ENTER, TRY_LEAVE, TryCatch #29 {CancellationException -> 0x0066, all -> 0x0054, blocks: (B:241:0x0048, B:13:0x0062), top: B:240:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00c2 A[Catch: all -> 0x00ac, CancellationException -> 0x00b1, TRY_ENTER, TRY_LEAVE, TryCatch #30 {CancellationException -> 0x00b1, all -> 0x00ac, blocks: (B:78:0x00a6, B:82:0x00c2, B:87:0x00d1, B:106:0x0121, B:126:0x013b, B:130:0x0146, B:131:0x014d), top: B:77:0x00a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d1 A[Catch: all -> 0x00ac, CancellationException -> 0x00b1, TRY_ENTER, TRY_LEAVE, TryCatch #30 {CancellationException -> 0x00b1, all -> 0x00ac, blocks: (B:78:0x00a6, B:82:0x00c2, B:87:0x00d1, B:106:0x0121, B:126:0x013b, B:130:0x0146, B:131:0x014d), top: B:77:0x00a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010b  */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22, types: [int] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean CGCJaHsiIM(String str, String str2, String str3, long j, long j2) {
        MediaExtractor mediaExtractor;
        boolean z;
        int integer;
        int addTrack;
        int addTrack2;
        long j3;
        long j4;
        boolean z2;
        long j5;
        int i;
        int i2;
        ByteBuffer allocate;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        MediaExtractor mediaExtractor2;
        ByteBuffer byteBuffer;
        MediaExtractor mediaExtractor3 = new MediaExtractor();
        MediaExtractor mediaExtractor4 = new MediaExtractor();
        boolean z6 = false;
        boolean z7 = false;
        MediaMuxer mediaMuxer = null;
        try {
            mediaExtractor3.setDataSource(str);
            int GNJJJSAf = GNJJJSAf(mediaExtractor3, "video/");
            if (GNJJJSAf >= 0) {
                MediaFormat trackFormat = mediaExtractor3.getTrackFormat(GNJJJSAf);
                mediaExtractor3.selectTrack(GNJJJSAf);
                mediaExtractor4.setDataSource(str2);
                int GNJJJSAf2 = GNJJJSAf(mediaExtractor4, "audio/");
                if (GNJJJSAf2 >= 0) {
                    MediaFormat trackFormat2 = mediaExtractor4.getTrackFormat(GNJJJSAf2);
                    mediaExtractor4.selectTrack(GNJJJSAf2);
                    MediaMuxer mediaMuxer2 = new MediaMuxer(str3, 0);
                    try {
                        try {
                            if (trackFormat != null) {
                                try {
                                    if (trackFormat.containsKey("rotation-degrees")) {
                                        try {
                                            integer = trackFormat.getInteger("rotation-degrees");
                                        } catch (Throwable unused) {
                                        }
                                        if (integer != 0) {
                                            mediaMuxer2.setOrientationHint(integer);
                                        }
                                        addTrack = mediaMuxer2.addTrack(trackFormat);
                                        addTrack2 = mediaMuxer2.addTrack(trackFormat2);
                                        mediaMuxer2.start();
                                        if (trackFormat != null) {
                                            try {
                                                if (trackFormat.containsKey("durationUs")) {
                                                    try {
                                                        j3 = trackFormat.getLong("durationUs");
                                                    } catch (Throwable unused2) {
                                                    }
                                                    if (j3 <= 0) {
                                                        j3 = j;
                                                    }
                                                    if (j3 > 0) {
                                                        j4 = 0;
                                                        z2 = true;
                                                        try {
                                                            j5 = j3 + Math.max(j2, 25000L);
                                                        } catch (CancellationException e) {
                                                            e = e;
                                                            z6 = true;
                                                            mediaExtractor = mediaExtractor3;
                                                            mediaMuxer = mediaMuxer2;
                                                            try {
                                                                throw e;
                                                            } finally {
                                                            }
                                                        } catch (Throwable unused3) {
                                                            z = true;
                                                            mediaExtractor = mediaExtractor3;
                                                            mediaMuxer = mediaMuxer2;
                                                            try {
                                                                mediaExtractor.release();
                                                            } catch (Throwable unused4) {
                                                            }
                                                            try {
                                                                mediaExtractor4.release();
                                                            } catch (Throwable unused5) {
                                                            }
                                                            if (mediaMuxer != null) {
                                                            }
                                                            return false;
                                                        }
                                                    } else {
                                                        j4 = 0;
                                                        z2 = true;
                                                        j5 = Long.MAX_VALUE;
                                                    }
                                                    if (trackFormat != null && trackFormat.containsKey("max-input-size")) {
                                                        try {
                                                            i = trackFormat.getInteger("max-input-size");
                                                        } catch (Throwable unused6) {
                                                        }
                                                        if (trackFormat2 != null && trackFormat2.containsKey("max-input-size")) {
                                                            try {
                                                                i2 = trackFormat2.getInteger("max-input-size");
                                                            } catch (Throwable unused7) {
                                                            }
                                                            allocate = ByteBuffer.allocate(Math.max(524288, Math.min(4194304, Math.max(i, i2))));
                                                            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                                            long sampleTime = mediaExtractor3.getSampleTime();
                                                            z3 = sampleTime >= j4 ? z2 : false;
                                                            long sampleTime2 = mediaExtractor4.getSampleTime();
                                                            z4 = (sampleTime2 >= j4 || sampleTime2 > j5) ? false : z2;
                                                            long j6 = -1;
                                                            i3 = 0;
                                                            int i4 = 0;
                                                            int i5 = 0;
                                                            loop0: while (true) {
                                                                if (z3 && !z4) {
                                                                    mediaMuxer2.stop();
                                                                    if (i4 > 0 && i5 > 0) {
                                                                        z7 = z2;
                                                                    }
                                                                    try {
                                                                        mediaExtractor3.release();
                                                                    } catch (Throwable unused8) {
                                                                    }
                                                                    try {
                                                                        mediaExtractor4.release();
                                                                    } catch (Throwable unused9) {
                                                                    }
                                                                    try {
                                                                        mediaMuxer2.release();
                                                                        return z7;
                                                                    } catch (Throwable unused10) {
                                                                        return z7;
                                                                    }
                                                                }
                                                                i3++;
                                                                if ((i3 & 63) == 0 && Thread.currentThread().isInterrupted()) {
                                                                    throw new CancellationException("Pre-export mux cancelled");
                                                                }
                                                                if (z4 || sampleTime <= sampleTime2) {
                                                                    z5 = z2;
                                                                    mediaExtractor2 = !z5 ? mediaExtractor3 : mediaExtractor4;
                                                                    int i6 = !z5 ? addTrack : addTrack2;
                                                                    while (true) {
                                                                        byteBuffer = allocate;
                                                                        byteBuffer.clear();
                                                                        mediaExtractor = mediaExtractor3;
                                                                        try {
                                                                            try {
                                                                                int readSampleData = mediaExtractor2.readSampleData(byteBuffer, z7 ? 1 : 0);
                                                                                break;
                                                                            } catch (IllegalArgumentException e2) {
                                                                                int i7 = addTrack;
                                                                                MediaExtractor mediaExtractor5 = mediaExtractor2;
                                                                                int i8 = i6;
                                                                                int min = Math.min(4194304, byteBuffer.capacity() * 2);
                                                                                if (min <= byteBuffer.capacity()) {
                                                                                    throw e2;
                                                                                }
                                                                                allocate = ByteBuffer.allocate(min);
                                                                                i6 = i8;
                                                                                mediaExtractor3 = mediaExtractor;
                                                                                addTrack = i7;
                                                                                mediaExtractor2 = mediaExtractor5;
                                                                                z7 = false;
                                                                            }
                                                                        } catch (CancellationException e3) {
                                                                            e = e3;
                                                                            z6 = z2;
                                                                            mediaMuxer = mediaMuxer2;
                                                                            throw e;
                                                                        } catch (Throwable unused11) {
                                                                            z = z2;
                                                                            mediaMuxer = mediaMuxer2;
                                                                            mediaExtractor.release();
                                                                            mediaExtractor4.release();
                                                                            if (mediaMuxer != null) {
                                                                                if (z) {
                                                                                    try {
                                                                                        mediaMuxer.stop();
                                                                                    } catch (Throwable unused12) {
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    mediaMuxer.release();
                                                                                } catch (Throwable unused13) {
                                                                                }
                                                                            }
                                                                            return false;
                                                                        }
                                                                    }
                                                                }
                                                                z5 = z7 ? 1 : 0;
                                                                if (!z5) {
                                                                }
                                                                if (!z5) {
                                                                }
                                                                while (true) {
                                                                    byteBuffer = allocate;
                                                                    byteBuffer.clear();
                                                                    mediaExtractor = mediaExtractor3;
                                                                    int readSampleData2 = mediaExtractor2.readSampleData(byteBuffer, z7 ? 1 : 0);
                                                                    break;
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        i2 = 0;
                                                        allocate = ByteBuffer.allocate(Math.max(524288, Math.min(4194304, Math.max(i, i2))));
                                                        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                                                        long sampleTime3 = mediaExtractor3.getSampleTime();
                                                        if (sampleTime3 >= j4) {
                                                        }
                                                        long sampleTime22 = mediaExtractor4.getSampleTime();
                                                        if (sampleTime22 >= j4) {
                                                        }
                                                        long j62 = -1;
                                                        i3 = 0;
                                                        int i42 = 0;
                                                        int i52 = 0;
                                                        loop0: while (true) {
                                                            if (z3) {
                                                            }
                                                            i3++;
                                                            if ((i3 & 63) == 0) {
                                                                throw new CancellationException("Pre-export mux cancelled");
                                                            }
                                                            if (z4) {
                                                            }
                                                            z5 = z2;
                                                            if (!z5) {
                                                            }
                                                            if (!z5) {
                                                            }
                                                            while (true) {
                                                                byteBuffer = allocate;
                                                                byteBuffer.clear();
                                                                mediaExtractor = mediaExtractor3;
                                                                int readSampleData22 = mediaExtractor2.readSampleData(byteBuffer, z7 ? 1 : 0);
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    i = 0;
                                                    if (trackFormat2 != null) {
                                                        i2 = trackFormat2.getInteger("max-input-size");
                                                        allocate = ByteBuffer.allocate(Math.max(524288, Math.min(4194304, Math.max(i, i2))));
                                                        MediaCodec.BufferInfo bufferInfo22 = new MediaCodec.BufferInfo();
                                                        long sampleTime32 = mediaExtractor3.getSampleTime();
                                                        if (sampleTime32 >= j4) {
                                                        }
                                                        long sampleTime222 = mediaExtractor4.getSampleTime();
                                                        if (sampleTime222 >= j4) {
                                                        }
                                                        long j622 = -1;
                                                        i3 = 0;
                                                        int i422 = 0;
                                                        int i522 = 0;
                                                        loop0: while (true) {
                                                            if (z3) {
                                                            }
                                                            i3++;
                                                            if ((i3 & 63) == 0) {
                                                            }
                                                            if (z4) {
                                                            }
                                                            z5 = z2;
                                                            if (!z5) {
                                                            }
                                                            if (!z5) {
                                                            }
                                                            while (true) {
                                                                byteBuffer = allocate;
                                                                byteBuffer.clear();
                                                                mediaExtractor = mediaExtractor3;
                                                                int readSampleData222 = mediaExtractor2.readSampleData(byteBuffer, z7 ? 1 : 0);
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    i2 = 0;
                                                    allocate = ByteBuffer.allocate(Math.max(524288, Math.min(4194304, Math.max(i, i2))));
                                                    MediaCodec.BufferInfo bufferInfo222 = new MediaCodec.BufferInfo();
                                                    long sampleTime322 = mediaExtractor3.getSampleTime();
                                                    if (sampleTime322 >= j4) {
                                                    }
                                                    long sampleTime2222 = mediaExtractor4.getSampleTime();
                                                    if (sampleTime2222 >= j4) {
                                                    }
                                                    long j6222 = -1;
                                                    i3 = 0;
                                                    int i4222 = 0;
                                                    int i5222 = 0;
                                                    loop0: while (true) {
                                                        if (z3) {
                                                        }
                                                        i3++;
                                                        if ((i3 & 63) == 0) {
                                                        }
                                                        if (z4) {
                                                        }
                                                        z5 = z2;
                                                        if (!z5) {
                                                        }
                                                        if (!z5) {
                                                        }
                                                        while (true) {
                                                            byteBuffer = allocate;
                                                            byteBuffer.clear();
                                                            mediaExtractor = mediaExtractor3;
                                                            int readSampleData2222 = mediaExtractor2.readSampleData(byteBuffer, z7 ? 1 : 0);
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                }
                                            } catch (CancellationException e4) {
                                                e = e4;
                                                mediaExtractor = mediaExtractor3;
                                                mediaMuxer = mediaMuxer2;
                                                z6 = true;
                                                throw e;
                                            } catch (Throwable unused14) {
                                                mediaExtractor = mediaExtractor3;
                                                mediaMuxer = mediaMuxer2;
                                                z = true;
                                                mediaExtractor.release();
                                                mediaExtractor4.release();
                                                if (mediaMuxer != null) {
                                                }
                                                return false;
                                            }
                                        }
                                        j3 = 0;
                                        if (j3 <= 0) {
                                        }
                                        if (j3 > 0) {
                                        }
                                        if (trackFormat != null) {
                                            i = trackFormat.getInteger("max-input-size");
                                            if (trackFormat2 != null) {
                                            }
                                            i2 = 0;
                                            allocate = ByteBuffer.allocate(Math.max(524288, Math.min(4194304, Math.max(i, i2))));
                                            MediaCodec.BufferInfo bufferInfo2222 = new MediaCodec.BufferInfo();
                                            long sampleTime3222 = mediaExtractor3.getSampleTime();
                                            if (sampleTime3222 >= j4) {
                                            }
                                            long sampleTime22222 = mediaExtractor4.getSampleTime();
                                            if (sampleTime22222 >= j4) {
                                            }
                                            long j62222 = -1;
                                            i3 = 0;
                                            int i42222 = 0;
                                            int i52222 = 0;
                                            loop0: while (true) {
                                                if (z3) {
                                                }
                                                i3++;
                                                if ((i3 & 63) == 0) {
                                                }
                                                if (z4) {
                                                }
                                                z5 = z2;
                                                if (!z5) {
                                                }
                                                if (!z5) {
                                                }
                                                while (true) {
                                                    byteBuffer = allocate;
                                                    byteBuffer.clear();
                                                    mediaExtractor = mediaExtractor3;
                                                    int readSampleData22222 = mediaExtractor2.readSampleData(byteBuffer, z7 ? 1 : 0);
                                                    break;
                                                    break;
                                                }
                                            }
                                        }
                                        i = 0;
                                        if (trackFormat2 != null) {
                                        }
                                        i2 = 0;
                                        allocate = ByteBuffer.allocate(Math.max(524288, Math.min(4194304, Math.max(i, i2))));
                                        MediaCodec.BufferInfo bufferInfo22222 = new MediaCodec.BufferInfo();
                                        long sampleTime32222 = mediaExtractor3.getSampleTime();
                                        if (sampleTime32222 >= j4) {
                                        }
                                        long sampleTime222222 = mediaExtractor4.getSampleTime();
                                        if (sampleTime222222 >= j4) {
                                        }
                                        long j622222 = -1;
                                        i3 = 0;
                                        int i422222 = 0;
                                        int i522222 = 0;
                                        loop0: while (true) {
                                            if (z3) {
                                            }
                                            i3++;
                                            if ((i3 & 63) == 0) {
                                            }
                                            if (z4) {
                                            }
                                            z5 = z2;
                                            if (!z5) {
                                            }
                                            if (!z5) {
                                            }
                                            while (true) {
                                                byteBuffer = allocate;
                                                byteBuffer.clear();
                                                mediaExtractor = mediaExtractor3;
                                                int readSampleData222222 = mediaExtractor2.readSampleData(byteBuffer, z7 ? 1 : 0);
                                                break;
                                                break;
                                            }
                                        }
                                    }
                                } catch (CancellationException e5) {
                                    e = e5;
                                    mediaExtractor = mediaExtractor3;
                                    mediaMuxer = mediaMuxer2;
                                    throw e;
                                } catch (Throwable unused15) {
                                    mediaExtractor = mediaExtractor3;
                                    z = false;
                                    mediaMuxer = mediaMuxer2;
                                    mediaExtractor.release();
                                    mediaExtractor4.release();
                                    if (mediaMuxer != null) {
                                    }
                                    return false;
                                }
                            }
                            allocate = ByteBuffer.allocate(Math.max(524288, Math.min(4194304, Math.max(i, i2))));
                            MediaCodec.BufferInfo bufferInfo222222 = new MediaCodec.BufferInfo();
                            long sampleTime322222 = mediaExtractor3.getSampleTime();
                            if (sampleTime322222 >= j4) {
                            }
                            long sampleTime2222222 = mediaExtractor4.getSampleTime();
                            if (sampleTime2222222 >= j4) {
                            }
                            long j6222222 = -1;
                            i3 = 0;
                            int i4222222 = 0;
                            int i5222222 = 0;
                            loop0: while (true) {
                                if (z3) {
                                }
                                i3++;
                                if ((i3 & 63) == 0) {
                                }
                                if (z4) {
                                }
                                z5 = z2;
                                if (!z5) {
                                }
                                if (!z5) {
                                }
                                while (true) {
                                    byteBuffer = allocate;
                                    byteBuffer.clear();
                                    mediaExtractor = mediaExtractor3;
                                    int readSampleData2222222 = mediaExtractor2.readSampleData(byteBuffer, z7 ? 1 : 0);
                                    break;
                                    break;
                                }
                            }
                        } catch (CancellationException e6) {
                            e = e6;
                            mediaExtractor = mediaExtractor3;
                        } catch (Throwable unused16) {
                            mediaExtractor = mediaExtractor3;
                        }
                        addTrack = mediaMuxer2.addTrack(trackFormat);
                        addTrack2 = mediaMuxer2.addTrack(trackFormat2);
                        mediaMuxer2.start();
                        if (trackFormat != null) {
                        }
                        j3 = 0;
                        if (j3 <= 0) {
                        }
                        if (j3 > 0) {
                        }
                        if (trackFormat != null) {
                        }
                        i = 0;
                        if (trackFormat2 != null) {
                        }
                        i2 = 0;
                    } catch (CancellationException e7) {
                        e = e7;
                        mediaExtractor = mediaExtractor3;
                        mediaMuxer = mediaMuxer2;
                        z6 = false;
                        throw e;
                    } catch (Throwable unused17) {
                        mediaExtractor = mediaExtractor3;
                        mediaMuxer = mediaMuxer2;
                        z = false;
                        mediaExtractor.release();
                        mediaExtractor4.release();
                        if (mediaMuxer != null) {
                        }
                        return false;
                    }
                    integer = 0;
                    if (integer != 0) {
                    }
                }
            }
            try {
                mediaExtractor3.release();
            } catch (Throwable unused18) {
            }
            try {
                mediaExtractor4.release();
            } catch (Throwable unused19) {
            }
            return false;
        } catch (CancellationException e8) {
            e = e8;
            mediaExtractor = mediaExtractor3;
        } catch (Throwable unused20) {
            mediaExtractor = mediaExtractor3;
        }
    }

    public static boolean GKq38MfC(File file, File file2) {
        if (file.isFile() && file.length() > 0) {
            File file3 = new File(file2.getParentFile(), file2.getName() + ".bak");
            if (file3.exists()) {
                file3.delete();
            }
            boolean exists = file2.exists();
            if (exists && !file2.renameTo(file3)) {
                file2.delete();
                exists = false;
            }
            if (!file.renameTo(file2)) {
                try {
                    VjuiSz15(file, file2);
                    file.delete();
                    if (exists) {
                        file3.delete();
                    }
                } catch (IOException unused) {
                    if (exists && file3.exists()) {
                        file3.renameTo(file2);
                    }
                }
            } else if (exists) {
                file3.delete();
                return true;
            }
            return true;
        }
        return false;
    }

    public static int GNJJJSAf(MediaExtractor mediaExtractor, String str) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            String string = mediaExtractor.getTrackFormat(i).getString("mime");
            if (string != null && DtCPkAhvHS.Zzys6L4(string, str)) {
                return i;
            }
        }
        return -1;
    }

    public static int UHRdfFZU(ArrayList arrayList, LinkedHashMap linkedHashMap, long j, long j2, long j3, File file) {
        char c = 2;
        int i = 1;
        HyCS97 hyCS97 = new HyCS97(linkedHashMap, i, new Uu1AN(new PdJjGqXh(), 7));
        aCfaIW acfaiw = new aCfaIW(25);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            arrayList2.add(new vwu0TyV((KXPxCb4jI) obj, j, acfaiw));
        }
        if (arrayList2.isEmpty()) {
            return 0;
        }
        Xf9BNCqkM xf9BNCqkM = new Xf9BNCqkM(6, arrayList2);
        X5PRUel x5PRUel = new X5PRUel(file.getAbsolutePath());
        try {
            float[] fArr = new float[8192];
            short[] sArr = new short[8192];
            float[] fArr2 = new float[2];
            long j4 = j2;
            int i4 = 0;
            long j5 = 0;
            while (j4 < j3) {
                if (Thread.currentThread().isInterrupted()) {
                    throw new CancellationException("Pre-export audio cancelled");
                }
                char c2 = c;
                int i5 = i;
                try {
                    int min = (int) Math.min(4096L, j3 - j4);
                    int i6 = min * 2;
                    float f = MPkTA3x.ezDzCv6;
                    Arrays.fill(fArr, i2, i6, MPkTA3x.ezDzCv6);
                    int size2 = arrayList2.size();
                    int i7 = i4;
                    int i8 = i2;
                    while (i8 < size2) {
                        long j6 = j4;
                        int i9 = min;
                        float f2 = f;
                        long j7 = j5;
                        int i10 = i8;
                        int i11 = size2;
                        if (((vwu0TyV) arrayList2.get(i8)).whjgU(fArr, j6, i9, j7, hyCS97, xf9BNCqkM, fArr2)) {
                            i7 = i5;
                        }
                        i8 = i10 + 1;
                        f = f2;
                        min = i9;
                        size2 = i11;
                        j5 = j7;
                        j4 = j6;
                    }
                    long j8 = j4;
                    int i12 = min;
                    float f3 = f;
                    long j9 = j5;
                    int i13 = i2;
                    while (i13 < i6) {
                        float f4 = f3;
                        float f5 = fArr[i13];
                        int i14 = ozGmsPj.VjuiSz15;
                        if (!Float.isNaN(f5) && !Float.isInfinite(f5)) {
                            float f6 = f5 < f4 ? -f5 : f5;
                            if (f6 > 0.9f) {
                                float f7 = (f6 - 0.9f) / 0.1f;
                                float f8 = ((f7 / (f7 + 1.0f)) * 0.1f) + 0.9f;
                                if (f8 > 0.9995f) {
                                    f8 = 0.9995f;
                                }
                                f5 = f5 < f4 ? -f8 : f8;
                            }
                            sArr[i13] = (short) (f5 * 32767.0f);
                            i13++;
                            f3 = f4;
                        }
                        f5 = f4;
                        sArr[i13] = (short) (f5 * 32767.0f);
                        i13++;
                        f3 = f4;
                    }
                    long j10 = i12;
                    int max = (int) Math.max(0L, Math.min(j10, x5PRUel.QVd7WzeM - x5PRUel.AAWjF6fH));
                    x5PRUel.AAWjF6fH += j10;
                    x5PRUel.whjgU(sArr, max, i12 - max);
                    j5 = j9 + 1;
                    fArr = fArr;
                    j4 = j8 + j10;
                    c = c2;
                    i = i5;
                    i4 = i7;
                    i2 = 0;
                } catch (Throwable th) {
                    th = th;
                    int size3 = arrayList2.size();
                    int i15 = 0;
                    while (i15 < size3) {
                        Object obj2 = arrayList2.get(i15);
                        i15++;
                        ((vwu0TyV) obj2).f6rOkeW();
                    }
                    x5PRUel.ul9uLJUM();
                    throw th;
                }
            }
            int i16 = i;
            if (i4 != 0) {
                r0 = x5PRUel.ezDzCv6() ? i16 : -1;
                int size4 = arrayList2.size();
                int i17 = 0;
                while (i17 < size4) {
                    Object obj3 = arrayList2.get(i17);
                    i17++;
                    ((vwu0TyV) obj3).f6rOkeW();
                }
                x5PRUel.ul9uLJUM();
                return r0;
            }
            if (!arrayList2.isEmpty()) {
                int size5 = arrayList2.size();
                int i18 = 0;
                while (i18 < size5) {
                    Object obj4 = arrayList2.get(i18);
                    i18++;
                    if (((vwu0TyV) obj4).pCMOplmOO > 0) {
                        break;
                    }
                }
            }
            r0 = 0;
            int size6 = arrayList2.size();
            int i19 = 0;
            while (i19 < size6) {
                Object obj5 = arrayList2.get(i19);
                i19++;
                ((vwu0TyV) obj5).f6rOkeW();
            }
            x5PRUel.ul9uLJUM();
            return r0;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void VjuiSz15(File file, File file2) {
        byte[] bArr = new byte[16384];
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            while (true) {
                try {
                    int read = fileInputStream.read(bArr);
                    if (read == -1) {
                        fileOutputStream.close();
                        fileInputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, read);
                } finally {
                }
            }
        } finally {
        }
    }

    public static final void cleanupOldPreExports(File file, File file2) {
        if (file == null || !file.isDirectory()) {
            return;
        }
        String name = file2 != null ? file2.getName() : null;
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file3 : listFiles) {
            if (file3 != null && file3.isFile()) {
                String name2 = file3.getName();
                if (!SpeIa36AK.GNJJJSAf(name2, name) && ((DtCPkAhvHS.Zzys6L4(name2, "KeyflowPreview_") && name2.endsWith(".mp4")) || ((DtCPkAhvHS.Zzys6L4(name2, "aud_pre_") && name2.endsWith(".m4a")) || (DtCPkAhvHS.Zzys6L4(name2, "mux_pre_") && name2.endsWith(".mp4"))))) {
                    file3.delete();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x00b2, code lost:
    
        if ((r11.availMem - r11.threshold) < r12) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0148  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinkedHashMap gF9zmS4(Context context, ArrayList arrayList, long j) {
        Context context2;
        boolean z;
        boolean z2;
        ActivityManager activityManager;
        long j2;
        long j3;
        b8UgUGh7 b8ugugh7;
        b8UgUGh7 b8ugugh72;
        boolean z3;
        File whjgU;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            KXPxCb4jI kXPxCb4jI = (KXPxCb4jI) obj;
            String str = kXPxCb4jI.f6rOkeW;
            if (str != null) {
                Long l = (Long) hashMap.get(str);
                long j4 = kXPxCb4jI.pCMOplmOO;
                if (l == null || j4 > l.longValue()) {
                    hashMap.put(str, Long.valueOf(j4));
                }
                if (kXPxCb4jI.HFMOOd6dn != null) {
                    hashMap2.put(str, Boolean.TRUE);
                }
            }
        }
        long j5 = 0;
        if (i5O1gPzb.UHRdfFZU <= 1) {
            context2 = context;
        } else {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (i5O1gPzb.c3kDDFvK3 <= 0 || uptimeMillis - i5O1gPzb.c3kDDFvK3 >= 500) {
                synchronized (i5O1gPzb.VjuiSz15) {
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (i5O1gPzb.c3kDDFvK3 <= 0 || uptimeMillis2 - i5O1gPzb.c3kDDFvK3 >= 500) {
                        context2 = context;
                        try {
                            Object systemService = context2.getSystemService("activity");
                            activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                        } catch (Throwable unused) {
                        }
                        if (activityManager != null) {
                            ActivityManager.MemoryInfo memoryInfo = i5O1gPzb.GNJJJSAf;
                            activityManager.getMemoryInfo(memoryInfo);
                            long j6 = i5O1gPzb.UHRdfFZU <= 1 ? 167772160L : 230686720L;
                            if (!memoryInfo.lowMemory) {
                            }
                            z = true;
                            i5O1gPzb.sJLpDVHI = z;
                            i5O1gPzb.c3kDDFvK3 = uptimeMillis2;
                            z2 = z;
                        }
                        z = false;
                        i5O1gPzb.sJLpDVHI = z;
                        i5O1gPzb.c3kDDFvK3 = uptimeMillis2;
                        z2 = z;
                    } else {
                        context2 = context;
                        z2 = i5O1gPzb.sJLpDVHI;
                    }
                }
            } else {
                z2 = i5O1gPzb.sJLpDVHI;
                context2 = context;
            }
            if (!z2) {
                j2 = 33554432;
                GZJKf1Pc.ezDzCv6(context2);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (String str2 : hashMap.keySet()) {
                    if (Thread.currentThread().isInterrupted()) {
                        throw new CancellationException("Pre-export audio cancelled");
                    }
                    b8UgUGh7 ul9uLJUM = GZJKf1Pc.ul9uLJUM(str2);
                    if (ul9uLJUM == null) {
                        Long l2 = (Long) hashMap.get(str2);
                        long longValue = l2 != null ? l2.longValue() : j5;
                        long j7 = (((48000 * longValue) / 1000) * 102) / 100;
                        if (SpeIa36AK.GNJJJSAf(hashMap2.get(str2), Boolean.TRUE)) {
                            j3 = j5;
                            b8ugugh7 = ul9uLJUM;
                        } else {
                            j3 = j5;
                            b8ugugh7 = ul9uLJUM;
                            if (longValue > Math.max(30000L, j * 4)) {
                                z3 = true;
                                if (!z3 && longValue > j3 && j7 < j2) {
                                    whjgU = GZJKf1Pc.whjgU(str2);
                                    if (whjgU != null) {
                                        GZJKf1Pc.ul9uLJUM.remove(whjgU.getName());
                                    }
                                    GZJKf1Pc.l844Z(str2);
                                    b8ugugh72 = GZJKf1Pc.ul9uLJUM(str2);
                                    linkedHashMap.put(str2, b8ugugh72);
                                    j5 = j3;
                                }
                            }
                        }
                        z3 = false;
                        if (!z3) {
                            whjgU = GZJKf1Pc.whjgU(str2);
                            if (whjgU != null) {
                            }
                            GZJKf1Pc.l844Z(str2);
                            b8ugugh72 = GZJKf1Pc.ul9uLJUM(str2);
                            linkedHashMap.put(str2, b8ugugh72);
                            j5 = j3;
                        }
                    } else {
                        j3 = j5;
                        b8ugugh7 = ul9uLJUM;
                    }
                    b8ugugh72 = b8ugugh7;
                    linkedHashMap.put(str2, b8ugugh72);
                    j5 = j3;
                }
                return linkedHashMap;
            }
        }
        j2 = 8388608;
        GZJKf1Pc.ezDzCv6(context2);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        while (r7.hasNext()) {
        }
        return linkedHashMap2;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0235 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void muxAudioForPreExport(Context context, CIEeezFy cIEeezFy, long j, int i, int i2, int i3, File file) {
        File file2;
        String str;
        boolean exists;
        int i4;
        int i5;
        if (context == null || cIEeezFy == null || file == null || !file.isFile() || file.length() <= 0 || i2 <= 0 || i3 <= 0) {
            return;
        }
        String absolutePath = file.getAbsolutePath();
        ConcurrentHashMap concurrentHashMap = VjuiSz15;
        concurrentHashMap.remove(absolutePath);
        if (j <= 0) {
            concurrentHashMap.put(absolutePath, Boolean.FALSE);
            return;
        }
        ArrayList NypfFTf = vOY1MgJ.NypfFTf(cIEeezFy, j);
        if (NypfFTf == null || NypfFTf.isEmpty()) {
            concurrentHashMap.put(absolutePath, Boolean.FALSE);
            return;
        }
        long max = Math.max(0, i);
        long max2 = Math.max(1, i2);
        double max3 = Math.max(1, i3);
        long max4 = Math.max(0L, SpeIa36AK.KFWzVXZUa((max * 48000.0d) / max3));
        long max5 = Math.max(1L, SpeIa36AK.KFWzVXZUa((max2 * 48000.0d) / max3)) + max4;
        long[] jArr = {max4, max5, Math.max(SpeIa36AK.KFWzVXZUa((Math.max(0L, j) * 48000.0d) / 1000.0d), max5)};
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        ArrayList arrayList = new ArrayList(NypfFTf.size());
        int size = NypfFTf.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = NypfFTf.get(i6);
            i6++;
            KXPxCb4jI kXPxCb4jI = obj instanceof KXPxCb4jI ? (KXPxCb4jI) obj : null;
            if (kXPxCb4jI != null) {
                String str2 = kXPxCb4jI.f6rOkeW;
                if (str2 == null || str2.length() == 0) {
                    i4 = size;
                    i5 = i6;
                } else {
                    long j5 = kXPxCb4jI.whjgU;
                    i4 = size;
                    i5 = i6;
                    long j6 = kXPxCb4jI.ezDzCv6;
                    long j7 = 48000;
                    long max6 = Math.max(0L, (j5 * j7) / 1000);
                    if (Math.min(j4, (j6 * j7) / 1000) > j2 && max6 < j3) {
                        arrayList.add(kXPxCb4jI);
                    }
                }
                size = i4;
                i6 = i5;
            }
        }
        if (arrayList.isEmpty()) {
            concurrentHashMap.put(absolutePath, Boolean.FALSE);
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            parentFile = context.getCacheDir();
        }
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = new File(parentFile, "aud_pre_" + currentTimeMillis + ".m4a");
        File file4 = new File(parentFile, "mux_pre_" + currentTimeMillis + ".mp4");
        double d = (double) i3;
        try {
            long max7 = Math.max(1L, SpeIa36AK.KFWzVXZUa((i2 * 1000000.0d) / d));
            long max8 = Math.max(1L, max7 / 1000);
            long max9 = Math.max(1L, SpeIa36AK.KFWzVXZUa(1000000.0d / d));
            file2 = file3;
            try {
                int UHRdfFZU = UHRdfFZU(arrayList, gF9zmS4(context, arrayList, max8), j4, j2, j3, file2);
                if (UHRdfFZU == 0) {
                    concurrentHashMap.put(absolutePath, Boolean.FALSE);
                    file2.delete();
                    if (file4.exists()) {
                        file4.delete();
                        return;
                    }
                    return;
                }
                if (UHRdfFZU != 1 || !file2.isFile() || file2.length() <= 0) {
                    concurrentHashMap.put(absolutePath, Boolean.TRUE);
                    file2.delete();
                    if (file4.exists()) {
                        file4.delete();
                        return;
                    }
                    return;
                }
                String absolutePath2 = file2.getAbsolutePath();
                String absolutePath3 = file4.getAbsolutePath();
                try {
                    boolean CGCJaHsiIM = CGCJaHsiIM(absolutePath, absolutePath2, absolutePath3, max7, max9);
                    str = absolutePath;
                    if (CGCJaHsiIM) {
                        try {
                            if (file4.isFile()) {
                                if (file4.length() <= 0) {
                                }
                                if (CGCJaHsiIM && file4.isFile() && file4.length() > 0) {
                                    concurrentHashMap.put(str, Boolean.valueOf(!GKq38MfC(file4, file)));
                                    file2.delete();
                                    if (file4.exists()) {
                                        return;
                                    }
                                    file4.delete();
                                    return;
                                }
                                if (exists) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        } catch (CancellationException e) {
                            e = e;
                            try {
                                throw e;
                            } finally {
                                concurrentHashMap.put(str, Boolean.TRUE);
                                file2.delete();
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            }
                        } catch (Throwable unused) {
                            concurrentHashMap.put(str, Boolean.TRUE);
                            file2.delete();
                            if (file4.exists()) {
                            }
                        }
                    }
                    if (file4.exists()) {
                        file4.delete();
                    }
                    CGCJaHsiIM = BglaSBzKQ.YjE2wtb2(str, absolutePath2, absolutePath3);
                    if (CGCJaHsiIM) {
                        concurrentHashMap.put(str, Boolean.valueOf(!GKq38MfC(file4, file)));
                        file2.delete();
                        if (file4.exists()) {
                        }
                    }
                } catch (CancellationException e2) {
                    e = e2;
                    str = absolutePath;
                } catch (Throwable unused2) {
                    str = absolutePath;
                }
            } catch (CancellationException e3) {
                e = e3;
                str = absolutePath;
                throw e;
            } catch (Throwable unused3) {
                str = absolutePath;
                concurrentHashMap.put(str, Boolean.TRUE);
                file2.delete();
                if (file4.exists()) {
                    return;
                }
                file4.delete();
            }
        } catch (CancellationException e4) {
            e = e4;
            file2 = file3;
        } catch (Throwable unused4) {
            file2 = file3;
        }
    }

    public static final boolean resolveAudioDropped(String str, CIEeezFy cIEeezFy, long j) {
        Boolean bool;
        return (str == null || (bool = (Boolean) VjuiSz15.remove(str)) == null) ? cIEeezFy != null && j > 0 && vOY1MgJ.wG8XtF(cIEeezFy, j) : bool.booleanValue();
    }
}
