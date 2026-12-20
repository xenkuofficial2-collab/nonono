package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class MediaCodec_u42 {
    public static final t21 yzolvGg = PoseTrack_RG1xsfDXV.wG8XtF(lz1.QVd7WzeM);
    public int AAWjF6fH;
    public final boolean ADIKda;
    public float ETXmI;
    public final boolean HFMOOd6dn;
    public int QVd7WzeM;
    public final boolean UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final boolean l844Z;
    public final boolean pCMOplmOO;
    public final MediaCodecInfo.CodecCapabilities ul9uLJUM;
    public final String whjgU;

    public MediaCodec_u42(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean Ads_z, boolean z2, boolean z3, boolean Ads_z4) {
        str.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
        this.ul9uLJUM = codecCapabilities;
        this.HFMOOd6dn = Ads_z;
        this.l844Z = z2;
        this.UgSSdblux = z3;
        this.pCMOplmOO = Ads_z4;
        this.ADIKda = n.whjgU(str2);
        this.ETXmI = -3.4028235E38f;
        this.AAWjF6fH = -1;
        this.QVd7WzeM = -1;
    }

    public static boolean AAWjF6fH(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point pCMOplmOO = pCMOplmOO(videoCapabilities, i, i2);
        int i3 = pCMOplmOO.x;
        int i4 = pCMOplmOO.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        double floor = Math.floor(d);
        if (!videoCapabilities.areSizeAndRateSupported(i3, i4, floor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i3, i4);
        return achievableFrameRatesFor == null || floor <= achievableFrameRatesFor.getUpper().doubleValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (r1.equals("Fairphone") == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MediaCodec_u42 f6rOkeW(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean Ads_z) {
        String str4;
        String str5;
        MediaCodecInfo.CodecCapabilities codecCapabilities2;
        boolean z2;
        boolean z3;
        String str6;
        boolean isFeatureSupported = codecCapabilities.isFeatureSupported("adaptive-playback");
        codecCapabilities.isFeatureSupported("tunneled-playback");
        boolean isFeatureSupported2 = codecCapabilities.isFeatureSupported("secure-playback");
        if (Build.VERSION.SDK_INT >= 35 && codecCapabilities.isFeatureSupported("detached-surface")) {
            Integer num = (Integer) yzolvGg.mo308f6rOkeW();
            if (num != null && num.intValue() <= 202604) {
                String str7 = Build.MANUFACTURER;
                if (!str7.equals("Xiaomi")) {
                    if (!str7.equals("OPPO")) {
                        if (!str7.equals("realme")) {
                            if (!str7.equals("motorola")) {
                                if (!str7.equals("LENOVO")) {
                                }
                            }
                        }
                    }
                }
            }
            str4 = str;
            str6 = str3;
            codecCapabilities2 = codecCapabilities;
            z2 = Ads_z;
            z3 = true;
            str5 = str2;
            return new MediaCodec_u42(str4, str5, str6, codecCapabilities2, z2, isFeatureSupported, isFeatureSupported2, z3);
        }
        str4 = str;
        str5 = str2;
        codecCapabilities2 = codecCapabilities;
        z2 = Ads_z;
        z3 = false;
        str6 = str3;
        return new MediaCodec_u42(str4, str5, str6, codecCapabilities2, z2, isFeatureSupported, isFeatureSupported2, z3);
    }

    public static Point pCMOplmOO(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        String str = to0.f6rOkeW;
        return new Point((((i + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i2 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    public final void ADIKda(String str) {
        String str2 = to0.f6rOkeW;
        String str3 = this.whjgU;
        int length = String.valueOf(str3).length();
        int length2 = String.valueOf(str2).length();
        int length3 = str.length() + 14;
        String str4 = this.f6rOkeW;
        StringBuilder sb = new StringBuilder(str4.length() + length3 + 2 + length + 3 + length2 + 1);
        x81uH1X.O6GpiiET(sb, "NoSupport [", str, "] [", str4);
        x81uH1X.O6GpiiET(sb, ", ", str3, "] [", str2);
        sb.append("]");
        EffectDef_ZbzY8.w1oFEcp8(sb.toString());
    }

    public final boolean HFMOOd6dn(i42 i42Var) {
        return (Objects.equals(i42Var.wZgCypW, "audio/flac") && i42Var.BeCsUfuE == 22 && Build.VERSION.SDK_INT < 34 && this.f6rOkeW.equals("c2.android.flac.decoder")) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
    
        if (r5.equals("video/hevc") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008c, code lost:
    
        r0 = 0;
        r7 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        if (r5.equals("video/av01") != false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean UgSSdblux(Context context, i42 i42Var, boolean Ads_z) {
        g50 ul9uLJUM = q50.ul9uLJUM(i42Var);
        String str = i42Var.wZgCypW;
        String str2 = this.ezDzCv6;
        if (str != null && str.equals("video/mv-hevc")) {
            String pCMOplmOO = n.pCMOplmOO(str2);
            if (!pCMOplmOO.equals("video/mv-hevc")) {
                if (pCMOplmOO.equals("video/hevc")) {
                    HashMap hashMap = MediaCodec_d52.f6rOkeW;
                    String IlzY9q = Timeline_vOY1MgJ.IlzY9q(i42Var.qLct9R1Ik);
                    if (IlzY9q == null) {
                        ul9uLJUM = null;
                    } else {
                        String trim = IlzY9q.trim();
                        String str3 = to0.f6rOkeW;
                        ul9uLJUM = q50.l844Z(IlzY9q, trim.split("\\.", -1), i42Var.rDKpR1);
                    }
                }
            }
            return true;
        }
        if (ul9uLJUM != null) {
            boolean z2 = ul9uLJUM.whjgU;
            if (!z2) {
                return false;
            }
            PoseTrack_ATPsxy9L.QsFrG(z2);
            int i = ul9uLJUM.f6rOkeW;
            PoseTrack_ATPsxy9L.QsFrG(z2);
            int i2 = ul9uLJUM.ezDzCv6;
            boolean equals = "video/dolby-vision".equals(str);
            String str4 = this.whjgU;
            int i3 = 8;
            if (equals) {
                int hashCode = str4.hashCode();
                if (hashCode != -1662735862) {
                    if (hashCode != -1662541442) {
                        if (hashCode == 1331836730 && str4.equals("video/avc")) {
                            i2 = 0;
                            i = 8;
                        }
                    }
                }
            }
            if (this.ADIKda || str4.equals("audio/ac4") || i == 42) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.ul9uLJUM;
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = codecCapabilities.profileLevels;
                if (codecProfileLevelArr == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                if (str4.equals("audio/ac4") && codecProfileLevelArr.length == 0) {
                    MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities != null && audioCapabilities.getMaxInputChannelCount() > 18) {
                        i3 = 16;
                    }
                    codecProfileLevelArr = context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? new MediaCodecInfo.CodecProfileLevel[]{MediaCodec_d52.ezDzCv6(1026, i3)} : new MediaCodecInfo.CodecProfileLevel[]{MediaCodec_d52.ezDzCv6(257, i3), MediaCodec_d52.ezDzCv6(513, i3), MediaCodec_d52.ezDzCv6(514, i3), MediaCodec_d52.ezDzCv6(1026, i3), MediaCodec_d52.ezDzCv6(1028, i3)};
                }
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                    if (codecProfileLevel.profile == i && (codecProfileLevel.level >= i2 || !Ads_z)) {
                        HashSet hashSet = rLT2732.f6rOkeW;
                        if ("video/hevc".equals(str4) && i == 2) {
                            String str5 = Build.DEVICE;
                            if (!"sailfish".equals(str5) && !"marlin".equals(str5)) {
                            }
                        }
                    }
                }
                String str6 = i42Var.QVd7WzeM;
                ADIKda(x81uH1X.wZgCypW(new StringBuilder(str2.length() + String.valueOf(str6).length() + 22), "codec.profileLevel, ", str6, ", ", str2));
                return false;
            }
        }
        return true;
    }

    public final boolean ezDzCv6(i42 i42Var) {
        boolean Ads_z;
        if (this.ADIKda) {
            return this.l844Z;
        }
        g50 ul9uLJUM = q50.ul9uLJUM(i42Var);
        if (ul9uLJUM == null || !(Ads_z = ul9uLJUM.whjgU)) {
            return false;
        }
        PoseTrack_ATPsxy9L.QsFrG(Ads_z);
        return ul9uLJUM.f6rOkeW == 42;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        r3 = r0.getSupportedPerformancePoints();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r2 == false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l844Z(double d, int i, int i2) {
        char c;
        Boolean bool;
        List supportedPerformancePoints;
        boolean Ads_z;
        boolean covers;
        MediaCodecInfo.VideoCapabilities videoCapabilities = this.ul9uLJUM.getVideoCapabilities();
        if (videoCapabilities == null) {
            ADIKda("sizeAndRate.vCaps");
            return false;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            if (i3 >= 29 && (((bool = MediaCodec_L8WylxF6.HFMOOd6dn) == null || !bool.booleanValue()) && supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty())) {
                MediaCodecInfo.VideoCapabilities.PerformancePoint ADIKda = MediaCodec_glQZ3n.ADIKda(i, i2, (int) d);
                int i4 = 0;
                while (true) {
                    if (i4 >= supportedPerformancePoints.size()) {
                        c = 1;
                        break;
                    }
                    covers = MediaCodec_glQZ3n.AAWjF6fH(supportedPerformancePoints.get(i4)).covers(ADIKda);
                    if (covers) {
                        c = 2;
                        break;
                    }
                    i4++;
                }
                if (c == 1 && MediaCodec_L8WylxF6.HFMOOd6dn == null) {
                    if (i3 < 37) {
                        int O6GpiiET = EffectDef_t4HKSl2w.O6GpiiET(true);
                        if (i3 < 35 ? EffectDef_t4HKSl2w.O6GpiiET(false) != 2 || O6GpiiET == 1 : O6GpiiET == 1) {
                            Ads_z = true;
                            MediaCodec_L8WylxF6.HFMOOd6dn = Boolean.valueOf(Ads_z);
                        }
                    }
                    Ads_z = false;
                    MediaCodec_L8WylxF6.HFMOOd6dn = Boolean.valueOf(Ads_z);
                }
                if (c != 2) {
                    if (c == 1) {
                        StringBuilder sb = new StringBuilder(cJndfciT.efpUr(String.valueOf(i).length() + 20, 1, String.valueOf(i2)) + String.valueOf(d).length());
                        cJndfciT.O6GpiiET(i, i2, "sizeAndRate.cover, ", "x", sb);
                        sb.append("@");
                        sb.append(d);
                        ADIKda(sb.toString());
                        return false;
                    }
                }
                return true;
            }
            c = 0;
            if (c != 2) {
            }
            return true;
        }
        if (!AAWjF6fH(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                HashSet hashSet = rLT2732.f6rOkeW;
                String str = this.f6rOkeW;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && AAWjF6fH(videoCapabilities, i2, i, d)) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + np0.ezDzCv6(i, 22) + 1 + String.valueOf(d).length());
                    cJndfciT.O6GpiiET(i, i2, "sizeAndRate.rotated, ", "x", sb2);
                    sb2.append("@");
                    sb2.append(d);
                    String sb3 = sb2.toString();
                    int length = str.length();
                    String str2 = to0.f6rOkeW;
                    String str3 = this.whjgU;
                    StringBuilder sb4 = new StringBuilder(sb3.length() + 19 + length + 2 + String.valueOf(str3).length() + 3 + String.valueOf(str2).length() + 1);
                    sb4.append("AssumedSupport [");
                    sb4.append(sb3);
                    sb4.append("] [");
                    sb4.append(str);
                    x81uH1X.O6GpiiET(sb4, ", ", str3, "] [", str2);
                    sb4.append("]");
                    EffectDef_ZbzY8.w1oFEcp8(sb4.toString());
                    return true;
                }
            }
            StringBuilder sb5 = new StringBuilder(String.valueOf(i2).length() + np0.ezDzCv6(i, 22) + 1 + String.valueOf(d).length());
            cJndfciT.O6GpiiET(i, i2, "sizeAndRate.support, ", "x", sb5);
            sb5.append("@");
            sb5.append(d);
            ADIKda(sb5.toString());
            return false;
        }
        return true;
    }

    public final String toString() {
        return this.f6rOkeW;
    }

    public final dt1 ul9uLJUM(i42 i42Var, i42 i42Var2) {
        i42 i42Var3;
        i42 i42Var4;
        int i;
        String str = i42Var.wZgCypW;
        String str2 = i42Var2.wZgCypW;
        ak1 ak1Var = i42Var2.rDKpR1;
        int i2 = true != Objects.equals(str, str2) ? 8 : 0;
        if (this.ADIKda) {
            if (i42Var.efpUr != i42Var2.efpUr) {
                i2 |= 1024;
            }
            boolean Ads_z = (i42Var.v1apS == i42Var2.v1apS && i42Var.LjzdkTaiR == i42Var2.LjzdkTaiR) ? false : true;
            if (!this.l844Z && Ads_z) {
                i2 |= 512;
            }
            ak1 ak1Var2 = i42Var.rDKpR1;
            if ((!ak1.f6rOkeW(ak1Var2) || !ak1.f6rOkeW(ak1Var)) && !Objects.equals(ak1Var2, ak1Var)) {
                i2 |= 2048;
            }
            HashSet hashSet = rLT2732.f6rOkeW;
            boolean startsWith = Build.MODEL.startsWith("SM-T230");
            String str3 = this.f6rOkeW;
            if (startsWith && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str3) && !i42Var.whjgU(i42Var2)) {
                i2 |= 2;
            }
            int i3 = i42Var.kYyJL6z;
            if (i3 != -1 && (i = i42Var.u7AVZt5) != -1 && i3 == i42Var2.kYyJL6z && i == i42Var2.u7AVZt5 && Ads_z) {
                i2 |= 2;
            }
            if (i2 == 0 && Objects.equals(str2, "video/dolby-vision")) {
                Pair ezDzCv6 = q50.ezDzCv6(i42Var);
                Pair ezDzCv62 = q50.ezDzCv6(i42Var2);
                if (ezDzCv6 == null || ezDzCv62 == null || !((Integer) ezDzCv6.first).equals(ezDzCv62.first)) {
                    i2 = 2;
                }
            }
            if (i2 == 0) {
                return new dt1(str3, i42Var, i42Var2, true == i42Var.whjgU(i42Var2) ? 3 : 2, 0);
            }
            i42Var3 = i42Var;
            i42Var4 = i42Var2;
        } else {
            i42Var3 = i42Var;
            i42Var4 = i42Var2;
            if (i42Var3.j8bBm6Bc != i42Var4.j8bBm6Bc) {
                i2 |= 4096;
            }
            if (i42Var3.IexGxNR != i42Var4.IexGxNR) {
                i2 |= 8192;
            }
            if (i42Var3.BeCsUfuE != i42Var4.BeCsUfuE) {
                i2 |= 16384;
            }
            String str4 = this.whjgU;
            if (i2 == 0 && (str4.equals("audio/mp4a-latm") || str4.equals("audio/ac4"))) {
                Pair ezDzCv63 = q50.ezDzCv6(i42Var3);
                Pair ezDzCv64 = q50.ezDzCv6(i42Var4);
                if (ezDzCv63 != null && ezDzCv64 != null) {
                    int intValue = ((Integer) ezDzCv63.first).intValue();
                    int intValue2 = ((Integer) ezDzCv64.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new dt1(this.f6rOkeW, i42Var3, i42Var4, 3, 0);
                    }
                    if (str4.equals("audio/ac4") && ezDzCv63.equals(ezDzCv64)) {
                        return new dt1(this.f6rOkeW, i42Var3, i42Var4, 3, 0);
                    }
                }
            }
            if (i2 == 0 && (str4.equals("audio/eac3-joc") || str4.equals("audio/eac3"))) {
                return new dt1(this.f6rOkeW, i42Var3, i42Var4, 3, 0);
            }
            if (!i42Var3.whjgU(i42Var4)) {
                i2 |= 32;
            }
            if ("audio/opus".equals(str4)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new dt1(this.f6rOkeW, i42Var3, i42Var4, 1, 0);
            }
        }
        return new dt1(this.f6rOkeW, i42Var3, i42Var4, 0, i2);
    }

    public final boolean whjgU(Context context, i42 i42Var) {
        int i;
        String str = i42Var.wZgCypW;
        String str2 = this.whjgU;
        if ((!str2.equals(str) && !str2.equals(MediaCodec_d52.ul9uLJUM(i42Var))) || !UgSSdblux(context, i42Var, true) || !HFMOOd6dn(i42Var)) {
            return false;
        }
        if (this.ADIKda) {
            int i2 = i42Var.v1apS;
            if (i2 > 0 && (i = i42Var.LjzdkTaiR) > 0) {
                return l844Z(i42Var.nccOKIk2y, i2, i);
            }
        } else {
            int i3 = i42Var.IexGxNR;
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.ul9uLJUM;
            if (i3 != -1) {
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    ADIKda("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i3)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 20);
                    sb.append("sampleRate.support, ");
                    sb.append(i3);
                    ADIKda(sb.toString());
                    return false;
                }
            }
            int i4 = i42Var.j8bBm6Bc;
            if (i4 != -1) {
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    ADIKda("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && maxInputChannelCount <= 0 && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2)) {
                    int i5 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
                    String str3 = this.f6rOkeW;
                    StringBuilder sb2 = new StringBuilder(cJndfciT.efpUr(String.valueOf(maxInputChannelCount).length() + str3.length() + 32 + 4, 1, String.valueOf(i5)));
                    sb2.append("AssumedMaxChannelAdjustment: ");
                    sb2.append(str3);
                    sb2.append(", [");
                    sb2.append(maxInputChannelCount);
                    sb2.append(" to ");
                    sb2.append(i5);
                    sb2.append("]");
                    EffectDef_ZbzY8.EdgpIq(sb2.toString());
                    maxInputChannelCount = i5;
                }
                if (maxInputChannelCount < i4) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(i4).length() + 22);
                    sb3.append("channelCount.support, ");
                    sb3.append(i4);
                    ADIKda(sb3.toString());
                    return false;
                }
            }
        }
        return true;
    }
}
