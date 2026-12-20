package com.alluka.keyflawx.export;

import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import android.view.Surface;
import defpackage.DtCPkAhvHS;
import defpackage.FE3kM16sZ;
import defpackage.GFbq7Igw4e;
import defpackage.GaELp;
import defpackage.JFQRMx;
import defpackage.LtaCxxfR;
import defpackage.Pt2NeN;
import defpackage.SpeIa36AK;
import defpackage.V7vwIWFGQ;
import defpackage.YEM40JkT;
import defpackage.aE66pd;
import defpackage.lv1;
import defpackage.oV6mVb;
import defpackage.ou8pz;
import defpackage.qdFvj;
import defpackage.yluye;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.mozilla.javascript.Parser;

/* loaded from: classes3.dex */
public final class ExportCodecCompatHelper {
    public static final Map VjuiSz15 = Collections.synchronizedMap(new IdentityHashMap());

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00be, code lost:
    
        if (r3 == false) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList CGCJaHsiIM(String str) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo mediaCodecInfo;
        long j;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        String lowerCase;
        boolean z;
        boolean isSoftwareOnly;
        boolean isHardwareAccelerated;
        String str2 = str;
        ArrayList arrayList = new ArrayList();
        try {
            MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
            if (codecInfos != null) {
                int length = codecInfos.length;
                int i = 0;
                while (i < length) {
                    MediaCodecInfo mediaCodecInfo2 = codecInfos[i];
                    if (mediaCodecInfo2 != null && mediaCodecInfo2.isEncoder()) {
                        try {
                            String[] supportedTypes = mediaCodecInfo2.getSupportedTypes();
                            if (supportedTypes != null) {
                                int length2 = supportedTypes.length;
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= length2) {
                                        break;
                                    }
                                    if (str2.equalsIgnoreCase(supportedTypes[i2])) {
                                        MediaCodecInfo.VideoCapabilities videoCapabilities2 = null;
                                        long j2 = 0;
                                        try {
                                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo2.getCapabilitiesForType(str2);
                                            if (capabilitiesForType != null) {
                                                try {
                                                    videoCapabilities2 = capabilitiesForType.getVideoCapabilities();
                                                } catch (Throwable unused) {
                                                    videoCapabilities = videoCapabilities2;
                                                    videoCapabilities2 = capabilitiesForType;
                                                    mediaCodecInfo = mediaCodecInfo2;
                                                    j = 0;
                                                    codecCapabilities = videoCapabilities2;
                                                    String name = mediaCodecInfo.getName();
                                                    lowerCase = mediaCodecInfo.getName().toLowerCase(Locale.US);
                                                    SpeIa36AK.UHRdfFZU(lowerCase, "toLowerCase(...)");
                                                    if (!DtCPkAhvHS.Zzys6L4(lowerCase, "omx.google.")) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                        }
                                                        z = false;
                                                        arrayList.add(new GFbq7Igw4e(name, str2, !z, codecCapabilities, videoCapabilities, j));
                                                        i++;
                                                        str2 = str;
                                                    }
                                                    z = true;
                                                    arrayList.add(new GFbq7Igw4e(name, str2, !z, codecCapabilities, videoCapabilities, j));
                                                    i++;
                                                    str2 = str;
                                                }
                                            }
                                            if (videoCapabilities2 != null) {
                                                j2 = videoCapabilities2.getSupportedHeights().getUpper().intValue() * videoCapabilities2.getSupportedWidths().getUpper().intValue();
                                            }
                                            mediaCodecInfo = mediaCodecInfo2;
                                            j = j2;
                                            codecCapabilities = capabilitiesForType;
                                            videoCapabilities = videoCapabilities2;
                                        } catch (Throwable unused2) {
                                            videoCapabilities = null;
                                        }
                                        String name2 = mediaCodecInfo.getName();
                                        lowerCase = mediaCodecInfo.getName().toLowerCase(Locale.US);
                                        SpeIa36AK.UHRdfFZU(lowerCase, "toLowerCase(...)");
                                        if (!DtCPkAhvHS.Zzys6L4(lowerCase, "omx.google.") && !DtCPkAhvHS.Zzys6L4(lowerCase, "c2.android.") && !DtCPkAhvHS.RgszFzzQd(lowerCase, ".sw.") && !DtCPkAhvHS.RgszFzzQd(lowerCase, "swcodec")) {
                                            if (Build.VERSION.SDK_INT >= 29) {
                                                try {
                                                    isSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
                                                    if (!isSoftwareOnly) {
                                                        isHardwareAccelerated = mediaCodecInfo.isHardwareAccelerated();
                                                    }
                                                } catch (Throwable unused3) {
                                                }
                                            }
                                            z = false;
                                            arrayList.add(new GFbq7Igw4e(name2, str2, !z, codecCapabilities, videoCapabilities, j));
                                        }
                                        z = true;
                                        arrayList.add(new GFbq7Igw4e(name2, str2, !z, codecCapabilities, videoCapabilities, j));
                                    } else {
                                        i2++;
                                        str2 = str;
                                    }
                                }
                            }
                        } catch (Throwable unused4) {
                        }
                    }
                    i++;
                    str2 = str;
                }
            }
        } catch (Throwable unused5) {
        }
        return arrayList;
    }

    public static int GKq38MfC(int i, int i2, int i3) {
        long j = i * i2;
        if (j <= 921600 && i3 <= 30) {
            return 512;
        }
        if (j <= 2073600) {
            return i3 > 30 ? 8192 : 2048;
        }
        if (j <= 3686400) {
            return 16384;
        }
        if (i3 > 30) {
            return Parser.ARGC_LIMIT;
        }
        return 32768;
    }

    public static int GNJJJSAf(int i, MediaCodecInfo.VideoCapabilities videoCapabilities) {
        Integer clamp;
        if (videoCapabilities == null) {
            return i;
        }
        try {
            Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
            return (bitrateRange == null || (clamp = bitrateRange.clamp(Integer.valueOf(i))) == null) ? i : clamp.intValue();
        } catch (Throwable unused) {
            return i;
        }
    }

    public static void IIZXRTC(MediaCodec mediaCodec, Surface surface) {
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
            } catch (Throwable unused) {
            }
            try {
                mediaCodec.release();
            } catch (Throwable unused2) {
            }
        }
        if (surface != null) {
            try {
                surface.release();
            } catch (Throwable unused3) {
            }
        }
    }

    public static Object[] PQeTSVc(List list, int i, int i2, int i3, int i4, int i5, int i6, String str, JFQRMx jFQRMx, boolean z, Throwable[] thArr) {
        int i7;
        int[] iArr;
        int i8;
        int i9;
        Iterator it;
        Object[] objArr;
        int i10;
        int i11;
        int i12;
        Integer num;
        boolean z2;
        boolean z3;
        MediaCodec mediaCodec;
        Surface surface;
        MediaFormat VjuiSz152;
        Surface createInputSurface;
        MediaCodec mediaCodec2;
        Surface surface2;
        MediaMuxer mediaMuxer;
        int i13 = i;
        int i14 = i2;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            GFbq7Igw4e gFbq7Igw4e = (GFbq7Igw4e) it2.next();
            if (z) {
                String lowerCase = gFbq7Igw4e.VjuiSz15.toLowerCase(Locale.US);
                SpeIa36AK.UHRdfFZU(lowerCase, "toLowerCase(...)");
                if (DtCPkAhvHS.Zzys6L4(lowerCase, "c2.")) {
                    continue;
                }
            }
            MediaCodecInfo.VideoCapabilities videoCapabilities = gFbq7Igw4e.UHRdfFZU;
            String str2 = gFbq7Igw4e.VjuiSz15;
            int GNJJJSAf = GNJJJSAf(i5, videoCapabilities);
            String str3 = gFbq7Igw4e.GNJJJSAf;
            boolean equalsIgnoreCase = "video/avc".equalsIgnoreCase(str3);
            Integer UHRdfFZU = equalsIgnoreCase ? UHRdfFZU(gFbq7Igw4e.gF9zmS4, i13, i14, i4) : null;
            boolean z4 = false;
            if (equalsIgnoreCase) {
                i7 = 1;
                iArr = new int[]{0, 1, 2, 3, 4};
            } else {
                i7 = 1;
                iArr = new int[]{1, 2, 4};
            }
            int length = iArr.length;
            Integer num2 = UHRdfFZU;
            int i15 = 0;
            while (true) {
                if (i15 >= length) {
                    i8 = i13;
                    i9 = i14;
                    it = it2;
                    objArr = null;
                    break;
                }
                int[] iArr2 = iArr;
                int i16 = iArr2[i15];
                if (i16 == 0 && num2 == null) {
                    i8 = i13;
                    i10 = i15;
                    z3 = z4;
                    z2 = equalsIgnoreCase;
                    num = num2;
                    i9 = i14;
                    it = it2;
                    i11 = i7;
                } else {
                    i10 = i15;
                    Integer num3 = num2;
                    it = it2;
                    i11 = i7;
                    try {
                        VjuiSz152 = VjuiSz15(str3, i13, i14, i3, GNJJJSAf, 2130708361, i16, num3);
                        i8 = i13;
                        i12 = i16;
                        num = num3;
                        i9 = i14;
                        try {
                            mediaCodec = MediaCodec.createByCodecName(str2);
                        } catch (Throwable th) {
                            th = th;
                            z2 = equalsIgnoreCase;
                            z3 = false;
                            mediaCodec = null;
                            surface = null;
                            thArr[z3 ? 1 : 0] = th;
                            IIZXRTC(mediaCodec, surface);
                            Log.w("KeyflawCodecCompat", "Surface attempt failed: codec=" + str2 + " mode=" + i12 + ' ' + i8 + 'x' + i9 + '@' + i3 + ": " + th.getMessage());
                            equalsIgnoreCase = z2;
                            i13 = i8;
                            i14 = i9;
                            i7 = i11;
                            it2 = it;
                            iArr = iArr2;
                            z4 = z3;
                            num2 = num;
                            i15 = i10 + 1;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i8 = i13;
                        i12 = i16;
                        num = num3;
                        z2 = equalsIgnoreCase;
                        z3 = false;
                        i9 = i14;
                    }
                    try {
                        mediaCodec.configure(VjuiSz152, (Surface) null, (MediaCrypto) null, i11);
                        createInputSurface = mediaCodec.createInputSurface();
                    } catch (Throwable th3) {
                        th = th3;
                        z2 = equalsIgnoreCase;
                        z3 = false;
                        surface = null;
                        thArr[z3 ? 1 : 0] = th;
                        IIZXRTC(mediaCodec, surface);
                        Log.w("KeyflawCodecCompat", "Surface attempt failed: codec=" + str2 + " mode=" + i12 + ' ' + i8 + 'x' + i9 + '@' + i3 + ": " + th.getMessage());
                        equalsIgnoreCase = z2;
                        i13 = i8;
                        i14 = i9;
                        i7 = i11;
                        it2 = it;
                        iArr = iArr2;
                        z4 = z3;
                        num2 = num;
                        i15 = i10 + 1;
                    }
                    try {
                        mediaCodec.start();
                        try {
                            MediaMuxer mediaMuxer2 = new MediaMuxer(str, 0);
                            if (i6 != 0) {
                                try {
                                    mediaMuxer2.setOrientationHint(i6);
                                } catch (Exception e) {
                                    e = e;
                                    mediaCodec2 = mediaCodec;
                                    surface2 = createInputSurface;
                                    mediaMuxer = mediaMuxer2;
                                    if (mediaMuxer != null) {
                                        try {
                                            mediaMuxer.release();
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    IIZXRTC(mediaCodec2, surface2);
                                    throw e;
                                }
                            }
                            sJLpDVHI(jFQRMx, gFbq7Igw4e.VjuiSz15, GNJJJSAf, equalsIgnoreCase, i12, num);
                            objArr = new Object[]{mediaCodec, createInputSurface, mediaMuxer2};
                        } catch (Exception e2) {
                            e = e2;
                            mediaCodec2 = mediaCodec;
                            surface2 = createInputSurface;
                            mediaMuxer = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        z2 = equalsIgnoreCase;
                        z3 = false;
                        surface = createInputSurface;
                        mediaCodec = mediaCodec;
                        thArr[z3 ? 1 : 0] = th;
                        IIZXRTC(mediaCodec, surface);
                        Log.w("KeyflawCodecCompat", "Surface attempt failed: codec=" + str2 + " mode=" + i12 + ' ' + i8 + 'x' + i9 + '@' + i3 + ": " + th.getMessage());
                        equalsIgnoreCase = z2;
                        i13 = i8;
                        i14 = i9;
                        i7 = i11;
                        it2 = it;
                        iArr = iArr2;
                        z4 = z3;
                        num2 = num;
                        i15 = i10 + 1;
                    }
                }
                equalsIgnoreCase = z2;
                i13 = i8;
                i14 = i9;
                i7 = i11;
                it2 = it;
                iArr = iArr2;
                z4 = z3;
                num2 = num;
                i15 = i10 + 1;
            }
            if (objArr != null) {
                return objArr;
            }
            i13 = i8;
            i14 = i9;
            it2 = it;
        }
        return null;
    }

    public static Integer UHRdfFZU(MediaCodecInfo.CodecCapabilities codecCapabilities, int i, int i2, int i3) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i4;
        if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
            return null;
        }
        int GKq38MfC = GKq38MfC(i, i2, i3);
        int i5 = -1;
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
            if (codecProfileLevel != null && codecProfileLevel.profile == 8 && (i4 = codecProfileLevel.level) >= GKq38MfC && (i5 == -1 || i4 < i5)) {
                i5 = i4;
            }
        }
        if (i5 != -1) {
            return Integer.valueOf(i5);
        }
        return null;
    }

    public static MediaFormat VjuiSz15(String str, int i, int i2, int i3, int i4, int i5, int i6, Integer num) {
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat(str, i, i2);
        createVideoFormat.setInteger("color-format", i5);
        createVideoFormat.setInteger("bitrate", i4);
        createVideoFormat.setInteger("frame-rate", i3);
        createVideoFormat.setInteger("i-frame-interval", 1);
        if (i6 != 4) {
            createVideoFormat.setInteger("color-standard", 1);
            createVideoFormat.setInteger("color-transfer", 3);
            createVideoFormat.setInteger("color-range", 2);
        }
        if (i6 == 0 || i6 == 1 || i6 == 3) {
            createVideoFormat.setInteger("bitrate-mode", 1);
        }
        if (Build.VERSION.SDK_INT >= 29 && (i6 == 0 || i6 == 1 || i6 == 2)) {
            createVideoFormat.setInteger("max-bframes", 0);
        }
        if (i6 == 0 && num != null) {
            createVideoFormat.setInteger("profile", 8);
            createVideoFormat.setInteger("level", num.intValue());
            return createVideoFormat;
        }
        if (i6 == 3) {
            createVideoFormat.setInteger("profile", 1);
            createVideoFormat.setInteger("level", GKq38MfC(i, i2, i3));
        }
        return createVideoFormat;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object[] be1UVu8(GaELp gaELp, List list, int i, int i2, int i3, int i4, int i5, int i6, String str, JFQRMx jFQRMx, Throwable[] thArr) {
        int i7;
        int i8;
        List list2;
        int[] iArr;
        Iterator it;
        Object[] objArr;
        int i9;
        String str2;
        int i10;
        String str3;
        MediaCodec mediaCodec;
        MediaFormat VjuiSz152;
        int i11;
        MediaMuxer mediaMuxer;
        LtaCxxfR ltaCxxfR;
        ExecutorService executorService;
        int[] iArr2;
        int i12;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            GFbq7Igw4e gFbq7Igw4e = (GFbq7Igw4e) it2.next();
            Map map = VjuiSz15;
            MediaCodecInfo.VideoCapabilities videoCapabilities = gFbq7Igw4e.UHRdfFZU;
            String str4 = gFbq7Igw4e.VjuiSz15;
            int GNJJJSAf = GNJJJSAf(i5, videoCapabilities);
            Map map2 = map;
            String str5 = gFbq7Igw4e.GNJJJSAf;
            boolean equalsIgnoreCase = "video/avc".equalsIgnoreCase(str5);
            MediaCodecInfo.CodecCapabilities codecCapabilities = gFbq7Igw4e.gF9zmS4;
            Integer UHRdfFZU = equalsIgnoreCase ? UHRdfFZU(codecCapabilities, i, i2, i4) : null;
            String str6 = str5;
            int[] iArr3 = {2135033992, 19, 21};
            int i13 = 3;
            int i14 = 1;
            if (codecCapabilities == null || (iArr2 = codecCapabilities.colorFormats) == null) {
                i7 = 3;
                i8 = 0;
                list2 = FE3kM16sZ.UycxZ1sk(iArr3);
            } else {
                i8 = 0;
                ArrayList arrayList = new ArrayList();
                int i15 = 0;
                while (i15 < i13) {
                    int i16 = i13;
                    int i17 = iArr3[i15];
                    int i18 = i15;
                    int length = iArr2.length;
                    int[] iArr4 = iArr2;
                    int i19 = 0;
                    while (true) {
                        if (i19 >= length) {
                            i12 = -1;
                            break;
                        }
                        int i20 = i19;
                        if (i17 == iArr4[i20]) {
                            i12 = i20;
                            break;
                        }
                        i19 = i20 + 1;
                    }
                    if (i12 >= 0) {
                        arrayList.add(Integer.valueOf(i17));
                    }
                    i15 = i18 + 1;
                    i13 = i16;
                    iArr2 = iArr4;
                }
                i7 = i13;
                boolean isEmpty = arrayList.isEmpty();
                list2 = arrayList;
                if (isEmpty) {
                    list2 = FE3kM16sZ.UycxZ1sk(iArr3);
                }
            }
            if (equalsIgnoreCase) {
                iArr = new int[4];
                iArr[i8] = 1;
                iArr[1] = 2;
                iArr[2] = i7;
                iArr[i7] = 4;
            } else {
                iArr = new int[i7];
                iArr[i8] = 1;
                iArr[1] = 2;
                iArr[2] = 4;
            }
            int[] iArr5 = iArr;
            Iterator it3 = list2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    it = it2;
                    objArr = null;
                    break;
                }
                int intValue = ((Number) it3.next()).intValue();
                it = it2;
                int length2 = iArr5.length;
                Iterator it4 = it3;
                int i21 = i8;
                while (i21 < length2) {
                    int i22 = iArr5[i21];
                    int i23 = length2;
                    String str7 = str6;
                    int[] iArr6 = iArr5;
                    String str8 = str4;
                    Map map3 = map2;
                    int i24 = intValue;
                    int i25 = GNJJJSAf;
                    Integer num = UHRdfFZU;
                    try {
                        VjuiSz152 = VjuiSz15(str7, i, i2, i3, i25, i24, i22, num);
                        UHRdfFZU = num;
                    } catch (Throwable th) {
                        th = th;
                        i9 = i25;
                        str2 = str7;
                        i10 = i22;
                        UHRdfFZU = num;
                    }
                    try {
                        mediaCodec = MediaCodec.createByCodecName(str8);
                        i11 = i14;
                        i9 = i25;
                        str2 = str7;
                    } catch (Throwable th2) {
                        th = th2;
                        i9 = i25;
                        str2 = str7;
                        i10 = i22;
                        str3 = str8;
                        mediaCodec = null;
                        i8 = 0;
                        thArr[0] = th;
                        IIZXRTC(mediaCodec, null);
                        Log.w("KeyflawCodecCompat", "ByteBuffer attempt failed: codec=" + str3 + " color=0x" + Integer.toHexString(i24) + " mode=" + i10 + ' ' + i + 'x' + i2 + '@' + i3 + ": " + th.getMessage());
                        i21++;
                        intValue = i24;
                        str4 = str3;
                        map2 = map3;
                        iArr5 = iArr6;
                        str6 = str2;
                        length2 = i23;
                        GNJJJSAf = i9;
                        i14 = 1;
                    }
                    try {
                        mediaCodec.configure(VjuiSz152, (Surface) null, (MediaCrypto) null, i11);
                        mediaCodec.start();
                        try {
                            mediaMuxer = new MediaMuxer(str, i8);
                            if (i6 != 0) {
                                try {
                                    mediaMuxer.setOrientationHint(i6);
                                } catch (Throwable th3) {
                                    th = th3;
                                    ltaCxxfR = null;
                                    if (gaELp != null) {
                                        map3.remove(gaELp);
                                    }
                                    if (ltaCxxfR != null && (executorService = ltaCxxfR.w0KhwPmH4) != null) {
                                        executorService.shutdownNow();
                                    }
                                    if (mediaMuxer != null) {
                                        try {
                                            mediaMuxer.release();
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    IIZXRTC(mediaCodec, null);
                                    if (th instanceof Exception) {
                                        throw new RuntimeException(th);
                                    }
                                    throw th;
                                }
                            }
                            ltaCxxfR = new LtaCxxfR(mediaCodec, i, i2, i24);
                            if (gaELp != null) {
                                try {
                                    map3.put(gaELp, ltaCxxfR);
                                } catch (Throwable th4) {
                                    th = th4;
                                    if (gaELp != null) {
                                    }
                                    if (ltaCxxfR != null) {
                                        executorService.shutdownNow();
                                    }
                                    if (mediaMuxer != null) {
                                    }
                                    IIZXRTC(mediaCodec, null);
                                    if (th instanceof Exception) {
                                    }
                                }
                            }
                            sJLpDVHI(jFQRMx, gFbq7Igw4e.VjuiSz15, i9, equalsIgnoreCase, i22, UHRdfFZU);
                            Log.i("KeyflawCodecCompat", "Using ByteBuffer Pbuffer encoder: " + str8 + ' ' + i + 'x' + i2 + '@' + i3 + " color=0x" + Integer.toHexString(i24));
                            objArr = new Object[]{mediaCodec, null, mediaMuxer};
                        } catch (Throwable th5) {
                            th = th5;
                            mediaMuxer = null;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        i10 = i22;
                        str3 = str8;
                        i8 = 0;
                        thArr[0] = th;
                        IIZXRTC(mediaCodec, null);
                        Log.w("KeyflawCodecCompat", "ByteBuffer attempt failed: codec=" + str3 + " color=0x" + Integer.toHexString(i24) + " mode=" + i10 + ' ' + i + 'x' + i2 + '@' + i3 + ": " + th.getMessage());
                        i21++;
                        intValue = i24;
                        str4 = str3;
                        map2 = map3;
                        iArr5 = iArr6;
                        str6 = str2;
                        length2 = i23;
                        GNJJJSAf = i9;
                        i14 = 1;
                    }
                }
                str4 = str4;
                it2 = it;
                it3 = it4;
                GNJJJSAf = GNJJJSAf;
                i14 = 1;
            }
            if (objArr != null) {
                return objArr;
            }
            it2 = it;
        }
        return null;
    }

    public static List c3kDDFvK3(ArrayList arrayList, String str) {
        if (str == null || arrayList.size() <= 1) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (SpeIa36AK.GNJJJSAf(((GFbq7Igw4e) obj).VjuiSz15, str)) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList3.size() + arrayList2.size());
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        return arrayList4;
    }

    public static final EGLSurface createEglSurface(lv1 lv1Var, GaELp gaELp) {
        LtaCxxfR ltaCxxfR;
        if (gaELp != null) {
            Object obj = gaELp.UgSSdblux;
            if (obj instanceof Surface) {
                SpeIa36AK.gF9zmS4(obj, "null cannot be cast to non-null type android.view.Surface");
                return lv1Var.wZgCypW((Surface) obj);
            }
        }
        if (gaELp == null || (ltaCxxfR = (LtaCxxfR) VjuiSz15.get(gaELp)) == null) {
            throw new IllegalStateException("Missing ByteBuffer export session and encoder Surface");
        }
        return lv1Var.yzolvGg(ltaCxxfR.GNJJJSAf, ltaCxxfR.CGCJaHsiIM);
    }

    public static ArrayList gF9zmS4(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((GFbq7Igw4e) obj).CGCJaHsiIM == z) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x015c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x021c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x021d  */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object[] initEncoderAndMuxer(GaELp gaELp, int i, int i2, int i3, int i4, String str, int i5, String str2, boolean z, JFQRMx jFQRMx, int i6) {
        int i7;
        boolean z2;
        boolean z3;
        ?? r17;
        Object[] PQeTSVc;
        List list;
        int i8;
        int i9;
        Object[] PQeTSVc2;
        List list2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Object[] be1UVu8;
        int i15;
        int i16;
        String obj;
        if (jFQRMx == null) {
            return null;
        }
        int max = Math.max(2, i) & (-2);
        int max2 = Math.max(2, i2) & (-2);
        int max3 = Math.max(1, i3);
        long GKq38MfC = YEM40JkT.GKq38MfC((long) (max * max2 * max3 * 0.16d), 2000000L, 60000000L);
        Object obj2 = jFQRMx.QVd7WzeM;
        oV6mVb ov6mvb = obj2 instanceof oV6mVb ? (oV6mVb) obj2 : null;
        if (ov6mvb == null) {
            if (i4 > 0) {
                i7 = i4;
            }
            i7 = (int) GKq38MfC;
        } else {
            ou8pz ou8pzVar = ov6mvb.f6rOkeW;
            if (ou8pzVar != null && ou8pzVar != ou8pz.ETXmI) {
                if (ou8pzVar == ou8pz.yzolvGg) {
                    int DPcYq08IPM = SpeIa36AK.DPcYq08IPM((Float.isNaN(ov6mvb.whjgU) ? 12.0f : YEM40JkT.gF9zmS4(ov6mvb.whjgU, 1.0f, 100.0f)) * 10.0f) * 100000;
                    if (DPcYq08IPM > 0) {
                        i7 = DPcYq08IPM;
                    }
                } else {
                    GKq38MfC = YEM40JkT.GKq38MfC(SpeIa36AK.KFWzVXZUa(GKq38MfC * ou8pzVar.AAWjF6fH), 1000000L, 100000000L);
                }
            }
            i7 = (int) GKq38MfC;
        }
        ArrayList CGCJaHsiIM = CGCJaHsiIM("video/avc");
        ArrayList CGCJaHsiIM2 = CGCJaHsiIM("video/hevc");
        List c3kDDFvK3 = c3kDDFvK3(gF9zmS4(CGCJaHsiIM, true), str2);
        List c3kDDFvK32 = c3kDDFvK3(gF9zmS4(CGCJaHsiIM, false), str2);
        ArrayList gF9zmS4 = gF9zmS4(CGCJaHsiIM2, true);
        ArrayList gF9zmS42 = gF9zmS4(CGCJaHsiIM2, false);
        boolean z4 = max3 > 30;
        String str3 = "";
        try {
            z2 = false;
        } catch (Throwable unused) {
            z2 = false;
        }
        try {
            Object invoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "debug.stagefright.c2inputsurface", "");
            if (invoke != null && (obj = invoke.toString()) != null) {
                str3 = obj;
            }
            z3 = SpeIa36AK.GNJJJSAf(DtCPkAhvHS.YlnM712G(str3).toString(), "-1");
            r17 = z2;
        } catch (Throwable unused2) {
            z3 = z2 ? 1 : 0;
            r17 = z2;
            Throwable[] thArr = new Throwable[1];
            SpeIa36AK.CGCJaHsiIM(str);
            int i17 = i7;
            PQeTSVc = PQeTSVc(c3kDDFvK3, max, max2, max3, max3, i17, i5, str, jFQRMx, z3, thArr);
            if (PQeTSVc == null) {
            }
        }
        Throwable[] thArr2 = new Throwable[1];
        SpeIa36AK.CGCJaHsiIM(str);
        int i172 = i7;
        PQeTSVc = PQeTSVc(c3kDDFvK3, max, max2, max3, max3, i172, i5, str, jFQRMx, z3, thArr2);
        if (PQeTSVc == null) {
            return PQeTSVc;
        }
        if (z4) {
            i8 = max3;
            Object[] PQeTSVc3 = PQeTSVc(c3kDDFvK3, max, max2, 30, i8, i172, i5, str, jFQRMx, z3, thArr2);
            list = c3kDDFvK3;
            if (PQeTSVc3 != null) {
                return PQeTSVc3;
            }
        } else {
            list = c3kDDFvK3;
            i8 = max3;
        }
        if (!gF9zmS4.isEmpty()) {
            i9 = i8;
            Object[] PQeTSVc4 = PQeTSVc(gF9zmS4, max, max2, i9, i8, i172, i5, str, jFQRMx, z3, thArr2);
            if (PQeTSVc4 != null) {
                return PQeTSVc4;
            }
            if (z4) {
                i8 = i9;
                Object[] PQeTSVc5 = PQeTSVc(gF9zmS4, max, max2, 30, i8, i172, i5, str, jFQRMx, z3, thArr2);
                gF9zmS4 = gF9zmS4;
                if (PQeTSVc5 != null) {
                    return PQeTSVc5;
                }
            } else {
                gF9zmS4 = gF9zmS4;
                PQeTSVc2 = PQeTSVc(c3kDDFvK32, max, max2, i9, i9, i172, i5, str, jFQRMx, z3, thArr2);
                if (PQeTSVc2 == null) {
                    return PQeTSVc2;
                }
                if (z4) {
                    i10 = i9;
                    Object[] PQeTSVc6 = PQeTSVc(c3kDDFvK32, max, max2, 30, i10, i172, i5, str, jFQRMx, z3, thArr2);
                    list2 = c3kDDFvK32;
                    if (PQeTSVc6 != null) {
                        return PQeTSVc6;
                    }
                } else {
                    list2 = c3kDDFvK32;
                    i10 = i9;
                }
                if (!gF9zmS42.isEmpty()) {
                    int i18 = i10;
                    Object[] PQeTSVc7 = PQeTSVc(gF9zmS42, max, max2, i18, i10, i172, i5, str, jFQRMx, z3, thArr2);
                    if (PQeTSVc7 != null) {
                        return PQeTSVc7;
                    }
                    if (z4) {
                        i10 = i18;
                        Object[] PQeTSVc8 = PQeTSVc(gF9zmS42, max, max2, 30, i10, i172, i5, str, jFQRMx, z3, thArr2);
                        gF9zmS42 = gF9zmS42;
                        if (PQeTSVc8 != null) {
                            return PQeTSVc8;
                        }
                    } else {
                        gF9zmS42 = gF9zmS42;
                        i10 = i18;
                    }
                }
                List list3 = list2;
                Object[] be1UVu82 = be1UVu8(gaELp, list3, max, max2, i10, i10, i172, i5, str, jFQRMx, thArr2);
                if (be1UVu82 != null) {
                    return be1UVu82;
                }
                if (z4) {
                    int i19 = i10;
                    i11 = max2;
                    i13 = max;
                    Object[] be1UVu83 = be1UVu8(gaELp, list3, i13, i11, 30, i19, i172, i5, str, jFQRMx, thArr2);
                    i10 = i19;
                    i12 = i172;
                    if (be1UVu83 != null) {
                        return be1UVu83;
                    }
                } else {
                    i11 = max2;
                    i12 = i172;
                    i13 = max;
                }
                if (!gF9zmS42.isEmpty()) {
                    i14 = i12;
                    ArrayList arrayList = gF9zmS42;
                    Object[] be1UVu84 = be1UVu8(gaELp, arrayList, i13, i11, i10, i10, i14, i5, str, jFQRMx, thArr2);
                    int i20 = i13;
                    int i21 = i11;
                    if (be1UVu84 != null) {
                        return be1UVu84;
                    }
                    if (!z4) {
                        i11 = i21;
                        i13 = i20;
                        be1UVu8 = be1UVu8(gaELp, list, i13, i11, i10, i10, i14, i5, str, jFQRMx, thArr2);
                        int i22 = i14;
                        if (be1UVu8 == null) {
                            return be1UVu8;
                        }
                        if (gF9zmS4.isEmpty()) {
                            i15 = i13;
                            i16 = i11;
                        } else {
                            Object[] be1UVu85 = be1UVu8(gaELp, gF9zmS4, i13, i11, i10, i10, i22, i5, str, jFQRMx, thArr2);
                            i15 = i13;
                            i16 = i11;
                            if (be1UVu85 != null) {
                                return be1UVu85;
                            }
                        }
                        throw new IllegalStateException("No encoder configuration accepted for " + i15 + 'x' + i16 + '@' + i10, thArr2[r17]);
                    }
                    int i23 = i10;
                    i11 = i21;
                    i13 = i20;
                    Object[] be1UVu86 = be1UVu8(gaELp, arrayList, i13, i11, 30, i23, i14, i5, str, jFQRMx, thArr2);
                    i10 = i23;
                    i12 = i14;
                    if (be1UVu86 != null) {
                        return be1UVu86;
                    }
                }
                i14 = i12;
                be1UVu8 = be1UVu8(gaELp, list, i13, i11, i10, i10, i14, i5, str, jFQRMx, thArr2);
                int i222 = i14;
                if (be1UVu8 == null) {
                }
            }
        }
        i9 = i8;
        PQeTSVc2 = PQeTSVc(c3kDDFvK32, max, max2, i9, i9, i172, i5, str, jFQRMx, z3, thArr2);
        if (PQeTSVc2 == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x0116, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean isEncoderOrMediaException(Throwable th) {
        String str;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            if (th == null || !linkedHashSet.add(th)) {
                break;
            }
            if ((th instanceof aE66pd) || (th instanceof MediaCodec.CodecException) || (th instanceof MediaCodec.CryptoException) || (th instanceof IOException)) {
                return true;
            }
            String message = th.getMessage();
            if (message != null) {
                str = message.toLowerCase(Locale.US);
                SpeIa36AK.UHRdfFZU(str, "toLowerCase(...)");
            } else {
                str = null;
            }
            if (str != null && (DtCPkAhvHS.RgszFzzQd(str, "mediacodec") || DtCPkAhvHS.RgszFzzQd(str, "mediamuxer") || DtCPkAhvHS.RgszFzzQd(str, "codec") || DtCPkAhvHS.RgszFzzQd(str, "encoder") || DtCPkAhvHS.RgszFzzQd(str, "muxer") || DtCPkAhvHS.RgszFzzQd(str, "inputsurface") || DtCPkAhvHS.RgszFzzQd(str, "pbuffer") || DtCPkAhvHS.RgszFzzQd(str, "glreadpixels") || DtCPkAhvHS.RgszFzzQd(str, "eglchooseconfig") || DtCPkAhvHS.RgszFzzQd(str, "eglcreatecontext") || DtCPkAhvHS.RgszFzzQd(str, "eglcreatewindowsurface") || DtCPkAhvHS.RgszFzzQd(str, "eglcreatepbuffersurface") || DtCPkAhvHS.RgszFzzQd(str, "eglmakecurrent") || DtCPkAhvHS.RgszFzzQd(str, "eglswapbuffers") || DtCPkAhvHS.RgszFzzQd(str, "enospc") || DtCPkAhvHS.RgszFzzQd(str, "no space left"))) {
                return true;
            }
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace != null) {
                int min = Math.min(stackTrace.length, 6);
                for (int i = 0; i < min; i++) {
                    String className = stackTrace[i].getClassName();
                    if (DtCPkAhvHS.Zzys6L4(className, "android.media.") || DtCPkAhvHS.Zzys6L4(className, "com.alluka.keyflawx.export.ExportCodecCompatHelper") || className.equals("GaELp") || className.equals("LGOwEirfL") || className.equals("aj514aF") || className.equals("bkAoTYPI") || className.equals("MR8tVFy") || className.equals("lv1")) {
                        return true;
                    }
                }
            }
            th = th.getCause();
        }
    }

    public static final yluye pickBestAvcEncoder() {
        ArrayList CGCJaHsiIM = CGCJaHsiIM("video/avc");
        if (!CGCJaHsiIM.isEmpty()) {
            int size = CGCJaHsiIM.size();
            int i = 0;
            GFbq7Igw4e gFbq7Igw4e = null;
            while (i < size) {
                Object obj = CGCJaHsiIM.get(i);
                i++;
                GFbq7Igw4e gFbq7Igw4e2 = (GFbq7Igw4e) obj;
                if (gFbq7Igw4e != null) {
                    boolean z = gFbq7Igw4e2.CGCJaHsiIM;
                    if (z == gFbq7Igw4e.CGCJaHsiIM) {
                        if (z) {
                            Locale locale = Locale.US;
                            String lowerCase = gFbq7Igw4e2.VjuiSz15.toLowerCase(locale);
                            SpeIa36AK.UHRdfFZU(lowerCase, "toLowerCase(...)");
                            boolean Zzys6L4 = DtCPkAhvHS.Zzys6L4(lowerCase, "omx.");
                            String lowerCase2 = gFbq7Igw4e.VjuiSz15.toLowerCase(locale);
                            SpeIa36AK.UHRdfFZU(lowerCase2, "toLowerCase(...)");
                            if (Zzys6L4 != DtCPkAhvHS.Zzys6L4(lowerCase2, "omx.")) {
                                if (Zzys6L4) {
                                }
                            }
                        }
                        long j = gFbq7Igw4e2.GKq38MfC;
                        long j2 = gFbq7Igw4e.GKq38MfC;
                        if (j >= j2 && j != j2) {
                        }
                    } else if (z) {
                    }
                }
                gFbq7Igw4e = gFbq7Igw4e2;
            }
            if (gFbq7Igw4e != null) {
                return new yluye(gFbq7Igw4e.VjuiSz15, gFbq7Igw4e.UHRdfFZU);
            }
        }
        return null;
    }

    public static final void releaseSession(GaELp gaELp) {
        LtaCxxfR ltaCxxfR;
        ExecutorService executorService;
        if (gaELp == null || (ltaCxxfR = (LtaCxxfR) VjuiSz15.remove(gaELp)) == null || (executorService = ltaCxxfR.w0KhwPmH4) == null) {
            return;
        }
        executorService.shutdownNow();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[LOOP:1: B:37:0x00c7->B:47:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[LOOP:2: B:59:0x0096->B:69:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final V7vwIWFGQ resolveForcedPlan(int i, int i2, yluye yluyeVar) {
        boolean isSizeSupported;
        boolean isSizeSupported2;
        boolean isSizeSupported3;
        boolean isSizeSupported4;
        int max = Math.max(2, i) & (-2);
        int max2 = Math.max(2, i2) & (-2);
        Object obj = yluyeVar != null ? yluyeVar.AAWjF6fH : null;
        MediaCodecInfo.VideoCapabilities videoCapabilities = obj instanceof MediaCodecInfo.VideoCapabilities ? (MediaCodecInfo.VideoCapabilities) obj : null;
        if (videoCapabilities != null) {
            try {
                isSizeSupported = videoCapabilities.isSizeSupported(max, max2);
            } catch (Throwable unused) {
            }
            if (!isSizeSupported) {
                return new V7vwIWFGQ(max, max2, max, max2, 0);
            }
            if (max != max2) {
                if (videoCapabilities != null) {
                    try {
                        isSizeSupported4 = videoCapabilities.isSizeSupported(max2, max);
                    } catch (Throwable unused2) {
                    }
                    if (isSizeSupported4) {
                        return new V7vwIWFGQ(max, max2, max2, max, 90);
                    }
                }
                isSizeSupported4 = false;
                if (isSizeSupported4) {
                }
            }
            ArrayList CGCJaHsiIM = CGCJaHsiIM("video/avc");
            ArrayList CGCJaHsiIM2 = CGCJaHsiIM("video/hevc");
            List<List> asList = Arrays.asList(gF9zmS4(CGCJaHsiIM, true), gF9zmS4(CGCJaHsiIM2, true), gF9zmS4(CGCJaHsiIM, false), gF9zmS4(CGCJaHsiIM2, false));
            SpeIa36AK.UHRdfFZU(asList, "asList(...)");
            for (List list : asList) {
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        MediaCodecInfo.VideoCapabilities videoCapabilities2 = ((GFbq7Igw4e) it.next()).UHRdfFZU;
                        if (videoCapabilities2 != null) {
                            try {
                                isSizeSupported2 = videoCapabilities2.isSizeSupported(max, max2);
                            } catch (Throwable unused3) {
                            }
                            if (!isSizeSupported2) {
                                return new V7vwIWFGQ(max, max2, max, max2, 0);
                            }
                        }
                        isSizeSupported2 = false;
                        if (!isSizeSupported2) {
                        }
                    }
                }
                if (max != max2 && (list == null || !list.isEmpty())) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        MediaCodecInfo.VideoCapabilities videoCapabilities3 = ((GFbq7Igw4e) it2.next()).UHRdfFZU;
                        if (videoCapabilities3 != null) {
                            try {
                                isSizeSupported3 = videoCapabilities3.isSizeSupported(max2, max);
                            } catch (Throwable unused4) {
                            }
                            if (!isSizeSupported3) {
                                return new V7vwIWFGQ(max, max2, max2, max, 90);
                            }
                        }
                        isSizeSupported3 = false;
                        if (!isSizeSupported3) {
                        }
                    }
                }
            }
            if (max < max2) {
                Iterator it3 = asList.iterator();
                while (it3.hasNext()) {
                    Iterator it4 = ((List) it3.next()).iterator();
                    while (it4.hasNext()) {
                        MediaCodecInfo.VideoCapabilities videoCapabilities4 = ((GFbq7Igw4e) it4.next()).UHRdfFZU;
                        if (videoCapabilities4 != null) {
                            try {
                                if (videoCapabilities4.getSupportedWidths().getUpper().intValue() >= max2 && videoCapabilities4.getSupportedHeights().getUpper().intValue() >= max) {
                                    return new V7vwIWFGQ(max, max2, max2, max, 90);
                                }
                            } catch (Throwable unused5) {
                                continue;
                            }
                        }
                    }
                }
            }
            return new V7vwIWFGQ(max, max2, max, max2, 0);
        }
        isSizeSupported = false;
        if (!isSizeSupported) {
        }
    }

    public static void sJLpDVHI(JFQRMx jFQRMx, String str, int i, boolean z, int i2, Integer num) {
        if (z) {
            Pt2NeN pt2NeN = i2 != 0 ? i2 != 1 ? Pt2NeN.QVd7WzeM : Pt2NeN.AAWjF6fH : Pt2NeN.ADIKda;
            if (i2 != 0) {
                num = null;
            }
            jFQRMx.ETXmI = new qdFvj(str, i, pt2NeN, num);
        }
    }

    public static final boolean shouldWrapAsEncoderException(Throwable th) {
        String str;
        if ((th instanceof aE66pd) || (th instanceof MediaCodec.CodecException)) {
            return false;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Throwable th2 = th; th2 != null && linkedHashSet.add(th2); th2 = th2.getCause()) {
            String message = th2.getMessage();
            if (message != null) {
                str = message.toLowerCase(Locale.US);
                SpeIa36AK.UHRdfFZU(str, "toLowerCase(...)");
            } else {
                str = null;
            }
            if (str != null && (DtCPkAhvHS.RgszFzzQd(str, "enospc") || DtCPkAhvHS.RgszFzzQd(str, "no space left"))) {
                return false;
            }
        }
        return isEncoderOrMediaException(th);
    }

    public static final void signalEndOfStream(GaELp gaELp) {
        if (gaELp == null) {
            return;
        }
        if (gaELp.UgSSdblux != null) {
            Object obj = gaELp.l844Z;
            MediaCodec mediaCodec = obj instanceof MediaCodec ? (MediaCodec) obj : null;
            if (mediaCodec != null) {
                mediaCodec.signalEndOfInputStream();
                return;
            }
            return;
        }
        LtaCxxfR ltaCxxfR = (LtaCxxfR) VjuiSz15.get(gaELp);
        if (ltaCxxfR == null || ltaCxxfR.rebHBOT7M) {
            return;
        }
        ltaCxxfR.rebHBOT7M = true;
        ltaCxxfR.VjuiSz15.queueInputBuffer(ltaCxxfR.GNJJJSAf(gaELp), 0, 0, ltaCxxfR.TmbWSdE, 4);
    }

    public static final boolean submitFrame(lv1 lv1Var, EGLSurface eGLSurface, GaELp gaELp, long j) {
        return submitFrameWithExporter(gaELp, lv1Var, eGLSurface, j);
    }

    public static final boolean submitFrameWithExporter(GaELp gaELp, lv1 lv1Var, EGLSurface eGLSurface, long j) {
        LtaCxxfR ltaCxxfR;
        LtaCxxfR ltaCxxfR2;
        Image image;
        int i;
        int i2;
        Image image2;
        MediaCodec mediaCodec;
        int i3;
        long j2;
        int i4;
        int i5;
        if (gaELp != null && gaELp.UgSSdblux != null) {
            Object obj = lv1Var.AAWjF6fH;
            SpeIa36AK.gF9zmS4(obj, "null cannot be cast to non-null type android.opengl.EGLDisplay");
            EGLDisplay eGLDisplay = (EGLDisplay) obj;
            EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j);
            return EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        }
        if (gaELp == null || (ltaCxxfR = (LtaCxxfR) VjuiSz15.get(gaELp)) == null) {
            throw new IllegalStateException("No ByteBuffer export session active on submitFrame");
        }
        long max = Math.max(0L, j / 1000);
        long j3 = ltaCxxfR.TmbWSdE;
        long j4 = max < j3 ? j3 : max;
        ltaCxxfR.TmbWSdE = j4;
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glFinish();
        int i6 = ltaCxxfR.GNJJJSAf;
        GLES20.glPixelStorei(3333, (i6 & 3) == 0 ? 4 : 1);
        ltaCxxfR.c3kDDFvK3.clear();
        GLES20.glReadPixels(0, 0, ltaCxxfR.GNJJJSAf, ltaCxxfR.CGCJaHsiIM, 6408, 5121, ltaCxxfR.c3kDDFvK3);
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            throw new IllegalStateException("glReadPixels failed during Pbuffer export: 0x" + Integer.toHexString(glGetError));
        }
        int i7 = ltaCxxfR.CGCJaHsiIM;
        int i8 = ltaCxxfR.PQeTSVc;
        if (i8 <= 1 || (r2 = ltaCxxfR.w0KhwPmH4) == null) {
            ltaCxxfR2 = ltaCxxfR;
            ltaCxxfR2.VjuiSz15(0, 0, i7 >>> 1);
        } else {
            int i9 = i7 >>> 1;
            final CountDownLatch countDownLatch = new CountDownLatch(i8);
            final AtomicReference atomicReference = new AtomicReference();
            final int i10 = 0;
            while (i10 < i8) {
                final int i11 = (i9 * i10) / i8;
                int i12 = i10 + 1;
                final int i13 = (i9 * i12) / i8;
                ExecutorService executorService = r2;
                final LtaCxxfR ltaCxxfR3 = ltaCxxfR;
                executorService.execute(new Runnable() { // from class: VRMJVJlBQ1
                    @Override // java.lang.Runnable
                    public final void run() {
                        LtaCxxfR ltaCxxfR4 = LtaCxxfR.this;
                        int i14 = i10;
                        int i15 = i11;
                        int i16 = i13;
                        AtomicReference atomicReference2 = atomicReference;
                        CountDownLatch countDownLatch2 = countDownLatch;
                        try {
                            ltaCxxfR4.VjuiSz15(i14, i15, i16);
                        } catch (Throwable th) {
                            do {
                                try {
                                    if (atomicReference2.compareAndSet(null, th)) {
                                        break;
                                    }
                                } finally {
                                    countDownLatch2.countDown();
                                }
                            } while (atomicReference2.get() == null);
                        }
                    }
                });
                ExecutorService executorService2 = executorService;
                ltaCxxfR = ltaCxxfR3;
                i10 = i12;
            }
            ltaCxxfR2 = ltaCxxfR;
            try {
                countDownLatch.await();
                Throwable th = (Throwable) atomicReference.get();
                if (th != null) {
                    throw new IllegalStateException("4K YUV conversion failed: " + th.getMessage(), th);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Interrupted during 4K YUV conversion", e);
            }
        }
        int GNJJJSAf = ltaCxxfR2.GNJJJSAf(gaELp);
        MediaCodec mediaCodec2 = ltaCxxfR2.VjuiSz15;
        try {
            image = mediaCodec2.getInputImage(GNJJJSAf);
        } catch (Throwable unused) {
            image = null;
        }
        Image image3 = image;
        int i14 = ltaCxxfR2.GKq38MfC;
        byte[] bArr = ltaCxxfR2.be1UVu8;
        byte[] bArr2 = ltaCxxfR2.IIZXRTC;
        byte[] bArr3 = ltaCxxfR2.sJLpDVHI;
        if (image3 == null) {
            ByteBuffer inputBuffer = mediaCodec2.getInputBuffer(GNJJJSAf);
            if (inputBuffer == null) {
                throw new IllegalStateException("Codec input buffer null for index " + GNJJJSAf);
            }
            inputBuffer.clear();
            int max2 = Math.max(i6, ltaCxxfR2.UHRdfFZU);
            int max3 = Math.max(i7, i14);
            int i15 = max2 * max3;
            int i16 = i6 >>> 1;
            int i17 = i7 >>> 1;
            if (max2 == i6) {
                inputBuffer.put(bArr3, 0, bArr3.length);
                for (int length = bArr3.length; length < i15 && inputBuffer.hasRemaining(); length++) {
                    inputBuffer.put((byte) 16);
                }
                i2 = max3;
                i = 0;
            } else {
                i = 0;
                i2 = max3;
                int i18 = 0;
                while (i18 < i7) {
                    int i19 = i18;
                    inputBuffer.position(i19 * max2);
                    inputBuffer.put(bArr3, i19 * i6, i6);
                    i18 = i19 + 1;
                }
                inputBuffer.position(Math.min(inputBuffer.limit(), i15));
            }
            if (ltaCxxfR2.gF9zmS4 == 21) {
                for (int i20 = i; i20 < i17; i20++) {
                    int i21 = i20 * i16;
                    inputBuffer.position((i20 * max2) + i15);
                    for (int i22 = i; i22 < i16; i22++) {
                        int i23 = i21 + i22;
                        inputBuffer.put(bArr2[i23]);
                        inputBuffer.put(bArr[i23]);
                    }
                }
                mediaCodec2.queueInputBuffer(GNJJJSAf, 0, Math.min(inputBuffer.capacity(), (max2 * (i2 >>> 1)) + i15), j4, 0);
                return true;
            }
            int max4 = Math.max(i16, max2 >>> 1);
            int i24 = (i2 >>> 1) * max4;
            for (int i25 = i; i25 < i17; i25++) {
                int i26 = i25 * max4;
                inputBuffer.position(i15 + i26);
                int i27 = i25 * i16;
                inputBuffer.put(bArr2, i27, i16);
                inputBuffer.position(i15 + i24 + i26);
                inputBuffer.put(bArr, i27, i16);
            }
            mediaCodec2.queueInputBuffer(GNJJJSAf, 0, Math.min(inputBuffer.capacity(), (i24 * 2) + i15), j4, 0);
            return true;
        }
        int i28 = ((i6 * i7) * 3) / 2;
        try {
            Image.Plane[] planes = image3.getPlanes();
            if (planes == null || planes.length < 3) {
                image2 = image3;
                mediaCodec = mediaCodec2;
                i3 = GNJJJSAf;
                j2 = j4;
            } else {
                Image.Plane plane = planes[0];
                Image.Plane plane2 = planes[1];
                Image.Plane plane3 = planes[2];
                ByteBuffer buffer = plane.getBuffer();
                ByteBuffer buffer2 = plane2.getBuffer();
                image2 = image3;
                try {
                    ByteBuffer buffer3 = plane3.getBuffer();
                    int rowStride = plane.getRowStride();
                    int rowStride2 = plane2.getRowStride();
                    mediaCodec = mediaCodec2;
                    int rowStride3 = plane3.getRowStride();
                    int pixelStride = plane2.getPixelStride();
                    i3 = GNJJJSAf;
                    int pixelStride2 = plane3.getPixelStride();
                    buffer.clear();
                    if (rowStride == i6) {
                        j2 = j4;
                        buffer.put(bArr3, 0, bArr3.length);
                    } else {
                        j2 = j4;
                        for (int i29 = 0; i29 < i7; i29++) {
                            buffer.position(i29 * rowStride);
                            buffer.put(bArr3, i29 * i6, i6);
                        }
                    }
                    int i30 = i6 >>> 1;
                    int i31 = i7 >>> 1;
                    buffer2.clear();
                    buffer3.clear();
                    if (pixelStride == 1 && pixelStride2 == 1) {
                        if (rowStride2 == i30 && rowStride3 == i30) {
                            buffer2.put(bArr2, 0, bArr2.length);
                            buffer3.put(bArr, 0, bArr.length);
                        } else {
                            for (int i32 = 0; i32 < i31; i32++) {
                                buffer2.position(i32 * rowStride2);
                                int i33 = i32 * i30;
                                buffer2.put(bArr2, i33, i30);
                                buffer3.position(i32 * rowStride3);
                                buffer3.put(bArr, i33, i30);
                            }
                        }
                        int max5 = Math.max(i6, rowStride);
                        int max6 = Math.max(i7, i14);
                        i4 = max5 * max6;
                        i5 = rowStride2 * (max6 >>> 1) * 2;
                    } else {
                        int i34 = 0;
                        while (i34 < i31) {
                            int i35 = i34 * i30;
                            int i36 = i34 * rowStride2;
                            int i37 = i34 * rowStride3;
                            int i38 = rowStride2;
                            int i39 = 0;
                            while (i39 < i30) {
                                int i40 = i39;
                                int i41 = i35 + i40;
                                buffer2.put((i39 * pixelStride) + i36, bArr2[i41]);
                                buffer3.put((i40 * pixelStride2) + i37, bArr[i41]);
                                i39 = i40 + 1;
                                i30 = i30;
                            }
                            i34++;
                            rowStride2 = i38;
                        }
                        int i42 = rowStride2;
                        int max7 = Math.max(i6, rowStride);
                        int max8 = Math.max(i7, i14);
                        i4 = max7 * max8;
                        i5 = i42 * (max8 >>> 1);
                    }
                    i28 = i5 + i4;
                } catch (Throwable th2) {
                    th = th2;
                    image2.close();
                    throw th;
                }
            }
            int i43 = i28;
            image2.close();
            mediaCodec.queueInputBuffer(i3, 0, i43, j2, 0);
            return true;
        } catch (Throwable th3) {
            th = th3;
            image2 = image3;
        }
    }
}
