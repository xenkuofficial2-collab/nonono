package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public abstract class MediaCodec_d52 {
    public static final HashMap f6rOkeW = new HashMap();

    public static MediaCodecInfo.CodecProfileLevel ezDzCv6(int i, int i2) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i;
        codecProfileLevel.level = i2;
        return codecProfileLevel;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r15 != false) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x014e A[Catch: all -> 0x0059, Exception -> 0x0153, TryCatch #1 {all -> 0x0059, Exception -> 0x005c, blocks: (B:4:0x0009, B:9:0x001a, B:16:0x002f, B:18:0x0041, B:20:0x0049, B:25:0x005f, B:27:0x0069, B:29:0x0073, B:39:0x0102, B:43:0x0126, B:50:0x0146, B:52:0x014e, B:53:0x015f, B:55:0x0168, B:57:0x018b, B:60:0x016c, B:62:0x017c, B:64:0x0184, B:65:0x0155, B:75:0x0193, B:76:0x01bf, B:31:0x007f, B:79:0x0082, B:81:0x008b, B:84:0x0097, B:86:0x009f, B:91:0x00ad, B:93:0x00b5, B:95:0x00bd, B:98:0x00c8, B:100:0x00d0, B:103:0x00db, B:105:0x00e3, B:108:0x00ee, B:110:0x00f6, B:116:0x01d2, B:117:0x01d5, B:119:0x01dd, B:120:0x01e9, B:122:0x01ef, B:124:0x01f7, B:126:0x0208, B:127:0x0211, B:132:0x021a, B:133:0x0221), top: B:3:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0168 A[Catch: all -> 0x0059, Exception -> 0x0153, TryCatch #1 {all -> 0x0059, Exception -> 0x005c, blocks: (B:4:0x0009, B:9:0x001a, B:16:0x002f, B:18:0x0041, B:20:0x0049, B:25:0x005f, B:27:0x0069, B:29:0x0073, B:39:0x0102, B:43:0x0126, B:50:0x0146, B:52:0x014e, B:53:0x015f, B:55:0x0168, B:57:0x018b, B:60:0x016c, B:62:0x017c, B:64:0x0184, B:65:0x0155, B:75:0x0193, B:76:0x01bf, B:31:0x007f, B:79:0x0082, B:81:0x008b, B:84:0x0097, B:86:0x009f, B:91:0x00ad, B:93:0x00b5, B:95:0x00bd, B:98:0x00c8, B:100:0x00d0, B:103:0x00db, B:105:0x00e3, B:108:0x00ee, B:110:0x00f6, B:116:0x01d2, B:117:0x01d5, B:119:0x01dd, B:120:0x01e9, B:122:0x01ef, B:124:0x01f7, B:126:0x0208, B:127:0x0211, B:132:0x021a, B:133:0x0221), top: B:3:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x018b A[Catch: all -> 0x0059, Exception -> 0x0153, TRY_LEAVE, TryCatch #1 {all -> 0x0059, Exception -> 0x005c, blocks: (B:4:0x0009, B:9:0x001a, B:16:0x002f, B:18:0x0041, B:20:0x0049, B:25:0x005f, B:27:0x0069, B:29:0x0073, B:39:0x0102, B:43:0x0126, B:50:0x0146, B:52:0x014e, B:53:0x015f, B:55:0x0168, B:57:0x018b, B:60:0x016c, B:62:0x017c, B:64:0x0184, B:65:0x0155, B:75:0x0193, B:76:0x01bf, B:31:0x007f, B:79:0x0082, B:81:0x008b, B:84:0x0097, B:86:0x009f, B:91:0x00ad, B:93:0x00b5, B:95:0x00bd, B:98:0x00c8, B:100:0x00d0, B:103:0x00db, B:105:0x00e3, B:108:0x00ee, B:110:0x00f6, B:116:0x01d2, B:117:0x01d5, B:119:0x01dd, B:120:0x01e9, B:122:0x01ef, B:124:0x01f7, B:126:0x0208, B:127:0x0211, B:132:0x021a, B:133:0x0221), top: B:3:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016c A[Catch: all -> 0x0059, Exception -> 0x0153, TryCatch #1 {all -> 0x0059, Exception -> 0x005c, blocks: (B:4:0x0009, B:9:0x001a, B:16:0x002f, B:18:0x0041, B:20:0x0049, B:25:0x005f, B:27:0x0069, B:29:0x0073, B:39:0x0102, B:43:0x0126, B:50:0x0146, B:52:0x014e, B:53:0x015f, B:55:0x0168, B:57:0x018b, B:60:0x016c, B:62:0x017c, B:64:0x0184, B:65:0x0155, B:75:0x0193, B:76:0x01bf, B:31:0x007f, B:79:0x0082, B:81:0x008b, B:84:0x0097, B:86:0x009f, B:91:0x00ad, B:93:0x00b5, B:95:0x00bd, B:98:0x00c8, B:100:0x00d0, B:103:0x00db, B:105:0x00e3, B:108:0x00ee, B:110:0x00f6, B:116:0x01d2, B:117:0x01d5, B:119:0x01dd, B:120:0x01e9, B:122:0x01ef, B:124:0x01f7, B:126:0x0208, B:127:0x0211, B:132:0x021a, B:133:0x0221), top: B:3:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0155 A[Catch: all -> 0x0059, Exception -> 0x0153, TryCatch #1 {all -> 0x0059, Exception -> 0x005c, blocks: (B:4:0x0009, B:9:0x001a, B:16:0x002f, B:18:0x0041, B:20:0x0049, B:25:0x005f, B:27:0x0069, B:29:0x0073, B:39:0x0102, B:43:0x0126, B:50:0x0146, B:52:0x014e, B:53:0x015f, B:55:0x0168, B:57:0x018b, B:60:0x016c, B:62:0x017c, B:64:0x0184, B:65:0x0155, B:75:0x0193, B:76:0x01bf, B:31:0x007f, B:79:0x0082, B:81:0x008b, B:84:0x0097, B:86:0x009f, B:91:0x00ad, B:93:0x00b5, B:95:0x00bd, B:98:0x00c8, B:100:0x00d0, B:103:0x00db, B:105:0x00e3, B:108:0x00ee, B:110:0x00f6, B:116:0x01d2, B:117:0x01d5, B:119:0x01dd, B:120:0x01e9, B:122:0x01ef, B:124:0x01f7, B:126:0x0208, B:127:0x0211, B:132:0x021a, B:133:0x0221), top: B:3:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized List f6rOkeW(String str, boolean Ads_z, boolean z2) {
        String str2;
        MediaCodecInfo[] mediaCodecInfoArr;
        boolean z3;
        boolean Ads_z4;
        int i;
        int i2;
        int i3;
        boolean isAlias;
        synchronized (MediaCodec_d52.class) {
            try {
                a52 a52Var = new a52(str, Ads_z, z2);
                HashMap hashMap = f6rOkeW;
                List list = (List) hashMap.get(a52Var);
                if (list != null) {
                    return list;
                }
                int i4 = (Ads_z || z2 || str.equals("video/mv-hevc")) ? 1 : 0;
                ArrayList arrayList = new ArrayList();
                MediaCodecInfo[] codecInfos = new MediaCodecList(i4).getCodecInfos();
                int length = codecInfos.length;
                int i5 = 0;
                while (i5 < length) {
                    MediaCodecInfo mediaCodecInfo = codecInfos[i5];
                    if (Build.VERSION.SDK_INT >= 29) {
                        isAlias = mediaCodecInfo.isAlias();
                    }
                    String name = mediaCodecInfo.getName();
                    if (!mediaCodecInfo.isEncoder()) {
                        String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                        int length2 = supportedTypes.length;
                        int i6 = 0;
                        while (true) {
                            if (i6 < length2) {
                                int i7 = i6;
                                str2 = supportedTypes[i7];
                                if (str2.equalsIgnoreCase(str)) {
                                    break;
                                }
                                i6 = i7 + 1;
                            } else {
                                if (str.equals("video/dolby-vision")) {
                                    if ("OMX.MS.HEVCDV.Decoder".equals(name)) {
                                        str2 = "video/hevcdv";
                                    } else {
                                        if (!"OMX.RTK.video.decoder".equals(name)) {
                                            if ("OMX.realtek.video.decoder.tunneled".equals(name)) {
                                            }
                                            str2 = null;
                                        }
                                        str2 = "video/dv_hevc";
                                    }
                                } else if (str.equals("video/mv-hevc")) {
                                    if ("c2.qti.mvhevc.decoder".equals(name) || "c2.qti.mvhevc.decoder.secure".equals(name)) {
                                        str2 = "video/x-mvhevc";
                                    }
                                    str2 = null;
                                } else if (str.equals("audio/alac") && "OMX.lge.alac.decoder".equals(name)) {
                                    str2 = "audio/x-Ads_lg-alac";
                                } else if (str.equals("audio/flac") && "OMX.lge.flac.decoder".equals(name)) {
                                    str2 = "audio/x-Ads_lg-flac";
                                } else {
                                    if (str.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(name)) {
                                        str2 = "audio/Ads_lg-ac3";
                                    }
                                    str2 = null;
                                }
                                i5 = i3 + 1;
                                codecInfos = mediaCodecInfoArr;
                                length = i;
                            }
                        }
                        if (str2 != null) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str2);
                                boolean isFeatureSupported = capabilitiesForType.isFeatureSupported("tunneled-playback");
                                mediaCodecInfoArr = codecInfos;
                                boolean isFeatureRequired = capabilitiesForType.isFeatureRequired("tunneled-playback");
                                if (a52Var.ezDzCv6) {
                                    if (!isFeatureSupported) {
                                    }
                                    boolean isFeatureSupported2 = capabilitiesForType.isFeatureSupported("secure-playback");
                                    boolean isFeatureRequired2 = capabilitiesForType.isFeatureRequired("secure-playback");
                                    z3 = a52Var.whjgU;
                                    if (!z3) {
                                    }
                                    if (z3) {
                                    }
                                    i = length;
                                    i2 = Build.VERSION.SDK_INT;
                                    i3 = i5;
                                    if (i2 < 29) {
                                    }
                                    l844Z(mediaCodecInfo, str);
                                    if (i2 < 29) {
                                    }
                                    if (z3 != Ads_z4) {
                                    }
                                } else if (!isFeatureRequired) {
                                    boolean isFeatureSupported22 = capabilitiesForType.isFeatureSupported("secure-playback");
                                    boolean isFeatureRequired22 = capabilitiesForType.isFeatureRequired("secure-playback");
                                    z3 = a52Var.whjgU;
                                    if (!z3 || !isFeatureRequired22) {
                                        if (z3) {
                                            Ads_z4 = isFeatureSupported22;
                                        } else if (isFeatureSupported22) {
                                            Ads_z4 = true;
                                        }
                                        i = length;
                                        i2 = Build.VERSION.SDK_INT;
                                        i3 = i5;
                                        boolean isHardwareAccelerated = i2 < 29 ? mediaCodecInfo.isHardwareAccelerated() : !l844Z(mediaCodecInfo, str);
                                        l844Z(mediaCodecInfo, str);
                                        if (i2 < 29) {
                                            mediaCodecInfo.isVendor();
                                        } else {
                                            String tGbU5au = EffectDef_p54LN8d.tGbU5au(mediaCodecInfo.getName());
                                            if (!tGbU5au.startsWith("omx.google.") && !tGbU5au.startsWith("c2.android.")) {
                                                tGbU5au.startsWith("c2.google.");
                                            }
                                        }
                                        if (z3 != Ads_z4) {
                                            arrayList.add(MediaCodec_u42.f6rOkeW(name, str, str2, capabilitiesForType, isHardwareAccelerated));
                                        }
                                    }
                                }
                                i5 = i3 + 1;
                                codecInfos = mediaCodecInfoArr;
                                length = i;
                            } catch (Exception e) {
                                StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 24 + str2.length() + 1);
                                sb.append("Failed to query codec ");
                                sb.append(name);
                                sb.append(" (");
                                sb.append(str2);
                                sb.append(")");
                                EffectDef_ZbzY8.A05T2PMh(sb.toString());
                                throw e;
                            }
                        } else {
                            mediaCodecInfoArr = codecInfos;
                        }
                        i = length;
                        i3 = i5;
                        i5 = i3 + 1;
                        codecInfos = mediaCodecInfoArr;
                        length = i;
                    }
                    mediaCodecInfoArr = codecInfos;
                    i = length;
                    i3 = i5;
                    i5 = i3 + 1;
                    codecInfos = mediaCodecInfoArr;
                    length = i;
                }
                if (Ads_z) {
                    arrayList.isEmpty();
                }
                if ("audio/raw".equals(str)) {
                    Collections.sort(arrayList, new pLeqNID(21, jz1.ETXmI));
                }
                if (Build.VERSION.SDK_INT < 32 && arrayList.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((MediaCodec_u42) arrayList.get(0)).f6rOkeW)) {
                    arrayList.add((MediaCodec_u42) arrayList.remove(0));
                }
                h41 O6GpiiET = h41.O6GpiiET(arrayList);
                hashMap.put(a52Var, O6GpiiET);
                return O6GpiiET;
            } catch (Exception e2) {
                throw new b52("Failed to query underlying media codecs", e2);
            } finally {
            }
        }
    }

    public static boolean l844Z(MediaCodecInfo mediaCodecInfo, String str) {
        boolean isSoftwareOnly;
        if (Build.VERSION.SDK_INT >= 29) {
            isSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
            return isSoftwareOnly;
        }
        if (n.f6rOkeW(str)) {
            return true;
        }
        String tGbU5au = EffectDef_p54LN8d.tGbU5au(mediaCodecInfo.getName());
        if (tGbU5au.startsWith("arc.")) {
            return false;
        }
        if (tGbU5au.startsWith("omx.google.") || tGbU5au.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((tGbU5au.startsWith("omx.sec.") && tGbU5au.contains(".sw.")) || tGbU5au.equals("omx.qcom.video.decoder.hevcswvdec") || tGbU5au.startsWith("c2.android.") || tGbU5au.startsWith("c2.google.")) {
            return true;
        }
        return (tGbU5au.startsWith("omx.") || tGbU5au.startsWith("c2.")) ? false : true;
    }

    public static String ul9uLJUM(i42 i42Var) {
        g50 ul9uLJUM;
        boolean Ads_z;
        String str = i42Var.wZgCypW;
        if ("audio/eac3-joc".equals(str)) {
            if (Objects.equals(Build.MANUFACTURER, "Google")) {
                return null;
            }
            return "audio/eac3";
        }
        if ("audio/vnd.dts.hd".equals(str) || "audio/vnd.dts.uhd;profile=Ads_p2".equals(str)) {
            return "audio/vnd.dts";
        }
        if ("video/dolby-vision".equals(str) && (ul9uLJUM = q50.ul9uLJUM(i42Var)) != null && (Ads_z = ul9uLJUM.whjgU)) {
            PoseTrack_ATPsxy9L.QsFrG(Ads_z);
            int i = ul9uLJUM.f6rOkeW;
            if (i == 16 || i == 256) {
                return "video/hevc";
            }
            if (i == 512) {
                return "video/avc";
            }
            if (i == 1024) {
                ak1 ak1Var = i42Var.rDKpR1;
                if (ak1Var != null && ak1Var.ezDzCv6 == 6 && ak1Var.whjgU == 1) {
                    return null;
                }
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    public static l51 whjgU(iz1 iz1Var, i42 i42Var, boolean Ads_z, boolean z2) {
        String str = i42Var.wZgCypW;
        iz1Var.getClass();
        List f6rOkeW2 = f6rOkeW(str, Ads_z, z2);
        String ul9uLJUM = ul9uLJUM(i42Var);
        Iterable f6rOkeW3 = ul9uLJUM == null ? l51.yzolvGg : f6rOkeW(ul9uLJUM, Ads_z, z2);
        d41 d41Var = h41.AAWjF6fH;
        c41 c41Var = new c41(4);
        c41Var.whjgU(f6rOkeW2);
        c41Var.whjgU(f6rOkeW3);
        return c41Var.UgSSdblux();
    }
}
