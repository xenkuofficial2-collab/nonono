package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class MediaCodec_DL0F56nYJ {
    public static volatile int whjgU;
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8("video/avc", "video/hevc");
    public static final ConcurrentHashMap ezDzCv6 = new ConcurrentHashMap();

    public static ArrayList ezDzCv6(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h47n5q h47n5qVar = (h47n5q) obj;
            if (h47n5qVar.whjgU && !T2AXuk0.BeCsUfuE(h47n5qVar.f6rOkeW, ".secure", false)) {
                arrayList2.add(obj);
            }
        }
        List pKfbhz1 = BVWVeKmIb.pKfbhz1(arrayList2, new Z7Ehm3(12));
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(pKfbhz1, 10));
        Iterator it = pKfbhz1.iterator();
        while (it.hasNext()) {
            arrayList3.add(((h47n5q) it.next()).f6rOkeW);
        }
        return arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean f6rOkeW(String str) {
        Boolean valueOf;
        MediaCodecInfo mediaCodecInfo;
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        ConcurrentHashMap concurrentHashMap = ezDzCv6;
        Object obj = concurrentHashMap.get(lowerCase);
        if (obj == null) {
            boolean Ads_z = true;
            try {
                MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                codecInfos.getClass();
                int length = codecInfos.length;
                int i = 0;
                loop0: while (true) {
                    if (i >= length) {
                        mediaCodecInfo = null;
                        break;
                    }
                    mediaCodecInfo = codecInfos[i];
                    if (!mediaCodecInfo.isEncoder()) {
                        String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                        supportedTypes.getClass();
                        for (String str2 : supportedTypes) {
                            if (T2AXuk0.HyZdy(str2, str, true)) {
                                break loop0;
                            }
                        }
                    }
                    i++;
                }
            } catch (Exception unused) {
            }
            if (mediaCodecInfo == null) {
                valueOf = Boolean.FALSE;
                Object putIfAbsent = concurrentHashMap.putIfAbsent(lowerCase, valueOf);
                obj = putIfAbsent != null ? valueOf : putIfAbsent;
            } else {
                if (Build.VERSION.SDK_INT >= 29) {
                    Ads_z = mediaCodecInfo.isHardwareAccelerated();
                } else {
                    String name = mediaCodecInfo.getName();
                    name.getClass();
                    if (name.startsWith("OMX.google.") || name.startsWith("c2.android.")) {
                        Ads_z = false;
                    }
                }
                valueOf = Boolean.valueOf(Ads_z);
                Object putIfAbsent2 = concurrentHashMap.putIfAbsent(lowerCase, valueOf);
                if (putIfAbsent2 != null) {
                }
            }
        }
        return ((Boolean) obj).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x007a, code lost:
    
        if (r10 == Integer.MAX_VALUE) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int ul9uLJUM(Context context, int i) {
        boolean Ads_z;
        int i2;
        long j;
        int min;
        int i3;
        MediaCodecInfo mediaCodecInfo;
        int maxSupportedInstances;
        context.getClass();
        int i4 = whjgU;
        Integer valueOf = Integer.valueOf(i4);
        if (i4 <= 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            min = valueOf.intValue();
            i3 = 2;
        } else {
            Ads_z = true;
            try {
                int i5 = 0;
                MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                i2 = Integer.MAX_VALUE;
                for (String str : f6rOkeW) {
                    codecInfos.getClass();
                    int length = codecInfos.length;
                    int i6 = i5;
                    while (true) {
                        if (i6 >= length) {
                            mediaCodecInfo = null;
                            break;
                        }
                        mediaCodecInfo = codecInfos[i6];
                        if (!mediaCodecInfo.isEncoder()) {
                            String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                            supportedTypes.getClass();
                            int length2 = supportedTypes.length;
                            while (i5 < length2) {
                                if (T2AXuk0.HyZdy(supportedTypes[i5], str, true)) {
                                    break;
                                }
                                i5++;
                            }
                        }
                        i6++;
                        i5 = 0;
                    }
                    if (mediaCodecInfo != null && (maxSupportedInstances = mediaCodecInfo.getCapabilitiesForType(str).getMaxSupportedInstances()) > 0) {
                        i2 = Math.min(i2, maxSupportedInstances);
                    }
                    i5 = 0;
                }
            } catch (Exception unused) {
            }
        }
        int i7 = min - i;
        return i7 < i3 ? i3 : i7;
        min = Math.min(i2, Math.min((!Ads_z && j >= 3072) ? j >= 4608 ? 3 : j < 6144 ? 6 : 8 : 2, 8));
        i3 = 2;
        if (min < 2) {
            min = 2;
        }
        whjgU = min;
        int i72 = min - i;
        if (i72 < i3) {
        }
        try {
            Object systemService = context.getSystemService("activity");
            systemService.getClass();
            Ads_z = ((ActivityManager) systemService).isLowRamDevice();
        } catch (Exception unused2) {
        }
        if (Ads_z) {
            min = Math.min(i2, Math.min((!Ads_z && j >= 3072) ? j >= 4608 ? 3 : j < 6144 ? 6 : 8 : 2, 8));
            i3 = 2;
            if (min < 2) {
            }
            whjgU = min;
            int i722 = min - i;
            if (i722 < i3) {
            }
        }
        min = Math.min(i2, Math.min((!Ads_z && j >= 3072) ? j >= 4608 ? 3 : j < 6144 ? 6 : 8 : 2, 8));
        i3 = 2;
        if (min < 2) {
        }
        whjgU = min;
        int i7222 = min - i;
        if (i7222 < i3) {
        }
        i2 = 8;
        try {
            Object systemService2 = context.getSystemService("activity");
            systemService2.getClass();
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService2).getMemoryInfo(memoryInfo);
            j = memoryInfo.totalMem / 1048576;
        } catch (Exception unused3) {
            j = 0;
        }
        Object systemService3 = context.getSystemService("activity");
        systemService3.getClass();
        Ads_z = ((ActivityManager) systemService3).isLowRamDevice();
        min = Math.min(i2, Math.min((!Ads_z && j >= 3072) ? j >= 4608 ? 3 : j < 6144 ? 6 : 8 : 2, 8));
        i3 = 2;
        if (min < 2) {
        }
        whjgU = min;
        int i72222 = min - i;
        if (i72222 < i3) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:29|(7:31|32|33|(3:35|36|37)(1:46)|38|(1:40)(1:42)|41)|50|32|33|(0)(0)|38|(0)(0)|41) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0099, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x007c, code lost:
    
        if (r7.startsWith("c2.android.") == false) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00b6 A[Catch: Exception -> 0x00c2, TryCatch #2 {Exception -> 0x00c2, blocks: (B:2:0x0000, B:4:0x0018, B:8:0x00b6, B:10:0x00b9, B:12:0x0027, B:15:0x0033, B:24:0x004e, B:27:0x0055, B:29:0x005e, B:38:0x00a2, B:41:0x00a9, B:45:0x009c, B:51:0x0067, B:53:0x0076, B:17:0x003e, B:58:0x00bd), top: B:1:0x0000 }] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r10v5, types: [DataModel_QTFpCLH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List whjgU(int i, int i2, String str) {
        boolean Ads_z;
        String str2;
        h47n5q qTFpCLH;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        boolean isHardwareAccelerated;
        boolean isAlias;
        try {
            int i3 = Build.VERSION.SDK_INT;
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            codecInfos.getClass();
            ArrayList arrayList = new ArrayList();
            for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                h47n5q h47n5qVar = null;
                if (!mediaCodecInfo.isEncoder()) {
                    String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                    supportedTypes.getClass();
                    int length = supportedTypes.length;
                    int i4 = 0;
                    while (true) {
                        Ads_z = true;
                        if (i4 >= length) {
                            str2 = null;
                            break;
                        }
                        str2 = supportedTypes[i4];
                        if (T2AXuk0.HyZdy(str2, str, true)) {
                            break;
                        }
                        i4++;
                    }
                    if (str2 != null) {
                        if (i3 >= 29) {
                            isAlias = mediaCodecInfo.isAlias();
                            if (isAlias) {
                            }
                        }
                        String name = mediaCodecInfo.getName();
                        name.getClass();
                        if (i3 >= 29) {
                            isHardwareAccelerated = mediaCodecInfo.isHardwareAccelerated();
                            if (!isHardwareAccelerated) {
                                videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str2).getVideoCapabilities();
                                if (videoCapabilities != null) {
                                    try {
                                        qTFpCLH = Boolean.valueOf(videoCapabilities.isSizeSupported(i, i2));
                                    } catch (Throwable th) {
                                        th = th;
                                        qTFpCLH = new DataModel_QTFpCLH(th);
                                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                        }
                                        h47n5qVar = new h47n5q(name, Ads_z, EffectDef_kpF3wsvz.efpUr(h47n5qVar, Boolean.TRUE));
                                        if (h47n5qVar == null) {
                                        }
                                    }
                                } else {
                                    qTFpCLH = null;
                                }
                                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                    h47n5qVar = qTFpCLH;
                                }
                                h47n5qVar = new h47n5q(name, Ads_z, EffectDef_kpF3wsvz.efpUr(h47n5qVar, Boolean.TRUE));
                            }
                            Ads_z = false;
                            videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str2).getVideoCapabilities();
                            if (videoCapabilities != null) {
                            }
                            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                            }
                            h47n5qVar = new h47n5q(name, Ads_z, EffectDef_kpF3wsvz.efpUr(h47n5qVar, Boolean.TRUE));
                        } else {
                            String name2 = mediaCodecInfo.getName();
                            name2.getClass();
                            if (!name2.startsWith("OMX.google.")) {
                            }
                            videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str2).getVideoCapabilities();
                            if (videoCapabilities != null) {
                            }
                            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                            }
                            h47n5qVar = new h47n5q(name, Ads_z, EffectDef_kpF3wsvz.efpUr(h47n5qVar, Boolean.TRUE));
                        }
                    }
                }
                if (h47n5qVar == null) {
                    arrayList.add(h47n5qVar);
                }
            }
            return ezDzCv6(arrayList);
        } catch (Exception unused) {
            return iSrlW8ZYG.ADIKda;
        }
    }
}
