package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDescriptor;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class u02 {
    public static final l51 HFMOOd6dn;
    public static final u02 UgSSdblux;
    public static final l51 l844Z;
    public static final r51 pCMOplmOO;
    public final h41 ezDzCv6;
    public final SparseArray f6rOkeW = new SparseArray();
    public final h41 ul9uLJUM;
    public final int whjgU;

    static {
        l51 VqSO4Lt = h41.VqSO4Lt(12);
        l844Z = VqSO4Lt;
        UgSSdblux = new u02(h41.VqSO4Lt(t02.ul9uLJUM), VqSO4Lt, l51.yzolvGg);
        Object[] objArr = {2, 5, 6};
        PoseTrack_Ws70Ncn.YjE2wtb2(3, objArr);
        HFMOOd6dn = h41.LjzdkTaiR(3, objArr);
        WorkMgr_w0 w0Var = new WorkMgr_w0(4, 24);
        w0Var.Nz1TwXGk(5, 6);
        w0Var.Nz1TwXGk(17, 6);
        w0Var.Nz1TwXGk(7, 6);
        w0Var.Nz1TwXGk(30, 10);
        w0Var.Nz1TwXGk(18, 6);
        w0Var.Nz1TwXGk(6, 8);
        w0Var.Nz1TwXGk(8, 8);
        w0Var.Nz1TwXGk(14, 8);
        pCMOplmOO = w0Var.NypfFTf(true);
    }

    public u02(l51 l51Var, h41 h41Var, List list) {
        for (int i = 0; i < l51Var.ETXmI; i++) {
            t02 t02Var = (t02) l51Var.get(i);
            this.f6rOkeW.put(t02Var.f6rOkeW, t02Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f6rOkeW.size(); i3++) {
            i2 = Math.max(i2, ((t02) this.f6rOkeW.valueAt(i3)).whjgU);
        }
        this.whjgU = i2;
        this.ezDzCv6 = h41.O6GpiiET(h41Var);
        this.ul9uLJUM = h41.O6GpiiET(list);
    }

    public static l51 ezDzCv6(int i, int[] iArr) {
        d41 d41Var = h41.AAWjF6fH;
        PoseTrack_WFQv2VwP.rDKpR1(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i2 = 0;
        if (iArr == null) {
            iArr = new int[0];
        }
        int i3 = 0;
        while (i2 < iArr.length) {
            t02 t02Var = new t02(iArr[i2], i);
            int length = objArr.length;
            int i4 = i3 + 1;
            int ul9uLJUM = a41.ul9uLJUM(length, i4);
            if (ul9uLJUM > length) {
                objArr = Arrays.copyOf(objArr, ul9uLJUM);
            }
            objArr[i3] = t02Var;
            i2++;
            i3 = i4;
        }
        return h41.LjzdkTaiR(i3, objArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x0068, code lost:
    
        UI_r6 = r8.getSpeakerLayoutChannelMask();
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x00a7, code lost:
    
        if (UI_r6.isEmpty() == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x01b0, code lost:
    
        if (UI_r6.isEmpty() != false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x01ba, code lost:
    
        if (UI_r6.isEmpty() == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x01d9, code lost:
    
        if (UI_r6.isEmpty() == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static u02 f6rOkeW(Context context, Intent intent, kz kzVar, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioDeviceInfo audioDeviceInfo2;
        int i;
        int i2;
        h41 h41Var;
        AudioDeviceInfo[] audioDeviceInfoArr;
        int i3;
        int i4;
        boolean isDirectPlaybackSupported;
        List directProfilesForAttributes;
        int encapsulationType;
        int format;
        int[] channelMasks;
        int[] channelMasks2;
        int type;
        h41 f6rOkeW;
        List audioDescriptors;
        int standard;
        byte[] descriptor;
        int i5;
        List audioDescriptors2;
        int speakerLayoutChannelMask;
        List audioDevicesForAttributes;
        AudioManager vm8bbaTX = EffectDef_lr.vm8bbaTX(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo2 = null;
            if (Build.VERSION.SDK_INT >= 33) {
                audioDevicesForAttributes = vm8bbaTX.getAudioDevicesForAttributes(kzVar.f6rOkeW());
                if (!audioDevicesForAttributes.isEmpty()) {
                    audioDeviceInfo2 = (AudioDeviceInfo) audioDevicesForAttributes.get(0);
                }
            }
        } else {
            audioDeviceInfo2 = audioDeviceInfo;
        }
        int i6 = 3;
        if (audioDeviceInfo2 != null) {
            h41Var = c42.f6rOkeW;
            if (EffectDef_sTjtLM2WD.DeqBrqJkz(audioDeviceInfo2.getType())) {
                i = 0;
                i2 = 4;
            } else {
                i = 0;
                if (audioDeviceInfo2.getType() == 1) {
                    i2 = 4;
                    h41Var = h41.VqSO4Lt(4);
                } else if (audioDeviceInfo2.getType() == 2) {
                    i2 = 4;
                    if (Build.VERSION.SDK_INT < 36 || speakerLayoutChannelMask == 0 || speakerLayoutChannelMask == 1) {
                        EffectDef_ZbzY8.EdgpIq("Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                    } else {
                        h41Var = h41.VqSO4Lt(Integer.valueOf(speakerLayoutChannelMask));
                    }
                } else {
                    i2 = 4;
                    int i7 = Build.VERSION.SDK_INT;
                    if (i7 < 31 || audioDeviceInfo2.getType() != 10) {
                        if (i7 >= 31) {
                            int type2 = audioDeviceInfo2.getType();
                            if (i7 >= 31 && type2 == 29) {
                                h41 f6rOkeW2 = c42.f6rOkeW(audioDeviceInfo2);
                                if (f6rOkeW2.isEmpty()) {
                                    audioDescriptors = audioDeviceInfo2.getAudioDescriptors();
                                    if (i7 >= 34) {
                                        if (i7 < 34 || audioDescriptors == null) {
                                            f6rOkeW = l51.yzolvGg;
                                        } else {
                                            ArrayList arrayList = new ArrayList();
                                            Iterator it = audioDescriptors.iterator();
                                            while (it.hasNext()) {
                                                AudioDescriptor UgSSdblux2 = drwz0HZ.UgSSdblux(it.next());
                                                standard = UgSSdblux2.getStandard();
                                                if (standard == 2) {
                                                    descriptor = UgSSdblux2.getDescriptor();
                                                    int length = descriptor.length;
                                                    if (length != i6) {
                                                        cJndfciT.u7AVZt5("Invalid SADB length: ", length, new StringBuilder(String.valueOf(length).length() + 21));
                                                    } else {
                                                        if (Build.VERSION.SDK_INT >= 34) {
                                                            byte Ads_b = descriptor[0];
                                                            i5 = 1 != (Ads_b & 1) ? 0 : 12;
                                                            if ((Ads_b & 2) != 0) {
                                                                i5 |= 32;
                                                            }
                                                            if ((Ads_b & 4) != 0) {
                                                                i5 |= 16;
                                                            }
                                                            if ((Ads_b & 8) != 0) {
                                                                i5 |= 192;
                                                            }
                                                            if ((Ads_b & 16) != 0) {
                                                                i5 |= 1024;
                                                            }
                                                            if ((Ads_b & 32) != 0) {
                                                                i5 |= 768;
                                                            }
                                                            if ((Ads_b & 128) != 0) {
                                                                i5 |= 201326592;
                                                            }
                                                            byte b2 = descriptor[1];
                                                            if ((b2 & 1) != 0) {
                                                                i5 |= 81920;
                                                            }
                                                            if ((b2 & 2) != 0) {
                                                                i5 |= 8192;
                                                            }
                                                            if ((b2 & 4) != 0) {
                                                                i5 |= 32768;
                                                            }
                                                            if ((b2 & 8) != 0) {
                                                                i5 |= 6144;
                                                            }
                                                            if ((b2 & 16) != 0) {
                                                                i5 |= 33554432;
                                                            }
                                                            if ((b2 & 32) != 0) {
                                                                i5 |= 262144;
                                                            }
                                                            if ((b2 & 64) != 0) {
                                                                i5 |= 6144;
                                                            }
                                                            if ((b2 & 128) != 0) {
                                                                i5 |= 3145728;
                                                            }
                                                            byte b3 = descriptor[2];
                                                            if ((b3 & 1) != 0) {
                                                                i5 |= 655360;
                                                            }
                                                            if ((b3 & 2) != 0) {
                                                                i5 |= 8388608;
                                                            }
                                                            if ((b3 & 4) != 0) {
                                                                i5 = 20971520 | i5;
                                                            }
                                                        } else {
                                                            i5 = 0;
                                                        }
                                                        arrayList.add(Integer.valueOf(i5));
                                                    }
                                                    i6 = 3;
                                                }
                                            }
                                            arrayList.sort(fLotV250.efpUr);
                                            f6rOkeW = h41.O6GpiiET(arrayList);
                                        }
                                    }
                                    f6rOkeW = PoseTrack_m6rBuRHqC.JDp16(audioDescriptors);
                                } else {
                                    h41Var = f6rOkeW2;
                                }
                            }
                        }
                        if (i7 >= 31 && ((type = audioDeviceInfo2.getType()) == 11 || type == 12 || (i7 >= 31 && type == 22))) {
                            f6rOkeW = c42.f6rOkeW(audioDeviceInfo2);
                        }
                    } else {
                        f6rOkeW = c42.f6rOkeW(audioDeviceInfo2);
                        if (f6rOkeW.isEmpty()) {
                            audioDescriptors2 = audioDeviceInfo2.getAudioDescriptors();
                            f6rOkeW = PoseTrack_m6rBuRHqC.JDp16(audioDescriptors2);
                        }
                        h41Var = f6rOkeW;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 4;
            h41Var = l844Z;
        }
        h41 h41Var2 = h41Var;
        int Ads_i8 = Build.VERSION.SDK_INT;
        r51 r51Var = pCMOplmOO;
        if (Ads_i8 >= 33 && (to0.AAWjF6fH(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            directProfilesForAttributes = vm8bbaTX.getDirectProfilesForAttributes(kzVar.f6rOkeW());
            HashMap hashMap = new HashMap();
            hashMap.put(2, new HashSet(EffectDef_QiFiuoIc.v1apS(12)));
            for (int UI_i9 = i; UI_i9 < directProfilesForAttributes.size(); UI_i9++) {
                AudioProfile HFMOOd6dn2 = drwz0HZ.HFMOOd6dn(directProfilesForAttributes.get(UI_i9));
                encapsulationType = HFMOOd6dn2.getEncapsulationType();
                if (encapsulationType != 1) {
                    format = HFMOOd6dn2.getFormat();
                    if (to0.ul9uLJUM(format) || r51Var.containsKey(Integer.valueOf(format))) {
                        Integer valueOf = Integer.valueOf(format);
                        if (hashMap.containsKey(valueOf)) {
                            Set set = (Set) hashMap.get(valueOf);
                            set.getClass();
                            channelMasks2 = HFMOOd6dn2.getChannelMasks();
                            set.addAll(EffectDef_QiFiuoIc.v1apS(channelMasks2));
                        } else {
                            channelMasks = HFMOOd6dn2.getChannelMasks();
                            hashMap.put(valueOf, new HashSet(EffectDef_QiFiuoIc.v1apS(channelMasks)));
                        }
                    }
                }
            }
            d41 d41Var = h41.AAWjF6fH;
            int i10 = i2;
            PoseTrack_WFQv2VwP.rDKpR1(i10, "initialCapacity");
            Object[] objArr = new Object[i10];
            int i11 = i;
            for (Map.Entry entry : hashMap.entrySet()) {
                t02 t02Var = new t02(((Integer) entry.getKey()).intValue(), (Set) entry.getValue());
                int length2 = objArr.length;
                int i12 = i11 + 1;
                int ul9uLJUM = a41.ul9uLJUM(length2, i12);
                if (ul9uLJUM > length2) {
                    objArr = Arrays.copyOf(objArr, ul9uLJUM);
                }
                objArr[i11] = t02Var;
                i11 = i12;
            }
            return new u02(h41.LjzdkTaiR(i11, objArr), h41Var2, list);
        }
        if (audioDeviceInfo2 == null) {
            audioDeviceInfoArr = vm8bbaTX.getDevices(2);
        } else {
            audioDeviceInfoArr = new AudioDeviceInfo[1];
            audioDeviceInfoArr[i] = audioDeviceInfo2;
        }
        int length3 = audioDeviceInfoArr.length;
        for (int i13 = i; i13 < length3; i13++) {
            if (EffectDef_sTjtLM2WD.DeqBrqJkz(audioDeviceInfoArr[i13].getType())) {
                return new u02(h41.VqSO4Lt(t02.ul9uLJUM), h41Var2, list);
            }
        }
        m41 m41Var = new m41(4);
        m41Var.UgSSdblux(2);
        if (Build.VERSION.SDK_INT < 29 || !(to0.AAWjF6fH(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            ContentResolver contentResolver = context.getContentResolver();
            boolean Ads_z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
            if (!Ads_z) {
                String str = Build.MANUFACTURER;
                if (!str.equals("Amazon") && !str.equals("Xiaomi")) {
                    i3 = 0;
                    if (intent != null || Ads_z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", i3) != 1) {
                        return new u02(ezDzCv6(10, EffectDef_QiFiuoIc.rGxYDgGQl(m41Var.pCMOplmOO())), h41Var2, list);
                    }
                    int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
                    if (intArrayExtra != null) {
                        m41Var.HFMOOd6dn(EffectDef_QiFiuoIc.v1apS(intArrayExtra));
                    }
                    return new u02(ezDzCv6(intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10), EffectDef_QiFiuoIc.rGxYDgGQl(m41Var.pCMOplmOO())), h41Var2, list);
                }
            }
            i3 = 0;
            if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                m41Var.HFMOOd6dn(HFMOOd6dn);
            }
            if (intent != null) {
            }
            return new u02(ezDzCv6(10, EffectDef_QiFiuoIc.rGxYDgGQl(m41Var.pCMOplmOO())), h41Var2, list);
        }
        d41 d41Var2 = h41.AAWjF6fH;
        c41 c41Var = new c41(4);
        YVf3er l844Z2 = new o51(r51Var, new q51(r51Var.AAWjF6fH, i, r51Var.QVd7WzeM)).l844Z();
        while (true) {
            x21 x21Var = (x21) l844Z2;
            if (!x21Var.hasNext()) {
                c41Var.f6rOkeW(2);
                m41Var.HFMOOd6dn(c41Var.UgSSdblux());
                return new u02(ezDzCv6(10, EffectDef_QiFiuoIc.rGxYDgGQl(m41Var.pCMOplmOO())), h41Var2, list);
            }
            Integer num = (Integer) x21Var.next();
            int intValue = num.intValue();
            switch (intValue) {
                case 2:
                case 3:
                    i4 = 3;
                    break;
                case 4:
                case 5:
                case 6:
                    i4 = 21;
                    break;
                case 7:
                case 8:
                    i4 = 23;
                    break;
                case 9:
                case 10:
                case 11:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                    i4 = 28;
                    break;
                case 13:
                case 19:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                default:
                    i4 = Integer.MAX_VALUE;
                    break;
                case 14:
                    i4 = 25;
                    break;
                case 20:
                    i4 = 30;
                    break;
                case 21:
                case 22:
                    i4 = 31;
                    break;
                case Token.NEW /* 30 */:
                case Token.DELPROP /* 31 */:
                    i4 = 34;
                    break;
            }
            if (Build.VERSION.SDK_INT >= i4) {
                isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), kzVar.f6rOkeW());
                if (isDirectPlaybackSupported) {
                    c41Var.f6rOkeW(num);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (r0 != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean contentEquals;
        if (this == obj) {
            return true;
        }
        if (obj instanceof u02) {
            u02 u02Var = (u02) obj;
            SparseArray sparseArray = u02Var.f6rOkeW;
            String str = to0.f6rOkeW;
            int i = Build.VERSION.SDK_INT;
            SparseArray sparseArray2 = this.f6rOkeW;
            if (i >= 31) {
                contentEquals = sparseArray2.contentEquals(sparseArray);
            } else {
                int size = sparseArray2.size();
                if (size == sparseArray.size()) {
                    for (int i2 = 0; i2 < size; i2++) {
                        if (!Objects.equals(sparseArray2.valueAt(i2), sparseArray.get(sparseArray2.keyAt(i2)))) {
                            break;
                        }
                    }
                    if (this.whjgU != u02Var.whjgU || !Objects.equals(this.ezDzCv6, u02Var.ezDzCv6) || !Objects.equals(this.ul9uLJUM, u02Var.ul9uLJUM)) {
                        break;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = to0.f6rOkeW;
        int i2 = Build.VERSION.SDK_INT;
        SparseArray sparseArray = this.f6rOkeW;
        if (i2 >= 31) {
            i = sparseArray.contentHashCode();
        } else {
            int i3 = 17;
            for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                i3 = Objects.hashCode(sparseArray.valueAt(i4)) + ((sparseArray.keyAt(i4) + (i3 * 31)) * 31);
            }
            i = i3;
        }
        return Objects.hashCode(this.ul9uLJUM) + ((Objects.hashCode(this.ezDzCv6) + lwH0w.ul9uLJUM(this.whjgU, 31, i, 31)) * 31);
    }

    public final String toString() {
        String obj = this.f6rOkeW.toString();
        String valueOf = String.valueOf(this.ezDzCv6);
        String valueOf2 = String.valueOf(this.ul9uLJUM);
        int i = this.whjgU;
        int length = String.valueOf(i).length();
        int length2 = obj.length();
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 28 + valueOf.length() + 26 + valueOf2.length() + 1);
        sb.append("AudioCapabilities[maxChannelCount=");
        sb.append(i);
        sb.append(", audioProfiles=");
        sb.append(obj);
        x81uH1X.O6GpiiET(sb, ", speakerLayoutChannelMasks=", valueOf, ", spatializerChannelMasks=", valueOf2);
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0049, code lost:
    
        if (r9.indexOfKey(30) < 0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0119 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair whjgU(i42 i42Var, kz kzVar) {
        boolean isDirectPlaybackSupported;
        String str = i42Var.wZgCypW;
        int i = i42Var.Nz1TwXGk;
        int i2 = i42Var.j8bBm6Bc;
        str.getClass();
        int HFMOOd6dn2 = n.HFMOOd6dn(str, i42Var.QVd7WzeM);
        Integer valueOf = Integer.valueOf(HFMOOd6dn2);
        r51 r51Var = pCMOplmOO;
        if (!r51Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 8;
        SparseArray sparseArray = this.f6rOkeW;
        if (HFMOOd6dn2 == 18) {
            if (sparseArray.indexOfKey(18) >= 0) {
                HFMOOd6dn2 = 18;
            } else {
                HFMOOd6dn2 = 6;
                if (sparseArray.indexOfKey(HFMOOd6dn2) < 0) {
                    return null;
                }
                t02 t02Var = (t02) sparseArray.get(HFMOOd6dn2);
                t02Var.getClass();
                int i4 = t02Var.whjgU;
                n41 n41Var = t02Var.ezDzCv6;
                boolean Ads_z = false;
                if (i2 == -1 || HFMOOd6dn2 == 18) {
                    int i5 = i42Var.IexGxNR;
                    if (i5 == -1) {
                        i5 = 48000;
                    }
                    if (n41Var == null) {
                        int i6 = Build.VERSION.SDK_INT;
                        int i7 = t02Var.f6rOkeW;
                        if (i6 >= 29) {
                            i4 = 10;
                            while (true) {
                                if (i4 <= 0) {
                                    i4 = 0;
                                    break;
                                }
                                int l844Z2 = to0.l844Z(i4);
                                if (l844Z2 != 0) {
                                    isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i7).setSampleRate(i5).setChannelMask(l844Z2).build(), kzVar.f6rOkeW());
                                    if (isDirectPlaybackSupported) {
                                        break;
                                    }
                                }
                                i4--;
                            }
                        } else {
                            Object obj = r51Var.get(Integer.valueOf(i7));
                            i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                        }
                    }
                } else {
                    if (!str.equals("audio/vnd.dts.uhd;profile=Ads_p2") || Build.VERSION.SDK_INT >= 33) {
                        if (n41Var != null) {
                            int l844Z3 = i != -1 ? i : to0.l844Z(i2);
                            if (l844Z3 != 0) {
                                Ads_z = n41Var.contains(Integer.valueOf(l844Z3));
                            }
                        } else if (i2 <= i4) {
                            Ads_z = true;
                        }
                        if (!Ads_z) {
                            return null;
                        }
                    } else if (i2 > 10) {
                        return null;
                    }
                    i4 = i2;
                }
                if (Build.VERSION.SDK_INT <= 28) {
                    if (i4 != 7) {
                        if (i4 == 3 || i4 == 4 || i4 == 5) {
                            i3 = 6;
                        }
                    }
                    HashSet hashSet = rLT2732.f6rOkeW;
                    if (i != -1 || i2 != i3) {
                        i = to0.l844Z(i3);
                    }
                    if (i == 0) {
                        return Pair.create(Integer.valueOf(HFMOOd6dn2), Integer.valueOf(i));
                    }
                    return null;
                }
                i3 = i4;
                HashSet hashSet2 = rLT2732.f6rOkeW;
                if (i != -1) {
                }
                i = to0.l844Z(i3);
                if (i == 0) {
                }
            }
        }
        if (HFMOOd6dn2 == 8) {
            if (sparseArray.indexOfKey(8) >= 0) {
                HFMOOd6dn2 = 8;
            }
            HFMOOd6dn2 = 7;
            if (sparseArray.indexOfKey(HFMOOd6dn2) < 0) {
            }
        }
        if (HFMOOd6dn2 == 30) {
        }
        if (sparseArray.indexOfKey(HFMOOd6dn2) < 0) {
        }
    }
}
