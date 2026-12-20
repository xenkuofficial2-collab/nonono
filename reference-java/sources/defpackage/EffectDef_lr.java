package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Looper;
import android.os.Trace;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.CancellationException;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_lr {
    public static MediaCodec_wx1 AAWjF6fH;
    public static w42 ADIKda;
    public static PKZt48 ETXmI;
    public static PKZt48 LyrUgTu;
    public static AudioManager f6rOkeW;
    public static PKZt48 wZgCypW;
    public static PKZt48 yzolvGg;
    public static final PoseTrack_I5TUgJER whjgU = new PoseTrack_I5TUgJER(new Graphics_Gae5Nh5(8), false, -1433882338);
    public static final PoseTrack_I5TUgJER ezDzCv6 = new PoseTrack_I5TUgJER(new Graphics_Gae5Nh5(9), false, 1323839985);
    public static final int[] ul9uLJUM = new int[2];
    public static final byte[] l844Z = {112, 114, 111, 0};
    public static final byte[] UgSSdblux = {112, 114, 109, 0};
    public static final DCw78 HFMOOd6dn = new DCw78(2.75f, 1.0f);
    public static final a9 pCMOplmOO = new a9(15);
    public static final Object QVd7WzeM = new Object();

    public static void A05T2PMh(ByteArrayOutputStream byteArrayOutputStream, PVgTG89K pVgTG89K) {
        nRQYckxJL(byteArrayOutputStream, pVgTG89K);
        int i = pVgTG89K.HFMOOd6dn;
        int[] iArr = pVgTG89K.pCMOplmOO;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            EffectDef_b22.VIhQS3(byteArrayOutputStream, i4 - i3);
            i2++;
            i3 = i4;
        }
        byte[] bArr = new byte[(((i * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : pVgTG89K.ADIKda.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i5 = intValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i6 = intValue + i;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static final boolean AAWjF6fH(float f) {
        return Float.isNaN(f) || Math.abs(f) < 0.5f;
    }

    public static LinkedHashMap ABtCvv(WejB6I9 wejB6I9, String str, Float f, Float f2, long j, long j2, boolean Ads_z, e4fqkR e4fqkr, WejB6I9 wejB6I92) {
        String ETXmI2 = x81uH1X.ETXmI(str, "pin:", str, ":pos.x");
        String VqSO4Lt = H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos.y");
        CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7();
        if (f != null) {
        }
        if (f2 != null) {
            cg2ol92z7.put(VqSO4Lt, Float.valueOf(f2.floatValue()));
        }
        CG2OL92Z7 whjgU2 = cg2ol92z7.whjgU();
        ArrayList UwABhz = BVWVeKmIb.UwABhz((Iterable) wejB6I9.invoke(VqSO4Lt), (Collection) wejB6I9.invoke(ETXmI2));
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(UwABhz, 10));
        int size = UwABhz.size();
        int i = 0;
        while (i < size) {
            Object obj = UwABhz.get(i);
            i++;
            arrayList.add(Long.valueOf(((AXn6vn2N) obj).AAWjF6fH));
        }
        List kpJ6UDC = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList)));
        if (kpJ6UDC.isEmpty() && !Ads_z) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(2);
        for (String str2 : oq9Xze3p.w1oFEcp8(ETXmI2, VqSO4Lt)) {
            if (!((Boolean) wejB6I92.invoke(str2)).booleanValue() || whjgU2.containsKey(str2)) {
                Object invoke = wejB6I9.invoke(str2);
                Iterator it = kpJ6UDC.iterator();
                while (it.hasNext()) {
                    long longValue = ((Number) it.next()).longValue();
                    List list = (List) invoke;
                    if (DepthMeshTextureRenderer.jFnKp(longValue, j2, list) == null) {
                        invoke = DepthMeshTextureRenderer.QVd7WzeM(list, longValue, ((Number) e4fqkr.invoke(str2, Long.valueOf(longValue))).floatValue(), d24Zke.LINEAR, j2);
                    }
                }
                List list2 = (List) invoke;
                Float f3 = (Float) whjgU2.get(str2);
                linkedHashMap.put(str2, DepthMeshTextureRenderer.QVd7WzeM(list2, j, f3 != null ? f3.floatValue() : ((Number) e4fqkr.invoke(str2, Long.valueOf(j))).floatValue(), d24Zke.LINEAR, j2));
            }
        }
        return linkedHashMap;
    }

    public static final void ADIKda(int i, PoseTrack_A9wpCYS a9wpCYS) {
        boolean Ads_z;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1988447625);
        int i2 = 0;
        if (a9wpCYS2.EdgpIq(i & 1, i != 0)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Boolean bool = Boolean.FALSE;
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new lftEh3x2(2, null, i2);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            if (((Boolean) EffectDef_lpDEzQ097.BeCsUfuE(a9wpCYS2, (HZG6iE9) NypfFTf, bool).getValue()).booleanValue()) {
                a9wpCYS2.rinpGNjq6(1654594355);
                Ads_z = false;
                PoseTrack_SOH0xex.whjgU(clntcv2m.hI510bb("Analysing the picture…"), null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(15), 0, false, 0, 0, null, null, a9wpCYS, 24960, 48, 260074);
                a9wpCYS2 = a9wpCYS;
            } else {
                Ads_z = false;
                a9wpCYS2.rinpGNjq6(1613455929);
            }
            a9wpCYS2.VqSO4Lt(Ads_z);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new EffectDef_XjXER(i, 29);
        }
    }

    public static PVgTG89K[] BeCsUfuE(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, EffectDef_dw.HFMOOd6dn)) {
            Analytics_xd5R7wH.UgSSdblux("Unsupported version");
            return null;
        }
        int DeqBrqJkz = (int) EffectDef_b22.DeqBrqJkz(fileInputStream, 1);
        byte[] HyZdy = EffectDef_b22.HyZdy(fileInputStream, (int) EffectDef_b22.DeqBrqJkz(fileInputStream, 4), (int) EffectDef_b22.DeqBrqJkz(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            Analytics_xd5R7wH.UgSSdblux("Content found after the end Ads_of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(HyZdy);
        try {
            PVgTG89K[] jFnKp = jFnKp(byteArrayInputStream, str, DeqBrqJkz);
            byteArrayInputStream.close();
            return jFnKp;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static final float DeqBrqJkz(float f, float f2, float f3) {
        return v9PYFr2V.whjgU(f3, f2, f, f2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static String ETXmI(String str) {
        int hashCode = str.hashCode();
        switch (hashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "kotlin.Double.Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "kotlin.Int";
                }
                return null;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "kotlin.Cloneable";
                }
                return null;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "kotlin.Annotation";
                }
                return null;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "kotlin.Comparable";
                }
                return null;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "kotlin.collections.Map";
                }
                return null;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "kotlin.collections.Set";
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    return "kotlin.Double";
                }
                return null;
            case -1182275604:
                if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return "kotlin.Byte.Companion";
                }
                return null;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "kotlin.CharSequence";
                }
                return null;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "kotlin.collections.Collection";
                }
                return null;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "kotlin.Float";
                }
                return null;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "kotlin.Short";
                }
                return null;
            case -246476834:
                if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return "kotlin.Char.Companion";
                }
                return null;
            case -207262728:
                if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return "kotlin.Long.Companion";
                }
                return null;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "kotlin.collections.Map.Entry";
                }
                return null;
            case 104431:
                if (str.equals("int")) {
                    return "kotlin.Int";
                }
                return null;
            case 3039496:
                if (str.equals("byte")) {
                    return "kotlin.Byte";
                }
                return null;
            case 3052374:
                if (str.equals("char")) {
                    return "kotlin.Char";
                }
                return null;
            case 3327612:
                if (str.equals("long")) {
                    return "kotlin.Long";
                }
                return null;
            case 64711720:
                if (str.equals("boolean")) {
                    return "kotlin.Boolean";
                }
                return null;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "kotlin.collections.List";
                }
                return null;
            case 77230534:
                if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return "kotlin.Short.Companion";
                }
                return null;
            case 97526364:
                if (str.equals("float")) {
                    return "kotlin.Float";
                }
                return null;
            case 109413500:
                if (str.equals("short")) {
                    return "kotlin.Short";
                }
                return null;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "kotlin.Char";
                }
                return null;
            case 226173651:
                if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return "kotlin.Enum.Companion";
                }
                return null;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "kotlin.Boolean";
                }
                return null;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "kotlin.Byte";
                }
                return null;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "kotlin.Enum";
                }
                return null;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "kotlin.Long";
                }
                return null;
            case 482629606:
                if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return "kotlin.Float.Companion";
                }
                return null;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "kotlin.collections.Iterator";
                }
                return null;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "kotlin.collections.ListIterator";
                }
                return null;
            case 599019395:
                if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return "kotlin.String.Companion";
                }
                return null;
            case 761287205:
                if (str.equals("java.lang.Double")) {
                    return "kotlin.Double";
                }
                return null;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "kotlin.Number";
                }
                return null;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "kotlin.Any";
                }
                return null;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    return "kotlin.String";
                }
                return null;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "kotlin.collections.Iterable";
                }
                return null;
            case 1383693018:
                if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return "kotlin.Boolean.Companion";
                }
                return null;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "kotlin.Throwable";
                }
                return null;
            case 1877171123:
                if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return "kotlin.Int.Companion";
                }
                return null;
            default:
                switch (hashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "kotlin.Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "kotlin.Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "kotlin.Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "kotlin.Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "kotlin.Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "kotlin.Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "kotlin.Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "kotlin.Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "kotlin.Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "kotlin.Function19";
                        }
                        return null;
                    default:
                        switch (hashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "kotlin.Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "kotlin.Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "kotlin.Function22";
                                }
                                return null;
                            default:
                                switch (hashCode) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "kotlin.Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "kotlin.Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "kotlin.Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "kotlin.Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "kotlin.Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "kotlin.Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "kotlin.Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "kotlin.Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "kotlin.Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "kotlin.Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    /* JADX WARN: Finally extract failed */
    public static boolean EdgpIq(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, PVgTG89K[] pVgTG89KArr) {
        int i;
        long j;
        int length;
        byte[] bArr2 = EffectDef_dw.AAWjF6fH;
        byte[] bArr3 = EffectDef_dw.ADIKda;
        byte[] bArr4 = EffectDef_dw.UgSSdblux;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr4)) {
            byte[] bArr5 = EffectDef_dw.HFMOOd6dn;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] LyrUgTu2 = LyrUgTu(pVgTG89KArr, bArr5);
                EffectDef_b22.A05T2PMh(byteArrayOutputStream, pVgTG89KArr.length, 1);
                EffectDef_b22.A05T2PMh(byteArrayOutputStream, LyrUgTu2.length, 4);
                byte[] qLct9R1Ik = EffectDef_b22.qLct9R1Ik(LyrUgTu2);
                EffectDef_b22.A05T2PMh(byteArrayOutputStream, qLct9R1Ik.length, 4);
                byteArrayOutputStream.write(qLct9R1Ik);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                EffectDef_b22.A05T2PMh(byteArrayOutputStream, pVgTG89KArr.length, 1);
                for (PVgTG89K pVgTG89K : pVgTG89KArr) {
                    int size = pVgTG89K.ADIKda.size() * 4;
                    String v1apS = v1apS(bArr3, pVgTG89K.f6rOkeW, pVgTG89K.whjgU);
                    Charset charset = StandardCharsets.UTF_8;
                    EffectDef_b22.VIhQS3(byteArrayOutputStream, v1apS.getBytes(charset).length);
                    EffectDef_b22.VIhQS3(byteArrayOutputStream, pVgTG89K.pCMOplmOO.length);
                    EffectDef_b22.A05T2PMh(byteArrayOutputStream, size, 4);
                    EffectDef_b22.A05T2PMh(byteArrayOutputStream, pVgTG89K.ezDzCv6, 4);
                    byteArrayOutputStream.write(v1apS.getBytes(charset));
                    Iterator it = pVgTG89K.ADIKda.keySet().iterator();
                    while (it.hasNext()) {
                        EffectDef_b22.VIhQS3(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        EffectDef_b22.VIhQS3(byteArrayOutputStream, 0);
                    }
                    for (int i3 : pVgTG89K.pCMOplmOO) {
                        EffectDef_b22.VIhQS3(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr6 = EffectDef_dw.pCMOplmOO;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] LyrUgTu3 = LyrUgTu(pVgTG89KArr, bArr6);
                EffectDef_b22.A05T2PMh(byteArrayOutputStream, pVgTG89KArr.length, 1);
                EffectDef_b22.A05T2PMh(byteArrayOutputStream, LyrUgTu3.length, 4);
                byte[] qLct9R1Ik2 = EffectDef_b22.qLct9R1Ik(LyrUgTu3);
                EffectDef_b22.A05T2PMh(byteArrayOutputStream, qLct9R1Ik2.length, 4);
                byteArrayOutputStream.write(qLct9R1Ik2);
                return true;
            }
            if (!Arrays.equals(bArr, bArr2)) {
                return false;
            }
            EffectDef_b22.VIhQS3(byteArrayOutputStream, pVgTG89KArr.length);
            for (PVgTG89K pVgTG89K2 : pVgTG89KArr) {
                String str = pVgTG89K2.f6rOkeW;
                TreeMap treeMap = pVgTG89K2.ADIKda;
                String v1apS2 = v1apS(bArr2, str, pVgTG89K2.whjgU);
                Charset charset2 = StandardCharsets.UTF_8;
                EffectDef_b22.VIhQS3(byteArrayOutputStream, v1apS2.getBytes(charset2).length);
                EffectDef_b22.VIhQS3(byteArrayOutputStream, treeMap.size());
                EffectDef_b22.VIhQS3(byteArrayOutputStream, pVgTG89K2.pCMOplmOO.length);
                EffectDef_b22.A05T2PMh(byteArrayOutputStream, pVgTG89K2.ezDzCv6, 4);
                byteArrayOutputStream.write(v1apS2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    EffectDef_b22.VIhQS3(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : pVgTG89K2.pCMOplmOO) {
                    EffectDef_b22.VIhQS3(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            EffectDef_b22.VIhQS3(byteArrayOutputStream2, pVgTG89KArr.length);
            int i5 = 2;
            int i6 = 2;
            for (PVgTG89K pVgTG89K3 : pVgTG89KArr) {
                EffectDef_b22.A05T2PMh(byteArrayOutputStream2, pVgTG89K3.ezDzCv6, 4);
                EffectDef_b22.A05T2PMh(byteArrayOutputStream2, pVgTG89K3.ul9uLJUM, 4);
                EffectDef_b22.A05T2PMh(byteArrayOutputStream2, pVgTG89K3.HFMOOd6dn, 4);
                String v1apS3 = v1apS(bArr4, pVgTG89K3.f6rOkeW, pVgTG89K3.whjgU);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = v1apS3.getBytes(charset3).length;
                EffectDef_b22.VIhQS3(byteArrayOutputStream2, length2);
                i6 = i6 + 14 + length2;
                byteArrayOutputStream2.write(v1apS3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i6 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray.length);
            }
            u4fbe u4fbeVar = new u4fbe(byteArray, 1, false);
            byteArrayOutputStream2.close();
            arrayList.add(u4fbeVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i7 = 0;
            int Ads_i8 = 0;
            while (i7 < pVgTG89KArr.length) {
                try {
                    PVgTG89K pVgTG89K4 = pVgTG89KArr[i7];
                    EffectDef_b22.VIhQS3(byteArrayOutputStream3, i7);
                    EffectDef_b22.VIhQS3(byteArrayOutputStream3, pVgTG89K4.l844Z);
                    Ads_i8 = Ads_i8 + 4 + (pVgTG89K4.l844Z * i5);
                    int[] iArr = pVgTG89K4.pCMOplmOO;
                    int length3 = iArr.length;
                    int UI_i9 = i2;
                    while (i2 < length3) {
                        int i10 = iArr[i2];
                        EffectDef_b22.VIhQS3(byteArrayOutputStream3, i10 - UI_i9);
                        i2++;
                        i5 = i5;
                        UI_i9 = i10;
                    }
                    i7++;
                    i2 = 0;
                } catch (Throwable th) {
                }
            }
            int i11 = i5;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (Ads_i8 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + Ads_i8 + ", does not match actual size " + byteArray2.length);
            }
            u4fbe u4fbeVar2 = new u4fbe(byteArray2, 3, true);
            byteArrayOutputStream3.close();
            arrayList.add(u4fbeVar2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i12 = 0;
            for (int i13 = 0; i13 < pVgTG89KArr.length; i13++) {
                try {
                    PVgTG89K pVgTG89K5 = pVgTG89KArr[i13];
                    Iterator it3 = pVgTG89K5.ADIKda.entrySet().iterator();
                    int i14 = 0;
                    while (it3.hasNext()) {
                        i14 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        Je7HgT(byteArrayOutputStream4, i14, pVgTG89K5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            nRQYckxJL(byteArrayOutputStream4, pVgTG89K5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            EffectDef_b22.VIhQS3(byteArrayOutputStream3, i13);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i15 = i12 + 6;
                            EffectDef_b22.A05T2PMh(byteArrayOutputStream3, length4, 4);
                            EffectDef_b22.VIhQS3(byteArrayOutputStream3, i14);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i12 = i15 + length4;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i12 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray5.length);
            }
            u4fbe u4fbeVar3 = new u4fbe(byteArray5, 4, true);
            byteArrayOutputStream3.close();
            arrayList.add(u4fbeVar3);
            long size2 = 12 + (arrayList.size() * 16);
            EffectDef_b22.A05T2PMh(byteArrayOutputStream, arrayList.size(), 4);
            int i16 = 0;
            while (i16 < arrayList.size()) {
                u4fbe u4fbeVar4 = (u4fbe) arrayList.get(i16);
                int i17 = u4fbeVar4.f6rOkeW;
                byte[] bArr7 = u4fbeVar4.whjgU;
                if (i17 != 1) {
                    i = i11;
                    if (i17 == i) {
                        j = 1;
                    } else if (i17 == 3) {
                        j = 2;
                    } else if (i17 == 4) {
                        j = 3;
                    } else {
                        if (i17 != 5) {
                            throw null;
                        }
                        j = 4;
                    }
                } else {
                    i = i11;
                    j = 0;
                }
                EffectDef_b22.A05T2PMh(byteArrayOutputStream, j, 4);
                EffectDef_b22.A05T2PMh(byteArrayOutputStream, size2, 4);
                if (u4fbeVar4.ezDzCv6) {
                    long length5 = bArr7.length;
                    byte[] qLct9R1Ik3 = EffectDef_b22.qLct9R1Ik(bArr7);
                    arrayList2.add(qLct9R1Ik3);
                    EffectDef_b22.A05T2PMh(byteArrayOutputStream, qLct9R1Ik3.length, 4);
                    EffectDef_b22.A05T2PMh(byteArrayOutputStream, length5, 4);
                    length = qLct9R1Ik3.length;
                } else {
                    arrayList2.add(bArr7);
                    EffectDef_b22.A05T2PMh(byteArrayOutputStream, bArr7.length, 4);
                    EffectDef_b22.A05T2PMh(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i16++;
                i11 = i;
            }
            for (int i18 = 0; i18 < arrayList2.size(); i18++) {
                byteArrayOutputStream.write((byte[]) arrayList2.get(i18));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    public static final long HFMOOd6dn(int i) {
        long j = i << 32;
        int i2 = Mq05oTB05.qLct9R1Ik;
        return j;
    }

    public static final Graphics_d1CbL HyZdy(String str, PoseTrack_A9wpCYS a9wpCYS) {
        str.getClass();
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(str);
        Object NypfFTf = a9wpCYS.NypfFTf();
        Object obj = FIgRr.f6rOkeW;
        if (HFMOOd6dn2 || NypfFTf == obj) {
            NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
        boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.HFMOOd6dn(str);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (HFMOOd6dn3 || NypfFTf2 == obj) {
            NypfFTf2 = new Graphics_SYh6MeMC(bcoboemnl, str, (Skjdi) null);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf2, str);
        return (Graphics_d1CbL) bcoboemnl.getValue();
    }

    public static PVgTG89K[] IexGxNR(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, PVgTG89K[] pVgTG89KArr) {
        PVgTG89K pVgTG89K;
        if (byteArrayInputStream.available() == 0) {
            return new PVgTG89K[0];
        }
        if (i != pVgTG89KArr.length) {
            Analytics_xd5R7wH.UgSSdblux("Mismatched number Ads_of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 2);
            String str = new String(EffectDef_b22.jFnKp(byteArrayInputStream, (int) EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long DeqBrqJkz = EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 4);
            int DeqBrqJkz2 = (int) EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 2);
            if (pVgTG89KArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                for (int i3 = 0; i3 < pVgTG89KArr.length; i3++) {
                    if (pVgTG89KArr[i3].whjgU.equals(substring)) {
                        pVgTG89K = pVgTG89KArr[i3];
                        break;
                    }
                }
            }
            pVgTG89K = null;
            if (pVgTG89K == null) {
                Analytics_xd5R7wH.UgSSdblux("Missing profile key: ".concat(str));
                return null;
            }
            pVgTG89K.ul9uLJUM = DeqBrqJkz;
            int[] lfEweIeJ = lfEweIeJ(byteArrayInputStream, DeqBrqJkz2);
            if (Arrays.equals(bArr, EffectDef_dw.AAWjF6fH)) {
                pVgTG89K.l844Z = DeqBrqJkz2;
                pVgTG89K.pCMOplmOO = lfEweIeJ;
            }
        }
        return pVgTG89KArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static oc864eBag JDp16(PoseTrack_gUo9vfan guo9vfan, rQxAQQ rqxaqq, OeH2scV0n oeH2scV0n) {
        BkXrj8 bkXrj8;
        guo9vfan.getClass();
        String str = guo9vfan.O6GpiiET;
        rqxaqq.getClass();
        oeH2scV0n.getClass();
        vIMA6 vima6 = guo9vfan.v1apS;
        String str2 = null;
        if (vima6 == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            return null;
        }
        qkDvyY qkdvyy = vima6.wZgCypW;
        if (qkdvyy == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            return null;
        }
        int A05T2PMh = EffectDef_yk.A05T2PMh(rqxaqq);
        gUgBW1mY gugbw1my = XV9Gj7ty.f6rOkeW;
        XV9Gj7ty.f6rOkeW(guo9vfan, rqxaqq, new a9JyKR(BkXrj8.AAWjF6fH, A05T2PMh, str2, 12));
        BkXrj8 bkXrj82 = BkXrj8.yzolvGg;
        try {
            if (str != null) {
                EffectDef_mkhcLAB.Je7HgT("photo_relief_rig");
                throw null;
            }
            oeH2scV0n.f6rOkeW();
            PhzDg1d4w LjzdkTaiR = EffectDef_t4.LjzdkTaiR(A05T2PMh, qkdvyy.f6rOkeW);
            oeH2scV0n.f6rOkeW();
            gUgBW1mY gugbw1my2 = LIjGp.f6rOkeW;
            Billing_d7QC5z58 d7qc5z58 = new Billing_d7QC5z58(vima6, 20, oeH2scV0n);
            vIMA6 ezDzCv62 = vima6.ezDzCv6();
            float f = vima6.ul9uLJUM;
            float f2 = vima6.l844Z;
            oc864eBag f6rOkeW2 = LIjGp.f6rOkeW(new qFHqO44H(ezDzCv62, Math.max(f, f2 * 2.0f), f2), vima6.VqSO4Lt * 24, d7qc5z58);
            if (f6rOkeW2 == null) {
                throw new ryLm9ErVE(ODAl9zR2E.ADIKda, null, new VF0DVqz("shape_without_ink", null, null), 2);
            }
            RRqWbSv nccOKIk2y = EffectDef_yk.nccOKIk2y(f6rOkeW2, qkdvyy, LjzdkTaiR, rqxaqq, oeH2scV0n);
            oc864eBag oc864ebag = nccOKIk2y.f6rOkeW;
            boolean Ads_z = nccOKIk2y.ezDzCv6;
            if (!Ads_z && A05T2PMh >= 512) {
                bkXrj8 = BkXrj8.QVd7WzeM;
                XV9Gj7ty.f6rOkeW(guo9vfan, rqxaqq, new a9JyKR(bkXrj8, A05T2PMh, oc864ebag.whjgU.length / 3, !Ads_z ? "photo_relief_budget" : A05T2PMh < 512 ? "photo_relief_tier" : null));
                return oc864ebag;
            }
            bkXrj8 = BkXrj8.ETXmI;
            XV9Gj7ty.f6rOkeW(guo9vfan, rqxaqq, new a9JyKR(bkXrj8, A05T2PMh, oc864ebag.whjgU.length / 3, !Ads_z ? "photo_relief_budget" : A05T2PMh < 512 ? "photo_relief_tier" : null));
            return oc864ebag;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            gUgBW1mY gugbw1my3 = XV9Gj7ty.f6rOkeW;
            XV9Gj7ty.f6rOkeW(guo9vfan, rqxaqq, new a9JyKR(bkXrj82, A05T2PMh, str == null ? "photo_relief_load" : "photo_relief_rig", 4));
            throw e2;
        } catch (OutOfMemoryError e3) {
            gUgBW1mY gugbw1my4 = XV9Gj7ty.f6rOkeW;
            XV9Gj7ty.f6rOkeW(guo9vfan, rqxaqq, new a9JyKR(bkXrj82, A05T2PMh, "photo_relief_memory", 4));
            throw e3;
        }
    }

    public static void Je7HgT(ByteArrayOutputStream byteArrayOutputStream, int i, PVgTG89K pVgTG89K) {
        int i2 = pVgTG89K.HFMOOd6dn;
        byte[] bArr = new byte[(((Integer.bitCount(i & (-2)) * i2) + 7) & (-8)) / 8];
        for (Map.Entry entry : pVgTG89K.ADIKda.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (i4 != 1 && (i4 & i) != 0) {
                    if ((i4 & intValue2) == i4) {
                        int i5 = (i3 * i2) + intValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) ((1 << (i5 % 8)) | bArr[i6]);
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static final long K9OlLG(FIA8Zj fIA8Zj) {
        return ModelVideoImportPipeline.RJNeFuOXC(fIA8Zj.ETXmI() * fIA8Zj.K9OlLG()) + (fIA8Zj.QVd7WzeM() * fIA8Zj.K9OlLG());
    }

    public static byte[] LyrUgTu(PVgTG89K[] pVgTG89KArr, byte[] bArr) {
        int i = 0;
        int i2 = 0;
        for (PVgTG89K pVgTG89K : pVgTG89KArr) {
            i2 += ((((pVgTG89K.HFMOOd6dn * 2) + 7) & (-8)) / 8) + (pVgTG89K.l844Z * 2) + v1apS(bArr, pVgTG89K.f6rOkeW, pVgTG89K.whjgU).getBytes(StandardCharsets.UTF_8).length + 16 + pVgTG89K.UgSSdblux;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i2);
        if (Arrays.equals(bArr, EffectDef_dw.pCMOplmOO)) {
            int length = pVgTG89KArr.length;
            while (i < length) {
                PVgTG89K pVgTG89K2 = pVgTG89KArr[i];
                VIhQS3(byteArrayOutputStream, pVgTG89K2, v1apS(bArr, pVgTG89K2.f6rOkeW, pVgTG89K2.whjgU));
                A05T2PMh(byteArrayOutputStream, pVgTG89K2);
                i++;
            }
        } else {
            for (PVgTG89K pVgTG89K3 : pVgTG89KArr) {
                VIhQS3(byteArrayOutputStream, pVgTG89K3, v1apS(bArr, pVgTG89K3.f6rOkeW, pVgTG89K3.whjgU));
            }
            int length2 = pVgTG89KArr.length;
            while (i < length2) {
                A05T2PMh(byteArrayOutputStream, pVgTG89KArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == i2) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i2);
    }

    public static float NypfFTf(yNf4kkN ynf4kkn, float f) {
        ynf4kkn.getClass();
        float f2 = ynf4kkn.l844Z;
        float f3 = TimelineKeyframeEngine.ezDzCv6;
        float f4 = (f2 <= TimelineKeyframeEngine.ezDzCv6 || (ynf4kkn.ul9uLJUM >>> 24) == 0) ? 0.0f : f2 * f;
        if (f4 <= TimelineKeyframeEngine.ezDzCv6) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        int i = mVQWyj.whjgU[ynf4kkn.rj2oTU.ordinal()];
        if (i == 1) {
            f3 = f4;
        } else if (i == 2) {
            f3 = f4 / 2.0f;
        } else if (i != 3) {
            Analytics_hLre3N.ADIKda();
            return TimelineKeyframeEngine.ezDzCv6;
        }
        return (f3 * (ynf4kkn.rGxYDgGQl == dJBiaVVI.MITER ? 4.0f : 1.0f)) + 1.0f;
    }

    public static PVgTG89K[] Nz1TwXGk(ByteArrayInputStream byteArrayInputStream, int i, PVgTG89K[] pVgTG89KArr) {
        if (byteArrayInputStream.available() == 0) {
            return new PVgTG89K[0];
        }
        if (i != pVgTG89KArr.length) {
            Analytics_xd5R7wH.UgSSdblux("Mismatched number Ads_of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int DeqBrqJkz = (int) EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 2);
            iArr[i2] = (int) EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 2);
            strArr[i2] = new String(EffectDef_b22.jFnKp(byteArrayInputStream, DeqBrqJkz), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            PVgTG89K pVgTG89K = pVgTG89KArr[i3];
            if (!pVgTG89K.whjgU.equals(strArr[i3])) {
                Analytics_xd5R7wH.UgSSdblux("Order Ads_of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            pVgTG89K.l844Z = i4;
            pVgTG89K.pCMOplmOO = lfEweIeJ(byteArrayInputStream, i4);
        }
        return pVgTG89KArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:226:0x03b2, code lost:
    
        if (r0.pCMOplmOO.contains(r12) != false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x03e2, code lost:
    
        if (defpackage.NVHKIx9A.ul9uLJUM.f6rOkeW(r12) == false) goto L165;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AQxJ86p36 O6GpiiET(Gs0LuPN gs0LuPN) {
        Object qTFpCLH;
        Character ch;
        owCtUf LyrUgTu2 = gs0LuPN.LyrUgTu("nodes");
        keVpa kevpa = null;
        if (LyrUgTu2 != null) {
            ArrayList arrayList = LyrUgTu2.f6rOkeW;
            owCtUf LyrUgTu3 = gs0LuPN.LyrUgTu("skins");
            if (LyrUgTu3 != null) {
                ArrayList arrayList2 = LyrUgTu3.f6rOkeW;
                int size = arrayList.size();
                if (1 > size || size >= 4097 || arrayList2.size() > 4096) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
                HashSet hashSet = new HashSet();
                int size2 = arrayList2.size();
                for (int i = 0; i < size2; i++) {
                    owCtUf l844Z2 = LyrUgTu3.ul9uLJUM(i).l844Z("joints");
                    int size3 = l844Z2.f6rOkeW.size();
                    for (int i2 = 0; i2 < size3; i2++) {
                        int ezDzCv62 = l844Z2.ezDzCv6(i2);
                        if (ezDzCv62 < 0 || ezDzCv62 >= arrayList.size()) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return null;
                        }
                        hashSet.add(Integer.valueOf(ezDzCv62));
                    }
                }
                if (!hashSet.isEmpty()) {
                    int size4 = arrayList.size();
                    int[] iArr = new int[size4];
                    for (int i3 = 0; i3 < size4; i3++) {
                        iArr[i3] = -1;
                    }
                    for (int i4 = 0; i4 < size4; i4++) {
                        owCtUf LyrUgTu4 = LyrUgTu2.ul9uLJUM(i4).LyrUgTu("children");
                        if (LyrUgTu4 != null) {
                            int size5 = LyrUgTu4.f6rOkeW.size();
                            for (int i5 = 0; i5 < size5; i5++) {
                                int ezDzCv63 = LyrUgTu4.ezDzCv6(i5);
                                if (ezDzCv63 < 0 || ezDzCv63 >= size4 || ezDzCv63 == i4 || iArr[ezDzCv63] >= 0) {
                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                    return null;
                                }
                                iArr[ezDzCv63] = i4;
                            }
                        }
                    }
                    for (int i6 = 0; i6 < size4; i6++) {
                        int i7 = i6;
                        int Ads_i8 = 0;
                        while (i7 >= 0) {
                            int UI_i9 = Ads_i8 + 1;
                            if (Ads_i8 > arrayList.size()) {
                                Analytics_hLre3N.wZgCypW("Cyclic rig");
                                return null;
                            }
                            i7 = iArr[i7];
                            Ads_i8 = UI_i9;
                        }
                    }
                    int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(hashSet, 10));
                    if (ABtCvv < 16) {
                        ABtCvv = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        int intValue = ((Number) next).intValue();
                        linkedHashMap.put(next, LyrUgTu2.ul9uLJUM(intValue).rj2oTU("name", "Bone " + intValue));
                    }
                    List kpJ6UDC = BVWVeKmIb.kpJ6UDC(hashSet);
                    ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(kpJ6UDC, 10));
                    Iterator it2 = kpJ6UDC.iterator();
                    while (it2.hasNext()) {
                        int intValue2 = ((Number) it2.next()).intValue();
                        int i10 = iArr[intValue2];
                        while (i10 >= 0 && !hashSet.contains(Integer.valueOf(i10))) {
                            i10 = iArr[i10];
                        }
                        String valueOf = String.valueOf(intValue2);
                        String str = (String) P70L5.EdgpIq(Integer.valueOf(intValue2), linkedHashMap);
                        Integer valueOf2 = Integer.valueOf(i10);
                        if (i10 < 0) {
                            valueOf2 = null;
                        }
                        arrayList3.add(new Ary37(valueOf, str, valueOf2 != null ? valueOf2.toString() : null, false, null));
                    }
                    try {
                        qTFpCLH = new d7igh(arrayList3).yzolvGg();
                    } catch (Throwable th) {
                        qTFpCLH = new DataModel_QTFpCLH(th);
                    }
                    if (qTFpCLH instanceof DataModel_QTFpCLH) {
                        qTFpCLH = null;
                    }
                    X6fMYNBX x6fMYNBX = (X6fMYNBX) qTFpCLH;
                    DataModel_eQlr9C eqlr9c = NVHKIx9A.f6rOkeW;
                    List<DataModel_yluye> list = iSrlW8ZYG.ADIKda;
                    if (x6fMYNBX != null) {
                        keVpa yzolvGg2 = Timeline_xc1.yzolvGg();
                        QYVbb qYVbb = x6fMYNBX.l844Z;
                        String str2 = qYVbb.f6rOkeW;
                        QYVbb qYVbb2 = x6fMYNBX.UgSSdblux;
                        X6fMYNBX.f6rOkeW(yzolvGg2, str2, qYVbb2.f6rOkeW);
                        X6fMYNBX.f6rOkeW(yzolvGg2, qYVbb.whjgU, qYVbb2.whjgU);
                        X6fMYNBX.f6rOkeW(yzolvGg2, qYVbb.ezDzCv6, qYVbb2.ezDzCv6);
                        X6fMYNBX.f6rOkeW(yzolvGg2, qYVbb.ul9uLJUM, qYVbb2.ul9uLJUM);
                        X6fMYNBX.f6rOkeW(yzolvGg2, qYVbb.l844Z, qYVbb2.l844Z);
                        X6fMYNBX.f6rOkeW(yzolvGg2, qYVbb.UgSSdblux, qYVbb2.UgSSdblux);
                        X6fMYNBX.f6rOkeW(yzolvGg2, qYVbb.HFMOOd6dn, qYVbb2.HFMOOd6dn);
                        X6fMYNBX.f6rOkeW(yzolvGg2, qYVbb.pCMOplmOO, qYVbb2.pCMOplmOO);
                        OymPr oymPr = nzLX2USK.wZgCypW;
                        oymPr.getClass();
                        BKDHLJ bkdhlj = new BKDHLJ(oymPr);
                        while (bkdhlj.hasNext()) {
                            nzLX2USK nzlx2usk = (nzLX2USK) bkdhlj.next();
                            List list2 = (List) qYVbb.ADIKda.get(nzlx2usk);
                            if (list2 == null) {
                                list2 = list;
                            }
                            List list3 = (List) qYVbb2.ADIKda.get(nzlx2usk);
                            if (list3 == null) {
                                list3 = list;
                            }
                            int min = Math.min(list2.size(), list3.size());
                            for (int i11 = 0; i11 < min; i11++) {
                                X6fMYNBX.f6rOkeW(yzolvGg2, (String) list2.get(i11), (String) list3.get(i11));
                            }
                        }
                        kevpa = Timeline_xc1.AAWjF6fH(yzolvGg2);
                    }
                    if (kevpa != null) {
                        list = kevpa;
                    }
                    HashMap hashMap = new HashMap();
                    Iterator it3 = oq9Xze3p.w1oFEcp8(Boolean.FALSE, Boolean.TRUE).iterator();
                    while (it3.hasNext()) {
                        boolean booleanValue = ((Boolean) it3.next()).booleanValue();
                        HashMap hashMap2 = new HashMap();
                        int size6 = arrayList3.size();
                        int i12 = 0;
                        while (i12 < size6) {
                            Object obj = arrayList3.get(i12);
                            i12++;
                            Ary37 ary37 = (Ary37) obj;
                            if (!hashMap.containsKey(ary37.f6rOkeW)) {
                                Set set = TlNu9WR.l844Z;
                                String str3 = ary37.whjgU;
                                TlNu9WR EdgpIq = Timeline_lw0.EdgpIq(booleanValue ? NVHKIx9A.ezDzCv6(str3) : NVHKIx9A.f6rOkeW(str3));
                                String str4 = EdgpIq.ul9uLJUM;
                                if (str4 != null && (ch = EdgpIq.f6rOkeW) != null) {
                                    Object obj2 = hashMap2.get(str4);
                                    if (obj2 == null) {
                                        obj2 = new ArrayList();
                                        hashMap2.put(str4, obj2);
                                    }
                                    ((List) obj2).add(new DataModel_yluye(ary37.f6rOkeW, ch));
                                }
                            }
                        }
                        for (Object obj3 : hashMap2.values()) {
                            obj3.getClass();
                            List list4 = (List) obj3;
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj4 : list4) {
                                if (((Character) ((DataModel_yluye) obj4).AAWjF6fH).charValue() == 'l') {
                                    arrayList4.add(obj4);
                                }
                            }
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj5 : list4) {
                                if (((Character) ((DataModel_yluye) obj5).AAWjF6fH).charValue() == 'r') {
                                    arrayList5.add(obj5);
                                }
                            }
                            if (arrayList4.size() == 1 && arrayList5.size() == 1 && !EffectDef_kpF3wsvz.efpUr(((DataModel_yluye) arrayList4.get(0)).ADIKda, ((DataModel_yluye) arrayList5.get(0)).ADIKda)) {
                                hashMap.put(((DataModel_yluye) arrayList4.get(0)).ADIKda, ((DataModel_yluye) arrayList5.get(0)).ADIKda);
                                hashMap.put(((DataModel_yluye) arrayList5.get(0)).ADIKda, ((DataModel_yluye) arrayList4.get(0)).ADIKda);
                            }
                        }
                    }
                    for (DataModel_yluye yluyeVar : list) {
                        String str5 = (String) yluyeVar.ADIKda;
                        String str6 = (String) yluyeVar.AAWjF6fH;
                        if (!EffectDef_kpF3wsvz.efpUr(str5, str6) && !hashMap.containsKey(str5) && !hashMap.containsKey(str6)) {
                            hashMap.put(str5, str6);
                            hashMap.put(str6, str5);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
                    int size7 = arrayList3.size();
                    int i13 = 0;
                    while (i13 < size7) {
                        Object obj6 = arrayList3.get(i13);
                        i13++;
                        Ary37 ary372 = (Ary37) obj6;
                        J2DyI j2DyI = J2DyI.AAWjF6fH;
                        J2DyI j2DyI2 = J2DyI.QVd7WzeM;
                        J2DyI j2DyI3 = J2DyI.ADIKda;
                        if (x6fMYNBX != null) {
                            String str7 = ary372.f6rOkeW;
                            str7.getClass();
                            if (!x6fMYNBX.HFMOOd6dn.contains(str7)) {
                            }
                            j2DyI = j2DyI3;
                        } else {
                            DataModel_eQlr9C eqlr9c2 = NVHKIx9A.f6rOkeW;
                            String str8 = ary372.whjgU;
                            str8.getClass();
                            String whjgU2 = NVHKIx9A.whjgU(str8);
                            if (!NVHKIx9A.l844Z.f6rOkeW(whjgU2)) {
                                if (!NVHKIx9A.ezDzCv6.f6rOkeW(whjgU2)) {
                                    if (!NVHKIx9A.whjgU.f6rOkeW(whjgU2)) {
                                    }
                                }
                            }
                            j2DyI = j2DyI2;
                        }
                        boolean Ads_z = j2DyI == j2DyI3;
                        String str9 = (String) hashMap.get(ary372.f6rOkeW);
                        String str10 = ary372.f6rOkeW;
                        String str11 = ary372.whjgU;
                        String str12 = ary372.ezDzCv6;
                        str10.getClass();
                        str11.getClass();
                        arrayList6.add(new Ary37(str10, str11, str12, Ads_z, str9, j2DyI));
                    }
                    return new AQxJ86p36(arrayList6, x6fMYNBX);
                }
            }
        }
        return null;
    }

    public static R7ZJN QVd7WzeM(PoseTrack_gUo9vfan guo9vfan) {
        guo9vfan.getClass();
        Integer num = guo9vfan.qLct9R1Ik.f6rOkeW;
        Object obj = null;
        if (num == null) {
            return null;
        }
        int intValue = num.intValue();
        Iterator it = guo9vfan.VqSO4Lt.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((R7ZJN) next).f6rOkeW == intValue) {
                obj = next;
                break;
            }
        }
        return (R7ZJN) obj;
    }

    public static void QsFrG(Context context, boolean Ads_z) {
        synchronized (QVd7WzeM) {
            try {
                if (AAWjF6fH == null) {
                    AAWjF6fH = new MediaCodec_wx1(context);
                }
                w42 w42Var = ADIKda;
                if (w42Var == null || ((w42Var.ADIKda() && !ADIKda.AAWjF6fH()) || (Ads_z && ADIKda.ADIKda()))) {
                    try {
                        MediaCodec_wx1 wx1Var = AAWjF6fH;
                        GLRender_Nah0nt.rGxYDgGQl(wx1Var, "the appSetIdClient shouldn't be null");
                        ADIKda = wx1Var.ul9uLJUM();
                    } catch (ArrayIndexOutOfBoundsException e) {
                        String message = e.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 31);
                        sb.append("Failed to get app set ID info: ");
                        sb.append(message);
                        s90.f6rOkeW(sb.toString());
                        ADIKda = PoseTrack_RG1xsfDXV.LyrUgTu(e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0245  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void UgSSdblux(List list, String str, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2;
        ss1 ss1Var;
        ss1 ss1Var2;
        int hashCode;
        a9wpCYS.tGbU5au(-1599779042);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean ADIKda2 = a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var3 = FIgRr.f6rOkeW;
            if (ADIKda2 || NypfFTf == ss1Var3) {
                ss1Var = ss1Var3;
                SLua6ZE sLua6ZE = new SLua6ZE(1, clntcv2m, clnTCv2M.class, "effectLabel", "effectLabel(Ljava/lang/String;)Ljava/lang/String;", 0, 0, 11);
                a9wpCYS.IlzY9q(sLua6ZE);
                NypfFTf = sLua6ZE;
            } else {
                ss1Var = ss1Var3;
            }
            QfjWaFuW1 qfjWaFuW1 = (igZqu) NypfFTf;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 0);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
            ss1 ss1Var4 = ss1Var;
            int i3 = i2;
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, ((i2 >> 3) & 14) | 1597824, 0, 262058);
            a9wpCYS2 = a9wpCYS;
            xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(EffectDef_yk.vnhhF08tq(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), PoseTrack_fr1.QVd7WzeM(a9wpCYS2)), TimelineKeyframeEngine.ezDzCv6, 6.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13);
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 6);
            int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi3);
            }
            Iterator qLct9R1Ik2 = v9PYFr2V.qLct9R1Ik(a9wpCYS2, hnbcH2, b4nhmkOZi4, 1987380408, list);
            while (qLct9R1Ik2.hasNext()) {
                uhcXuDzt0 uhcxudzt0 = (uhcXuDzt0) qLct9R1Ik2.next();
                xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(ag92vGOx1, kw71SC.whjgU(7.0f)), XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z);
                int i4 = i3;
                boolean ADIKda3 = ((i4 & 896) == 256) | a9wpCYS2.ADIKda(uhcxudzt0);
                Object NypfFTf2 = a9wpCYS2.NypfFTf();
                if (ADIKda3) {
                    ss1Var2 = ss1Var4;
                } else {
                    ss1Var2 = ss1Var4;
                    if (NypfFTf2 != ss1Var2) {
                        xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf2, 15), 12.0f, 7.0f);
                        BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                        hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW2);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.tbvUv();
                        } else {
                            a9wpCYS2.ETXmI(kJ6awnFR52);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg4);
                        PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                        if (!a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi5);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH3);
                        i3 = i4;
                        ss1Var4 = ss1Var2;
                        PoseTrack_SOH0xex.whjgU((String) ((dLG4I) qfjWaFuW1).invoke(uhcxudzt0.whjgU), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
                        a9wpCYS2 = a9wpCYS;
                        a9wpCYS2.VqSO4Lt(true);
                    }
                }
                NypfFTf2 = new Q4tmNhX(dlg4i, 17, uhcxudzt0);
                a9wpCYS2.IlzY9q(NypfFTf2);
                xxxBs8 wZgCypW22 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf2, 15), 12.0f, 7.0f);
                BrWb7v ul9uLJUM22 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg42 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH32 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW22);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR522 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM22);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg42);
                PoseTrack_B4nhmkOZi b4nhmkOZi52 = aeKBw8qF.HFMOOd6dn;
                if (!a9wpCYS2.w1oFEcp8) {
                }
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi52);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH32);
                i3 = i4;
                ss1Var4 = ss1Var2;
                PoseTrack_SOH0xex.whjgU((String) ((dLG4I) qfjWaFuW1).invoke(uhcxudzt0.whjgU), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(true);
            }
            x81uH1X.qLct9R1Ik(a9wpCYS2, false, true, true);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new q7YVfqnro(list, str, dlg4i, i, 0);
        }
    }

    public static final void UhKhm3qDn(long j, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            Trace.setCounter(str, j);
        }
    }

    public static void VIhQS3(ByteArrayOutputStream byteArrayOutputStream, PVgTG89K pVgTG89K, String str) {
        Charset charset = StandardCharsets.UTF_8;
        EffectDef_b22.VIhQS3(byteArrayOutputStream, str.getBytes(charset).length);
        EffectDef_b22.VIhQS3(byteArrayOutputStream, pVgTG89K.l844Z);
        EffectDef_b22.A05T2PMh(byteArrayOutputStream, pVgTG89K.UgSSdblux, 4);
        EffectDef_b22.A05T2PMh(byteArrayOutputStream, pVgTG89K.ezDzCv6, 4);
        EffectDef_b22.A05T2PMh(byteArrayOutputStream, pVgTG89K.HFMOOd6dn, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static final File VqSO4Lt(Context context, String str) {
        context.getClass();
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(str));
    }

    public static final PKZt48 YjE2wtb2() {
        PKZt48 pKZt48 = wZgCypW;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.PlayArrow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(8.0f, 5.0f));
        arrayList.add(new pcf73e(14.0f));
        arrayList.add(new uonzo3H5s(11.0f, -7.0f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        wZgCypW = whjgU2;
        return whjgU2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:268:0x0701, code lost:
    
        if (defpackage.OxPs1.whjgU(r14.f6rOkeW, r8) != false) goto L372;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x045d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x055d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05af A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x073b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0762 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0777  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0785 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x07ae A[LOOP:6: B:286:0x07a8->B:288:0x07ae, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x07bf  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x07c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0808 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x08c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x05f8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x03c8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0391 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x036f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(final List list, final dLG4I dlg4i, final Object obj, final DzgBfVgY dzgBfVgY, final dLG4I dlg4i2, final long j, final long j2, final dLG4I dlg4i3, final dLG4I dlg4i4, final HZG6iE9 hZG6iE9, final dLG4I dlg4i5, final dLG4I dlg4i6, final dLG4I dlg4i7, final HZG6iE9 hZG6iE92, final OeH2scV0n oeH2scV0n, final dLG4I dlg4i8, final dLG4I dlg4i9, final OeH2scV0n oeH2scV0n2, final OeH2scV0n oeH2scV0n3, final int i, final OeH2scV0n oeH2scV0n4, final String str, final dLG4I dlg4i10, final HZG6iE9 hZG6iE93, final dLG4I dlg4i11, final HZG6iE9 hZG6iE94, final GDlMcAC gDlMcAC, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i2, final int i3) {
        Object obj2;
        iSrlW8ZYG isrlw8zyg;
        iSrlW8ZYG isrlw8zyg2;
        bcOBOeMNL bcoboemnl;
        Collection UhKhm3qDn;
        Iterator it;
        Object obj3;
        List list2;
        Iterator it2;
        List list3;
        Object obj4;
        DzgBfVgY dzgBfVgY2;
        DzgBfVgY dzgBfVgY3;
        String str2;
        Integer valueOf;
        boolean ADIKda2;
        Object NypfFTf;
        Object obj5;
        String str3;
        Integer num;
        i54hsDt i54hsdt;
        HyAptSK hyAptSK;
        bcOBOeMNL bcoboemnl2;
        bcOBOeMNL bcoboemnl3;
        bcOBOeMNL bcoboemnl4;
        bcOBOeMNL bcoboemnl5;
        boolean Ads_z;
        HyAptSK hyAptSK2;
        boolean z2;
        boolean ADIKda3;
        Object NypfFTf2;
        HyAptSK hyAptSK3;
        bcOBOeMNL bcoboemnl6;
        bcOBOeMNL bcoboemnl7;
        List list4;
        String str4;
        bcOBOeMNL bcoboemnl8;
        boolean HFMOOd6dn2;
        String str5;
        Object qf5xmecVar;
        Object obj6;
        bcOBOeMNL bcoboemnl9;
        int i4;
        int i5;
        HyAptSK hyAptSK4;
        List list5;
        bcOBOeMNL bcoboemnl10;
        bcOBOeMNL bcoboemnl11;
        bcOBOeMNL bcoboemnl12;
        bcOBOeMNL bcoboemnl13;
        boolean HFMOOd6dn3;
        Object NypfFTf3;
        boolean z3;
        Object NypfFTf4;
        Iterator it3;
        Object obj7;
        HyAptSK hyAptSK5;
        bcOBOeMNL bcoboemnl14;
        bcOBOeMNL bcoboemnl15;
        bcOBOeMNL bcoboemnl16;
        bcOBOeMNL bcoboemnl17;
        int i6;
        HyAptSK hyAptSK6;
        bcOBOeMNL bcoboemnl18;
        PoseTrack_A9wpCYS a9wpCYS2;
        boolean Ads_z4;
        boolean z5;
        boolean HFMOOd6dn4;
        Object NypfFTf5;
        HyAptSK hyAptSK7;
        boolean HFMOOd6dn5;
        Object NypfFTf6;
        boolean HFMOOd6dn6;
        Object NypfFTf7;
        i54hsDt i54hsdt2;
        uHflR UgSSdblux2;
        ArrayList arrayList;
        Iterator it4;
        Object NypfFTf8;
        boolean ADIKda4;
        Object NypfFTf9;
        i54hsDt i54hsdt3;
        uHflR uhflr;
        ArrayList arrayList2;
        PoseTrack_A9wpCYS a9wpCYS3;
        bcOBOeMNL bcoboemnl19;
        bcOBOeMNL bcoboemnl20;
        bcOBOeMNL bcoboemnl21;
        final bcOBOeMNL bcoboemnl22;
        bcOBOeMNL bcoboemnl23;
        final uHflR uhflr2;
        i54hsDt i54hsdt4;
        PoseTrack_I5TUgJER ABtCvv;
        i54hsDt i54hsdt5;
        PoseTrack_I5TUgJER i5TUgJER;
        String str6;
        DzgBfVgY dzgBfVgY4;
        dlg4i.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        dlg4i4.getClass();
        hZG6iE9.getClass();
        dlg4i5.getClass();
        oeH2scV0n.getClass();
        dlg4i8.getClass();
        oeH2scV0n2.getClass();
        oeH2scV0n3.getClass();
        oeH2scV0n4.getClass();
        a9wpCYS.tGbU5au(1926179837);
        int i7 = i2 | (a9wpCYS.ADIKda(list) ? 4 : 2) | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(dzgBfVgY) ? 2048 : 1024) | (a9wpCYS.UgSSdblux(j) ? 131072 : 65536) | (a9wpCYS.UgSSdblux(j2) ? 1048576 : 524288) | (a9wpCYS.ADIKda(dlg4i3) ? 8388608 : 4194304) | (a9wpCYS.ADIKda(dlg4i4) ? 67108864 : 33554432) | (a9wpCYS.ADIKda(hZG6iE9) ? 536870912 : 268435456);
        int Ads_i8 = 24576 | (a9wpCYS.ADIKda(dlg4i5) ? (char) 4 : (char) 2) | (a9wpCYS.ADIKda(dlg4i6) ? 32 : 16);
        boolean ADIKda5 = a9wpCYS.ADIKda(dlg4i7);
        int UI_i9 = Token.CATCH;
        int i10 = Ads_i8 | (ADIKda5 ? 256 : 128) | (a9wpCYS.ADIKda(hZG6iE92) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i8) ? 131072 : 65536) | (a9wpCYS.ADIKda(dlg4i9) ? 1048576 : 524288) | (a9wpCYS.ADIKda(oeH2scV0n2) ? 8388608 : 4194304) | (a9wpCYS.ADIKda(oeH2scV0n3) ? (char) 0 : (char) 0) | (a9wpCYS.l844Z(i) ? (char) 0 : (char) 0);
        int i11 = (i3 & 6) == 0 ? (a9wpCYS.ADIKda(oeH2scV0n4) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i11 |= a9wpCYS.HFMOOd6dn(str) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            if (a9wpCYS.ADIKda(dlg4i10)) {
                UI_i9 = 256;
            }
            i11 |= UI_i9;
        }
        if ((i3 & 3072) == 0) {
            i11 |= a9wpCYS.ADIKda(hZG6iE93) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i11 |= a9wpCYS.ADIKda(dlg4i11) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i11 |= a9wpCYS.ADIKda(hZG6iE94) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i11 |= a9wpCYS.ADIKda(gDlMcAC) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i11 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 8388608 : 4194304;
        }
        int i12 = i11;
        if (a9wpCYS.EdgpIq(i7 & 1, ((i7 & 306783251) == 306783250 && (i10 & 306783379) == 306783378 && (i12 & 4793491) == 4793490) ? false : true)) {
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            i54hsDt QVd7WzeM2 = PoseTrack_fr1.QVd7WzeM(a9wpCYS);
            int i13 = i12 & Token.DOT;
            boolean z6 = i13 == 32;
            Object NypfFTf10 = a9wpCYS.NypfFTf();
            boolean z7 = z6;
            Object obj8 = FIgRr.f6rOkeW;
            PoseTrack_I5TUgJER i5TUgJER2 = null;
            if (z7 || NypfFTf10 == obj8) {
                NypfFTf10 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf10);
            }
            bcOBOeMNL bcoboemnl24 = (bcOBOeMNL) NypfFTf10;
            boolean z8 = i13 == 32;
            Object NypfFTf11 = a9wpCYS.NypfFTf();
            if (z8 || NypfFTf11 == obj8) {
                NypfFTf11 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf11);
            }
            bcOBOeMNL bcoboemnl25 = (bcOBOeMNL) NypfFTf11;
            boolean z9 = i13 == 32;
            Object NypfFTf12 = a9wpCYS.NypfFTf();
            if (z9 || NypfFTf12 == obj8) {
                NypfFTf12 = EffectDef_lpDEzQ097.Nz1TwXGk(u3kuG.ADIKda);
                a9wpCYS.IlzY9q(NypfFTf12);
            }
            bcOBOeMNL bcoboemnl26 = (bcOBOeMNL) NypfFTf12;
            boolean z10 = i13 == 32;
            Object NypfFTf13 = a9wpCYS.NypfFTf();
            if (z10 || NypfFTf13 == obj8) {
                NypfFTf13 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf13);
            }
            bcOBOeMNL bcoboemnl27 = (bcOBOeMNL) NypfFTf13;
            boolean z11 = i13 == 32;
            Object NypfFTf14 = a9wpCYS.NypfFTf();
            if (z11 || NypfFTf14 == obj8) {
                NypfFTf14 = EffectDef_lpDEzQ097.Nz1TwXGk(0);
                a9wpCYS.IlzY9q(NypfFTf14);
            }
            bcOBOeMNL bcoboemnl28 = (bcOBOeMNL) NypfFTf14;
            Iterator it5 = list.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    obj2 = null;
                    break;
                }
                Object next = it5.next();
                Iterator it6 = it5;
                if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) next).f6rOkeW, (String) bcoboemnl24.getValue())) {
                    obj2 = next;
                    break;
                }
                it5 = it6;
            }
            HyAptSK hyAptSK8 = (HyAptSK) obj2;
            Set set = OxPs1.f6rOkeW;
            String str7 = hyAptSK8 != null ? hyAptSK8.f6rOkeW : null;
            Iterator it7 = list.iterator();
            int i14 = 0;
            while (true) {
                if (!it7.hasNext()) {
                    i14 = -1;
                    break;
                } else if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) it7.next()).f6rOkeW, str7)) {
                    break;
                } else {
                    i14++;
                }
            }
            int i15 = i14;
            iSrlW8ZYG isrlw8zyg3 = iSrlW8ZYG.ADIKda;
            if (i15 >= 0) {
                JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
                isrlw8zyg = isrlw8zyg3;
                if (JmgJQgjg.pCMOplmOO(((HyAptSK) list.get(i15)).whjgU)) {
                    ArrayList wZgCypW2 = EffectShapeDefinitions.wZgCypW(list);
                    ArrayList EdgpIq = oq9Xze3p.EdgpIq(list.get(i15));
                    int i16 = i15 + 1;
                    int size = list.size();
                    while (true) {
                        if (i16 >= size) {
                            bcoboemnl = bcoboemnl24;
                            break;
                        }
                        int i17 = size;
                        bcoboemnl = bcoboemnl24;
                        if (wZgCypW2.get(i16) == IVy471p.ADIKda) {
                            break;
                        }
                        if (wZgCypW2.get(i16) == IVy471p.AAWjF6fH) {
                            EdgpIq.add(list.get(i16));
                        }
                        i16++;
                        size = i17;
                        bcoboemnl24 = bcoboemnl;
                    }
                    isrlw8zyg2 = EdgpIq;
                    UhKhm3qDn = !isrlw8zyg2.isEmpty() ? oq9Xze3p.UhKhm3qDn(hyAptSK8) : isrlw8zyg2;
                    it = UhKhm3qDn.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj3 = it.next();
                            if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) obj3).f6rOkeW, (String) bcoboemnl25.getValue())) {
                                break;
                            }
                        } else {
                            obj3 = null;
                            break;
                        }
                    }
                    HyAptSK hyAptSK9 = (HyAptSK) obj3;
                    HyAptSK hyAptSK10 = hyAptSK9 != null ? hyAptSK8 : hyAptSK9;
                    list2 = hyAptSK10 == null ? (List) dlg4i.invoke(hyAptSK10) : null;
                    if (list2 == null) {
                        list2 = isrlw8zyg;
                    }
                    it2 = list2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            list3 = list2;
                            obj4 = null;
                            break;
                        } else {
                            obj4 = it2.next();
                            list3 = list2;
                            if (((DzgBfVgY) obj4).yzolvGg() == xvIt4wS4.ADIKda) {
                                break;
                            } else {
                                list2 = list3;
                            }
                        }
                    }
                    dzgBfVgY2 = (DzgBfVgY) obj4;
                    if (dzgBfVgY2 == null) {
                        dzgBfVgY2 = (DzgBfVgY) BVWVeKmIb.Jtx7w0m(list3);
                    }
                    DzgBfVgY dzgBfVgY5 = dzgBfVgY2;
                    if (dzgBfVgY != null) {
                        Object key = dzgBfVgY.getKey();
                        String str8 = key instanceof String ? (String) key : null;
                        if (str8 == null) {
                            str8 = "";
                        }
                        if (str8.startsWith("fx:")) {
                            String IlzY9q = FrFCZD.IlzY9q(str8, "fx:");
                            str6 = FrFCZD.RB9Whqf(IlzY9q, ':', IlzY9q);
                        } else {
                            str6 = null;
                        }
                        if (!UhKhm3qDn.isEmpty()) {
                            Iterator it8 = UhKhm3qDn.iterator();
                            while (it8.hasNext()) {
                                if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) it8.next()).f6rOkeW, str6)) {
                                    dzgBfVgY4 = dzgBfVgY;
                                    break;
                                }
                            }
                        }
                        dzgBfVgY4 = null;
                        if (dzgBfVgY4 != null) {
                            dzgBfVgY3 = dzgBfVgY4;
                            str2 = hyAptSK8 != null ? hyAptSK8.f6rOkeW : null;
                            valueOf = Integer.valueOf(((Number) bcoboemnl28.getValue()).intValue());
                            ADIKda2 = ((i7 & 7168) == 2048) | a9wpCYS.ADIKda(hyAptSK10) | a9wpCYS.ADIKda(dzgBfVgY5);
                            NypfFTf = a9wpCYS.NypfFTf();
                            if (!ADIKda2 || NypfFTf == obj8) {
                                obj5 = obj8;
                                str3 = str2;
                                num = valueOf;
                                i54hsdt = QVd7WzeM2;
                                hyAptSK = hyAptSK8;
                                bcoboemnl2 = bcoboemnl;
                                bcoboemnl3 = bcoboemnl26;
                                bcoboemnl4 = bcoboemnl27;
                                bcoboemnl5 = bcoboemnl28;
                                Ads_z = true;
                                Object jmGljJ = new JmGljJ(hyAptSK10, dzgBfVgY, dzgBfVgY5, dlg4i2, null, 6);
                                hyAptSK2 = hyAptSK10;
                                a9wpCYS.IlzY9q(jmGljJ);
                                NypfFTf = jmGljJ;
                            } else {
                                hyAptSK2 = hyAptSK10;
                                str3 = str2;
                                num = valueOf;
                                obj5 = obj8;
                                i54hsdt = QVd7WzeM2;
                                hyAptSK = hyAptSK8;
                                bcoboemnl2 = bcoboemnl;
                                bcoboemnl3 = bcoboemnl26;
                                bcoboemnl4 = bcoboemnl27;
                                bcoboemnl5 = bcoboemnl28;
                                Ads_z = true;
                            }
                            EffectDef_wMIEmhTEE.nxY6Wnl(str, str3, num, (HZG6iE9) NypfFTf, a9wpCYS);
                            if (!UhKhm3qDn.isEmpty()) {
                                Iterator it9 = UhKhm3qDn.iterator();
                                while (it9.hasNext()) {
                                    if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) it9.next()).f6rOkeW, (String) bcoboemnl25.getValue())) {
                                        z2 = Ads_z;
                                        break;
                                    }
                                }
                            }
                            z2 = false;
                            String str9 = hyAptSK != null ? hyAptSK.f6rOkeW : null;
                            Boolean valueOf2 = Boolean.valueOf(z2);
                            ADIKda3 = a9wpCYS.ADIKda(hyAptSK) | a9wpCYS.pCMOplmOO(z2) | a9wpCYS.HFMOOd6dn(bcoboemnl3) | a9wpCYS.HFMOOd6dn(bcoboemnl25) | a9wpCYS.HFMOOd6dn(bcoboemnl4) | a9wpCYS.HFMOOd6dn(bcoboemnl5);
                            NypfFTf2 = a9wpCYS.NypfFTf();
                            if (!ADIKda3 || NypfFTf2 == obj5) {
                                bcOBOeMNL bcoboemnl29 = bcoboemnl5;
                                bcOBOeMNL bcoboemnl30 = bcoboemnl3;
                                HyAptSK hyAptSK11 = hyAptSK;
                                NypfFTf2 = new NHk3DNyZ3(hyAptSK11, z2, bcoboemnl30, bcoboemnl25, bcoboemnl4, bcoboemnl29, (Skjdi) null);
                                hyAptSK3 = hyAptSK11;
                                bcoboemnl6 = bcoboemnl30;
                                bcoboemnl7 = bcoboemnl29;
                                a9wpCYS.IlzY9q(NypfFTf2);
                            } else {
                                bcoboemnl7 = bcoboemnl5;
                                bcoboemnl6 = bcoboemnl3;
                                hyAptSK3 = hyAptSK;
                            }
                            EffectDef_wMIEmhTEE.DeqBrqJkz(str9, valueOf2, (HZG6iE9) NypfFTf2, a9wpCYS);
                            if (hyAptSK3 != null) {
                                Set set2 = OxPs1.f6rOkeW;
                                list4 = list;
                                str4 = OxPs1.l844Z(hyAptSK3.f6rOkeW, list4);
                            } else {
                                list4 = list;
                                str4 = null;
                            }
                            bcoboemnl8 = bcoboemnl2;
                            HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(bcoboemnl8) | a9wpCYS.HFMOOd6dn(str4) | a9wpCYS.ADIKda(list4) | a9wpCYS.HFMOOd6dn(bcoboemnl6) | a9wpCYS.HFMOOd6dn(bcoboemnl25) | a9wpCYS.HFMOOd6dn(bcoboemnl4) | a9wpCYS.HFMOOd6dn(bcoboemnl7);
                            Object NypfFTf15 = a9wpCYS.NypfFTf();
                            if (!HFMOOd6dn2 || NypfFTf15 == obj5) {
                                Object obj9 = obj5;
                                str5 = str4;
                                List list6 = list4;
                                bcOBOeMNL bcoboemnl31 = bcoboemnl4;
                                obj6 = obj9;
                                bcoboemnl9 = bcoboemnl6;
                                i4 = i12;
                                i5 = i13;
                                hyAptSK4 = hyAptSK2;
                                qf5xmecVar = new qf5xmec(str5, bcoboemnl8, list6, bcoboemnl9, bcoboemnl25, bcoboemnl31, bcoboemnl7, (Skjdi) null);
                                list5 = list6;
                                bcoboemnl10 = bcoboemnl31;
                                bcoboemnl11 = bcoboemnl7;
                                bcoboemnl12 = bcoboemnl8;
                                bcoboemnl13 = bcoboemnl25;
                                a9wpCYS.IlzY9q(qf5xmecVar);
                            } else {
                                bcoboemnl9 = bcoboemnl6;
                                bcoboemnl11 = bcoboemnl7;
                                bcoboemnl10 = bcoboemnl4;
                                i4 = i12;
                                i5 = i13;
                                hyAptSK4 = hyAptSK2;
                                obj6 = obj5;
                                bcoboemnl12 = bcoboemnl8;
                                bcoboemnl13 = bcoboemnl25;
                                str5 = str4;
                                qf5xmecVar = NypfFTf15;
                                list5 = list4;
                            }
                            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) qf5xmecVar, str5);
                            HFMOOd6dn3 = a9wpCYS.HFMOOd6dn((String) bcoboemnl12.getValue()) | (i5 == 32 ? Ads_z : false);
                            NypfFTf3 = a9wpCYS.NypfFTf();
                            if (!HFMOOd6dn3 || NypfFTf3 == obj6) {
                                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.TRUE);
                                a9wpCYS.IlzY9q(NypfFTf3);
                            }
                            bcOBOeMNL bcoboemnl32 = (bcOBOeMNL) NypfFTf3;
                            z3 = i5 == 32 ? Ads_z : false;
                            NypfFTf4 = a9wpCYS.NypfFTf();
                            if (!z3 || NypfFTf4 == obj6) {
                                NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                                a9wpCYS.IlzY9q(NypfFTf4);
                            }
                            bcOBOeMNL bcoboemnl33 = (bcOBOeMNL) NypfFTf4;
                            it3 = list5.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    obj7 = it3.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) obj7).f6rOkeW, (String) bcoboemnl33.getValue())) {
                                        break;
                                    }
                                } else {
                                    obj7 = null;
                                    break;
                                }
                            }
                            hyAptSK5 = (HyAptSK) obj7;
                            if (hyAptSK5 == null) {
                                a9wpCYS.rinpGNjq6(2068457490);
                                a9wpCYS.VqSO4Lt(false);
                                Ads_z4 = false;
                                hyAptSK6 = hyAptSK3;
                                i6 = i4;
                                bcoboemnl14 = bcoboemnl32;
                                bcoboemnl18 = bcoboemnl10;
                                bcoboemnl16 = bcoboemnl11;
                                bcoboemnl17 = bcoboemnl33;
                                a9wpCYS2 = a9wpCYS;
                                bcoboemnl15 = bcoboemnl9;
                            } else {
                                a9wpCYS.rinpGNjq6(2068457491);
                                String ul9uLJUM2 = hyAptSK5.ul9uLJUM();
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj10 : list5) {
                                    String str10 = ul9uLJUM2;
                                    bcOBOeMNL bcoboemnl34 = bcoboemnl9;
                                    if (!EffectDef_kpF3wsvz.efpUr(((HyAptSK) obj10).f6rOkeW, hyAptSK5.f6rOkeW)) {
                                        arrayList3.add(obj10);
                                    }
                                    ul9uLJUM2 = str10;
                                    bcoboemnl9 = bcoboemnl34;
                                }
                                String str11 = ul9uLJUM2;
                                bcOBOeMNL bcoboemnl35 = bcoboemnl9;
                                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
                                int size2 = arrayList3.size();
                                for (int i18 = 0; i18 < size2; i18++) {
                                    arrayList4.add(((HyAptSK) arrayList3.get(i18)).ul9uLJUM());
                                }
                                boolean HFMOOd6dn7 = a9wpCYS.HFMOOd6dn(bcoboemnl33);
                                Object NypfFTf16 = a9wpCYS.NypfFTf();
                                if (HFMOOd6dn7 || NypfFTf16 == obj6) {
                                    NypfFTf16 = new c6RPsOJ(bcoboemnl33, 12);
                                    a9wpCYS.IlzY9q(NypfFTf16);
                                }
                                OeH2scV0n oeH2scV0n5 = (OeH2scV0n) NypfFTf16;
                                boolean HFMOOd6dn8 = ((i4 & 7168) == 2048 ? Ads_z : false) | a9wpCYS.HFMOOd6dn(bcoboemnl33) | a9wpCYS.ADIKda(hyAptSK5);
                                Object NypfFTf17 = a9wpCYS.NypfFTf();
                                if (HFMOOd6dn8 || NypfFTf17 == obj6) {
                                    NypfFTf17 = new M6ZM7EjC(7, hZG6iE93, hyAptSK5, bcoboemnl33);
                                    a9wpCYS.IlzY9q(NypfFTf17);
                                }
                                bcoboemnl14 = bcoboemnl32;
                                bcoboemnl15 = bcoboemnl35;
                                bcoboemnl16 = bcoboemnl11;
                                bcoboemnl17 = bcoboemnl33;
                                i6 = i4;
                                hyAptSK6 = hyAptSK3;
                                bcoboemnl18 = bcoboemnl10;
                                PoseTrack_Ws70Ncn.l844Z(str11, arrayList4, oeH2scV0n5, (dLG4I) NypfFTf17, a9wpCYS, 0);
                                a9wpCYS2 = a9wpCYS;
                                Ads_z4 = false;
                                a9wpCYS2.VqSO4Lt(false);
                            }
                            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i10, a9wpCYS2);
                            if (hyAptSK4 != null && hyAptSK4.ezDzCv6) {
                                List list7 = PoseTrack_nNYZkbiv.f6rOkeW;
                                if (!PoseTrack_nNYZkbiv.whjgU(hyAptSK4.whjgU)) {
                                    Set set3 = OxPs1.f6rOkeW;
                                }
                                z5 = Ads_z;
                                String str12 = hyAptSK4 != null ? hyAptSK4.f6rOkeW : null;
                                Boolean valueOf3 = Boolean.valueOf(z5);
                                Boolean bool = (Boolean) bcoboemnl14.getValue();
                                bool.getClass();
                                HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(nxY6Wnl) | a9wpCYS2.ADIKda(hyAptSK4) | a9wpCYS2.pCMOplmOO(z5) | a9wpCYS2.HFMOOd6dn(bcoboemnl14);
                                NypfFTf5 = a9wpCYS2.NypfFTf();
                                if (!HFMOOd6dn4 || NypfFTf5 == obj6) {
                                    hyAptSK7 = hyAptSK4;
                                    NypfFTf5 = new ZAP5UFT(hyAptSK7, nxY6Wnl, z5, bcoboemnl14, (Skjdi) null);
                                    a9wpCYS2.IlzY9q(NypfFTf5);
                                } else {
                                    hyAptSK7 = hyAptSK4;
                                }
                                EffectDef_wMIEmhTEE.nxY6Wnl(str12, valueOf3, bool, (HZG6iE9) NypfFTf5, a9wpCYS2);
                                HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(nxY6Wnl);
                                NypfFTf6 = a9wpCYS2.NypfFTf();
                                if (!HFMOOd6dn5 || NypfFTf6 == obj6) {
                                    NypfFTf6 = new vQg7V(nxY6Wnl, 21);
                                    a9wpCYS2.IlzY9q(NypfFTf6);
                                }
                                EffectDef_wMIEmhTEE.pCMOplmOO(RHta768t.f6rOkeW, (dLG4I) NypfFTf6, a9wpCYS2);
                                boolean z12 = hyAptSK6 != null ? Ads_z : false;
                                HFMOOd6dn6 = a9wpCYS2.HFMOOd6dn(bcoboemnl12);
                                NypfFTf7 = a9wpCYS2.NypfFTf();
                                if (!HFMOOd6dn6 || NypfFTf7 == obj6) {
                                    NypfFTf7 = new c6RPsOJ(bcoboemnl12, 11);
                                    a9wpCYS2.IlzY9q(NypfFTf7);
                                }
                                i54hsdt2 = i54hsdt;
                                UgSSdblux2 = PoseTrack_O0iJc.UgSSdblux(i54hsdt2, z12, (OeH2scV0n) NypfFTf7, a9wpCYS2);
                                arrayList = new ArrayList(vughN.nRQYckxJL(list5, 10));
                                it4 = list5.iterator();
                                while (it4.hasNext()) {
                                    arrayList.add(((HyAptSK) it4.next()).f6rOkeW);
                                }
                                if (i5 != 32) {
                                    Ads_z = false;
                                }
                                NypfFTf8 = a9wpCYS2.NypfFTf();
                                if (!Ads_z || NypfFTf8 == obj6) {
                                    NypfFTf8 = EffectDef_lpDEzQ097.Nz1TwXGk(BVWVeKmIb.veVFw0SX(arrayList));
                                    a9wpCYS2.IlzY9q(NypfFTf8);
                                }
                                bcOBOeMNL bcoboemnl36 = (bcOBOeMNL) NypfFTf8;
                                ADIKda4 = a9wpCYS2.ADIKda(arrayList) | a9wpCYS2.HFMOOd6dn(bcoboemnl36) | a9wpCYS2.ADIKda(list5) | a9wpCYS2.HFMOOd6dn(bcoboemnl12) | a9wpCYS2.HFMOOd6dn(bcoboemnl15) | a9wpCYS2.HFMOOd6dn(bcoboemnl13) | a9wpCYS2.HFMOOd6dn(bcoboemnl18) | a9wpCYS2.HFMOOd6dn(bcoboemnl16) | a9wpCYS2.HFMOOd6dn(UgSSdblux2);
                                NypfFTf9 = a9wpCYS2.NypfFTf();
                                if (!ADIKda4 || NypfFTf9 == obj6) {
                                    i54hsdt3 = i54hsdt2;
                                    bcOBOeMNL bcoboemnl37 = bcoboemnl12;
                                    uhflr = UgSSdblux2;
                                    arrayList2 = arrayList;
                                    bcOBOeMNL bcoboemnl38 = bcoboemnl13;
                                    List list8 = list5;
                                    bcOBOeMNL bcoboemnl39 = bcoboemnl15;
                                    bcOBOeMNL bcoboemnl40 = bcoboemnl18;
                                    bcOBOeMNL bcoboemnl41 = bcoboemnl16;
                                    a9wpCYS3 = a9wpCYS;
                                    Object fEAMNPWgP = new FEAMNPWgP(arrayList2, uhflr, bcoboemnl36, list8, bcoboemnl37, bcoboemnl39, bcoboemnl38, bcoboemnl40, bcoboemnl41, (Skjdi) null);
                                    bcoboemnl19 = bcoboemnl37;
                                    bcoboemnl20 = bcoboemnl39;
                                    bcoboemnl21 = bcoboemnl38;
                                    bcoboemnl22 = bcoboemnl40;
                                    bcoboemnl23 = bcoboemnl41;
                                    a9wpCYS3.IlzY9q(fEAMNPWgP);
                                    NypfFTf9 = fEAMNPWgP;
                                } else {
                                    i54hsdt3 = i54hsdt2;
                                    bcoboemnl21 = bcoboemnl13;
                                    bcoboemnl19 = bcoboemnl12;
                                    bcoboemnl20 = bcoboemnl15;
                                    bcoboemnl22 = bcoboemnl18;
                                    bcoboemnl23 = bcoboemnl16;
                                    a9wpCYS3 = a9wpCYS2;
                                    uhflr = UgSSdblux2;
                                    arrayList2 = arrayList;
                                }
                                EffectDef_wMIEmhTEE.HyZdy(a9wpCYS3, (HZG6iE9) NypfFTf9, arrayList2);
                                final ArrayList ezDzCv62 = OxPs1.ezDzCv6(list);
                                uhflr2 = uhflr;
                                final bcOBOeMNL bcoboemnl42 = bcoboemnl20;
                                final bcOBOeMNL bcoboemnl43 = bcoboemnl21;
                                i54hsdt4 = i54hsdt3;
                                final bcOBOeMNL bcoboemnl44 = bcoboemnl17;
                                HyAptSK hyAptSK12 = hyAptSK6;
                                final bcOBOeMNL bcoboemnl45 = bcoboemnl19;
                                final bcOBOeMNL bcoboemnl46 = bcoboemnl23;
                                ABtCvv = EffectDef_ahYTF0COw.ABtCvv(2098807083, new YsV9M() { // from class: vhDi48Qjc
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Removed duplicated region for block: B:105:0x01be  */
                                    /* JADX WARN: Removed duplicated region for block: B:106:0x0189  */
                                    /* JADX WARN: Removed duplicated region for block: B:111:0x0147  */
                                    /* JADX WARN: Removed duplicated region for block: B:37:0x0136  */
                                    /* JADX WARN: Removed duplicated region for block: B:39:0x017d  */
                                    /* JADX WARN: Removed duplicated region for block: B:42:0x01bb  */
                                    /* JADX WARN: Removed duplicated region for block: B:48:0x01d6  */
                                    /* JADX WARN: Removed duplicated region for block: B:51:0x0217  */
                                    /* JADX WARN: Removed duplicated region for block: B:68:0x02c0 A[ADDED_TO_REGION] */
                                    /* JADX WARN: Removed duplicated region for block: B:72:0x02e8 A[ADDED_TO_REGION] */
                                    /* JADX WARN: Removed duplicated region for block: B:75:0x0306 A[ADDED_TO_REGION] */
                                    /* JADX WARN: Removed duplicated region for block: B:78:0x0324 A[ADDED_TO_REGION] */
                                    /* JADX WARN: Removed duplicated region for block: B:89:0x0246  */
                                    /* JADX WARN: Removed duplicated region for block: B:90:0x01dd  */
                                    @Override // defpackage.YsV9M
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final Object UgSSdblux(Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16) {
                                        DataModel_yluye yluyeVar;
                                        String str13;
                                        FwjSc fwjSc;
                                        int i19;
                                        EffectDef_mkhcLAB vb7vwAyf;
                                        String str14;
                                        boolean z13;
                                        String ul9uLJUM3;
                                        Object obj17;
                                        boolean z14;
                                        boolean z15;
                                        OeH2scV0n oeH2scV0n6;
                                        OeH2scV0n oeH2scV0n7;
                                        String str15;
                                        OeH2scV0n oeH2scV0n8;
                                        boolean z16;
                                        clnTCv2M clntcv2m2;
                                        String txjLFkfK;
                                        boolean z17;
                                        int i20;
                                        OeH2scV0n oeH2scV0n9;
                                        boolean HFMOOd6dn9;
                                        Object NypfFTf18;
                                        boolean z18;
                                        Object obj18;
                                        boolean HFMOOd6dn10;
                                        Object NypfFTf19;
                                        boolean HFMOOd6dn11;
                                        Object NypfFTf20;
                                        boolean HFMOOd6dn12;
                                        Object NypfFTf21;
                                        final HyAptSK hyAptSK13 = (HyAptSK) obj11;
                                        final boolean booleanValue = ((Boolean) obj12).booleanValue();
                                        xxxBs8 xxxbs82 = (xxxBs8) obj13;
                                        boolean booleanValue2 = ((Boolean) obj14).booleanValue();
                                        PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj15;
                                        int intValue = ((Integer) obj16).intValue();
                                        hyAptSK13.getClass();
                                        xxxbs82.getClass();
                                        final List list9 = list;
                                        Iterator it10 = list9.iterator();
                                        int DataModel_i21 = 0;
                                        while (true) {
                                            if (!it10.hasNext()) {
                                                DataModel_i21 = -1;
                                                break;
                                            }
                                            if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) it10.next()).f6rOkeW, hyAptSK13.f6rOkeW)) {
                                                break;
                                            }
                                            DataModel_i21++;
                                        }
                                        IVy471p iVy471p = (IVy471p) BVWVeKmIb.rhcemTaC(ezDzCv62, DataModel_i21);
                                        boolean z19 = iVy471p == IVy471p.QVd7WzeM;
                                        boolean z20 = (((Collection) dlg4i.invoke(hyAptSK13)).isEmpty() && ((Collection) dlg4i5.invoke(hyAptSK13)).isEmpty() && ((Map) dlg4i6.invoke(hyAptSK13)).isEmpty() && ((Collection) dlg4i7.invoke(hyAptSK13)).isEmpty()) ? false : true;
                                        String str16 = hyAptSK13.whjgU;
                                        t1WXl4G t1wxl4g = t1WXl4G.whjgU;
                                        boolean ezDzCv63 = t1wxl4g.ezDzCv6(str16);
                                        boolean z21 = EffectDef_X5eGk7w.whjgU(str16) != null;
                                        String str17 = null;
                                        FwjSc l844Z2 = ezDzCv63 ? t1wxl4g.l844Z(str16) : null;
                                        if (ezDzCv63) {
                                            t1wxl4g.f6rOkeW.getClass();
                                            yluyeVar = Timeline_EckHGY.UgSSdblux(str16);
                                        } else {
                                            yluyeVar = null;
                                        }
                                        if (!ezDzCv63) {
                                            vb7vwAyf = new hVK2fdOz(false);
                                        } else {
                                            if (!z21) {
                                                String str18 = "";
                                                if (yluyeVar == null || (str13 = (String) yluyeVar.ADIKda) == null) {
                                                    str13 = "";
                                                }
                                                if (yluyeVar == null || (str14 = (String) yluyeVar.AAWjF6fH) == null) {
                                                    fwjSc = l844Z2;
                                                    if (fwjSc != null) {
                                                        str18 = fwjSc.f6rOkeW;
                                                    }
                                                } else {
                                                    str18 = str14;
                                                    fwjSc = l844Z2;
                                                }
                                                i19 = 1;
                                                vb7vwAyf = (fwjSc != null ? fwjSc.pCMOplmOO : null) == ARK7g.ETXmI ? new Vb7vwAyf(str13, str18) : (fwjSc == null || fwjSc.QVd7WzeM) ? new xRXmKmH(str13, str18) : new FXRKSW(str13, fwjSc.whjgU);
                                                z13 = vb7vwAyf instanceof hVK2fdOz;
                                                ul9uLJUM3 = hyAptSK13.ul9uLJUM();
                                                boolean z22 = !hyAptSK13.ezDzCv6;
                                                int i22 = (z20 || !z13) ? 0 : i19;
                                                obj17 = FIgRr.f6rOkeW;
                                                if (z13) {
                                                    a9wpCYS4.rinpGNjq6(-569986318);
                                                    a9wpCYS4.VqSO4Lt(false);
                                                    z15 = false;
                                                    z14 = z19;
                                                    oeH2scV0n6 = null;
                                                } else {
                                                    a9wpCYS4.rinpGNjq6(-569974568);
                                                    dLG4I dlg4i12 = dlg4i9;
                                                    boolean HFMOOd6dn13 = a9wpCYS4.HFMOOd6dn(dlg4i12) | a9wpCYS4.ADIKda(hyAptSK13);
                                                    Object NypfFTf22 = a9wpCYS4.NypfFTf();
                                                    if (HFMOOd6dn13 || NypfFTf22 == obj17) {
                                                        z14 = z19;
                                                        NypfFTf22 = new xfo6yg(dlg4i12, hyAptSK13, i19);
                                                        a9wpCYS4.IlzY9q(NypfFTf22);
                                                    } else {
                                                        z14 = z19;
                                                    }
                                                    z15 = false;
                                                    a9wpCYS4.VqSO4Lt(false);
                                                    oeH2scV0n6 = (OeH2scV0n) NypfFTf22;
                                                }
                                                if (z13) {
                                                    a9wpCYS4.rinpGNjq6(-569893070);
                                                    a9wpCYS4.VqSO4Lt(z15);
                                                    oeH2scV0n7 = null;
                                                } else {
                                                    a9wpCYS4.rinpGNjq6(-569881165);
                                                    Object obj19 = bcoboemnl44;
                                                    boolean HFMOOd6dn14 = a9wpCYS4.HFMOOd6dn(obj19) | a9wpCYS4.ADIKda(hyAptSK13);
                                                    Object NypfFTf23 = a9wpCYS4.NypfFTf();
                                                    if (HFMOOd6dn14 || NypfFTf23 == obj17) {
                                                        NypfFTf23 = new Q4tmNhX(hyAptSK13, 18, obj19);
                                                        a9wpCYS4.IlzY9q(NypfFTf23);
                                                    }
                                                    a9wpCYS4.VqSO4Lt(false);
                                                    oeH2scV0n7 = (OeH2scV0n) NypfFTf23;
                                                }
                                                int i23 = i22;
                                                boolean z23 = iVy471p != IVy471p.AAWjF6fH;
                                                if (z14 && z13) {
                                                    str15 = ul9uLJUM3;
                                                    oeH2scV0n8 = oeH2scV0n6;
                                                    z16 = false;
                                                } else {
                                                    str15 = ul9uLJUM3;
                                                    oeH2scV0n8 = oeH2scV0n6;
                                                    z16 = true;
                                                }
                                                clntcv2m2 = clntcv2m;
                                                if (z14) {
                                                    clntcv2m2.getClass();
                                                    if (z13) {
                                                        txjLFkfK = null;
                                                    } else if (vb7vwAyf instanceof xRXmKmH) {
                                                        xRXmKmH xrxmkmh = (xRXmKmH) vb7vwAyf;
                                                        txjLFkfK = clntcv2m2.mmKyTe(xrxmkmh.v1apS, xrxmkmh.LjzdkTaiR);
                                                    } else if (vb7vwAyf instanceof Vb7vwAyf) {
                                                        Vb7vwAyf vb7vwAyf2 = (Vb7vwAyf) vb7vwAyf;
                                                        txjLFkfK = clntcv2m2.IxbZx(vb7vwAyf2.v1apS, vb7vwAyf2.LjzdkTaiR);
                                                    } else {
                                                        if (!(vb7vwAyf instanceof FXRKSW)) {
                                                            Analytics_hLre3N.ADIKda();
                                                            return null;
                                                        }
                                                        FXRKSW fxrksw = (FXRKSW) vb7vwAyf;
                                                        txjLFkfK = clntcv2m2.txjLFkfK(fxrksw.v1apS, fxrksw.LjzdkTaiR);
                                                    }
                                                } else {
                                                    txjLFkfK = clntcv2m2.f96LEpA();
                                                }
                                                String str19 = txjLFkfK;
                                                if (z14) {
                                                    z17 = false;
                                                    a9wpCYS4.rinpGNjq6(-569439726);
                                                    a9wpCYS4.VqSO4Lt(false);
                                                    i20 = i23;
                                                    oeH2scV0n9 = null;
                                                } else {
                                                    a9wpCYS4.rinpGNjq6(-569478506);
                                                    dLG4I dlg4i13 = dlg4i11;
                                                    boolean HFMOOd6dn15 = a9wpCYS4.HFMOOd6dn(dlg4i13) | a9wpCYS4.ADIKda(hyAptSK13);
                                                    Object NypfFTf24 = a9wpCYS4.NypfFTf();
                                                    if (HFMOOd6dn15 || NypfFTf24 == obj17) {
                                                        NypfFTf24 = new xfo6yg(dlg4i13, hyAptSK13, 2);
                                                        a9wpCYS4.IlzY9q(NypfFTf24);
                                                    }
                                                    z17 = false;
                                                    a9wpCYS4.VqSO4Lt(false);
                                                    i20 = i23;
                                                    oeH2scV0n9 = (OeH2scV0n) NypfFTf24;
                                                }
                                                String str20 = str15;
                                                String MgROj4h = clntcv2m2.MgROj4h();
                                                if (z13 && ((hVK2fdOz) vb7vwAyf).v1apS) {
                                                    str17 = clntcv2m2.r8XD9sx();
                                                }
                                                if ((((intValue & Token.DOT) ^ 48) > 32 && a9wpCYS4.pCMOplmOO(booleanValue)) || (intValue & 48) == 32) {
                                                    z17 = true;
                                                }
                                                final uHflR uhflr3 = uhflr2;
                                                boolean HFMOOd6dn16 = a9wpCYS4.HFMOOd6dn(uhflr3) | z17 | a9wpCYS4.pCMOplmOO(z20) | a9wpCYS4.ADIKda(list9);
                                                final boolean z24 = z20;
                                                final bcOBOeMNL bcoboemnl47 = bcoboemnl45;
                                                boolean HFMOOd6dn17 = HFMOOd6dn16 | a9wpCYS4.HFMOOd6dn(bcoboemnl47);
                                                final bcOBOeMNL bcoboemnl48 = bcoboemnl42;
                                                boolean HFMOOd6dn18 = HFMOOd6dn17 | a9wpCYS4.HFMOOd6dn(bcoboemnl48);
                                                final bcOBOeMNL bcoboemnl49 = bcoboemnl43;
                                                boolean HFMOOd6dn19 = HFMOOd6dn18 | a9wpCYS4.HFMOOd6dn(bcoboemnl49);
                                                final bcOBOeMNL bcoboemnl50 = bcoboemnl22;
                                                boolean HFMOOd6dn20 = HFMOOd6dn19 | a9wpCYS4.HFMOOd6dn(bcoboemnl50);
                                                final bcOBOeMNL bcoboemnl51 = bcoboemnl46;
                                                HFMOOd6dn9 = HFMOOd6dn20 | a9wpCYS4.HFMOOd6dn(bcoboemnl51) | a9wpCYS4.ADIKda(hyAptSK13);
                                                NypfFTf18 = a9wpCYS4.NypfFTf();
                                                if (!HFMOOd6dn9 || NypfFTf18 == obj17) {
                                                    z18 = booleanValue2;
                                                    obj18 = obj17;
                                                    NypfFTf18 = new OeH2scV0n() { // from class: YqkEjRBTS
                                                        @Override // defpackage.OeH2scV0n
                                                        public final Object f6rOkeW() {
                                                            boolean z25 = booleanValue;
                                                            uHflR uhflr4 = uhflr3;
                                                            if (z25) {
                                                                uhflr4.pCMOplmOO();
                                                            } else if (z24) {
                                                                uhflr4.ul9uLJUM(new SudRigEj(hyAptSK13, list9, bcoboemnl47, bcoboemnl48, bcoboemnl49, bcoboemnl50, bcoboemnl51));
                                                            }
                                                            return RHta768t.f6rOkeW;
                                                        }
                                                    };
                                                    a9wpCYS4.IlzY9q(NypfFTf18);
                                                } else {
                                                    z18 = booleanValue2;
                                                    obj18 = obj17;
                                                }
                                                OeH2scV0n oeH2scV0n10 = (OeH2scV0n) NypfFTf18;
                                                dLG4I dlg4i14 = dlg4i3;
                                                HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i14) | a9wpCYS4.ADIKda(hyAptSK13);
                                                NypfFTf19 = a9wpCYS4.NypfFTf();
                                                if (!HFMOOd6dn10 || NypfFTf19 == obj18) {
                                                    NypfFTf19 = new xfo6yg(dlg4i14, hyAptSK13, 3);
                                                    a9wpCYS4.IlzY9q(NypfFTf19);
                                                }
                                                OeH2scV0n oeH2scV0n11 = (OeH2scV0n) NypfFTf19;
                                                dLG4I dlg4i15 = dlg4i4;
                                                HFMOOd6dn11 = a9wpCYS4.HFMOOd6dn(dlg4i15) | a9wpCYS4.ADIKda(hyAptSK13);
                                                NypfFTf20 = a9wpCYS4.NypfFTf();
                                                if (!HFMOOd6dn11 || NypfFTf20 == obj18) {
                                                    NypfFTf20 = new xfo6yg(dlg4i15, hyAptSK13, 4);
                                                    a9wpCYS4.IlzY9q(NypfFTf20);
                                                }
                                                OeH2scV0n oeH2scV0n12 = (OeH2scV0n) NypfFTf20;
                                                dLG4I dlg4i16 = dlg4i8;
                                                HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(dlg4i16) | a9wpCYS4.ADIKda(hyAptSK13);
                                                NypfFTf21 = a9wpCYS4.NypfFTf();
                                                if (!HFMOOd6dn12 || NypfFTf21 == obj18) {
                                                    NypfFTf21 = new xfo6yg(dlg4i16, hyAptSK13, 5);
                                                    a9wpCYS4.IlzY9q(NypfFTf21);
                                                }
                                                EffectDef_vg0.ADIKda(str20, z22, i20, booleanValue, z18, oeH2scV0n10, oeH2scV0n11, oeH2scV0n12, (OeH2scV0n) NypfFTf21, oeH2scV0n8, oeH2scV0n7, null, xxxbs82, z23, z16, str19, oeH2scV0n9, MgROj4h, str17, a9wpCYS4, ((intValue << 6) & 7168) | ((intValue << 3) & 57344), intValue & 896, 2048);
                                                return RHta768t.f6rOkeW;
                                            }
                                            vb7vwAyf = new hVK2fdOz(true);
                                        }
                                        i19 = 1;
                                        z13 = vb7vwAyf instanceof hVK2fdOz;
                                        ul9uLJUM3 = hyAptSK13.ul9uLJUM();
                                        boolean z222 = !hyAptSK13.ezDzCv6;
                                        if (z20) {
                                        }
                                        obj17 = FIgRr.f6rOkeW;
                                        if (z13) {
                                        }
                                        if (z13) {
                                        }
                                        int i232 = i22;
                                        if (iVy471p != IVy471p.AAWjF6fH) {
                                        }
                                        if (z14) {
                                        }
                                        str15 = ul9uLJUM3;
                                        oeH2scV0n8 = oeH2scV0n6;
                                        z16 = true;
                                        clntcv2m2 = clntcv2m;
                                        if (z14) {
                                        }
                                        String str192 = txjLFkfK;
                                        if (z14) {
                                        }
                                        String str202 = str15;
                                        String MgROj4h2 = clntcv2m2.MgROj4h();
                                        if (z13) {
                                            str17 = clntcv2m2.r8XD9sx();
                                        }
                                        if (((intValue & Token.DOT) ^ 48) > 32) {
                                            z17 = true;
                                            final uHflR uhflr32 = uhflr2;
                                            boolean HFMOOd6dn162 = a9wpCYS4.HFMOOd6dn(uhflr32) | z17 | a9wpCYS4.pCMOplmOO(z20) | a9wpCYS4.ADIKda(list9);
                                            final boolean z242 = z20;
                                            final bcOBOeMNL bcoboemnl472 = bcoboemnl45;
                                            boolean HFMOOd6dn172 = HFMOOd6dn162 | a9wpCYS4.HFMOOd6dn(bcoboemnl472);
                                            final bcOBOeMNL bcoboemnl482 = bcoboemnl42;
                                            boolean HFMOOd6dn182 = HFMOOd6dn172 | a9wpCYS4.HFMOOd6dn(bcoboemnl482);
                                            final bcOBOeMNL bcoboemnl492 = bcoboemnl43;
                                            boolean HFMOOd6dn192 = HFMOOd6dn182 | a9wpCYS4.HFMOOd6dn(bcoboemnl492);
                                            final bcOBOeMNL bcoboemnl502 = bcoboemnl22;
                                            boolean HFMOOd6dn202 = HFMOOd6dn192 | a9wpCYS4.HFMOOd6dn(bcoboemnl502);
                                            final bcOBOeMNL bcoboemnl512 = bcoboemnl46;
                                            HFMOOd6dn9 = HFMOOd6dn202 | a9wpCYS4.HFMOOd6dn(bcoboemnl512) | a9wpCYS4.ADIKda(hyAptSK13);
                                            NypfFTf18 = a9wpCYS4.NypfFTf();
                                            if (HFMOOd6dn9) {
                                            }
                                            z18 = booleanValue2;
                                            obj18 = obj17;
                                            NypfFTf18 = new OeH2scV0n() { // from class: YqkEjRBTS
                                                @Override // defpackage.OeH2scV0n
                                                public final Object f6rOkeW() {
                                                    boolean z25 = booleanValue;
                                                    uHflR uhflr4 = uhflr32;
                                                    if (z25) {
                                                        uhflr4.pCMOplmOO();
                                                    } else if (z242) {
                                                        uhflr4.ul9uLJUM(new SudRigEj(hyAptSK13, list9, bcoboemnl472, bcoboemnl482, bcoboemnl492, bcoboemnl502, bcoboemnl512));
                                                    }
                                                    return RHta768t.f6rOkeW;
                                                }
                                            };
                                            a9wpCYS4.IlzY9q(NypfFTf18);
                                            OeH2scV0n oeH2scV0n102 = (OeH2scV0n) NypfFTf18;
                                            dLG4I dlg4i142 = dlg4i3;
                                            HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i142) | a9wpCYS4.ADIKda(hyAptSK13);
                                            NypfFTf19 = a9wpCYS4.NypfFTf();
                                            if (!HFMOOd6dn10) {
                                            }
                                            NypfFTf19 = new xfo6yg(dlg4i142, hyAptSK13, 3);
                                            a9wpCYS4.IlzY9q(NypfFTf19);
                                            OeH2scV0n oeH2scV0n112 = (OeH2scV0n) NypfFTf19;
                                            dLG4I dlg4i152 = dlg4i4;
                                            HFMOOd6dn11 = a9wpCYS4.HFMOOd6dn(dlg4i152) | a9wpCYS4.ADIKda(hyAptSK13);
                                            NypfFTf20 = a9wpCYS4.NypfFTf();
                                            if (!HFMOOd6dn11) {
                                            }
                                            NypfFTf20 = new xfo6yg(dlg4i152, hyAptSK13, 4);
                                            a9wpCYS4.IlzY9q(NypfFTf20);
                                            OeH2scV0n oeH2scV0n122 = (OeH2scV0n) NypfFTf20;
                                            dLG4I dlg4i162 = dlg4i8;
                                            HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(dlg4i162) | a9wpCYS4.ADIKda(hyAptSK13);
                                            NypfFTf21 = a9wpCYS4.NypfFTf();
                                            if (!HFMOOd6dn12) {
                                            }
                                            NypfFTf21 = new xfo6yg(dlg4i162, hyAptSK13, 5);
                                            a9wpCYS4.IlzY9q(NypfFTf21);
                                            EffectDef_vg0.ADIKda(str202, z222, i20, booleanValue, z18, oeH2scV0n102, oeH2scV0n112, oeH2scV0n122, (OeH2scV0n) NypfFTf21, oeH2scV0n8, oeH2scV0n7, null, xxxbs82, z23, z16, str192, oeH2scV0n9, MgROj4h2, str17, a9wpCYS4, ((intValue << 6) & 7168) | ((intValue << 3) & 57344), intValue & 896, 2048);
                                            return RHta768t.f6rOkeW;
                                        }
                                        z17 = true;
                                        final uHflR uhflr322 = uhflr2;
                                        boolean HFMOOd6dn1622 = a9wpCYS4.HFMOOd6dn(uhflr322) | z17 | a9wpCYS4.pCMOplmOO(z20) | a9wpCYS4.ADIKda(list9);
                                        final boolean z2422 = z20;
                                        final bcOBOeMNL bcoboemnl4722 = bcoboemnl45;
                                        boolean HFMOOd6dn1722 = HFMOOd6dn1622 | a9wpCYS4.HFMOOd6dn(bcoboemnl4722);
                                        final bcOBOeMNL bcoboemnl4822 = bcoboemnl42;
                                        boolean HFMOOd6dn1822 = HFMOOd6dn1722 | a9wpCYS4.HFMOOd6dn(bcoboemnl4822);
                                        final bcOBOeMNL bcoboemnl4922 = bcoboemnl43;
                                        boolean HFMOOd6dn1922 = HFMOOd6dn1822 | a9wpCYS4.HFMOOd6dn(bcoboemnl4922);
                                        final bcOBOeMNL bcoboemnl5022 = bcoboemnl22;
                                        boolean HFMOOd6dn2022 = HFMOOd6dn1922 | a9wpCYS4.HFMOOd6dn(bcoboemnl5022);
                                        final bcOBOeMNL bcoboemnl5122 = bcoboemnl46;
                                        HFMOOd6dn9 = HFMOOd6dn2022 | a9wpCYS4.HFMOOd6dn(bcoboemnl5122) | a9wpCYS4.ADIKda(hyAptSK13);
                                        NypfFTf18 = a9wpCYS4.NypfFTf();
                                        if (HFMOOd6dn9) {
                                        }
                                        z18 = booleanValue2;
                                        obj18 = obj17;
                                        NypfFTf18 = new OeH2scV0n() { // from class: YqkEjRBTS
                                            @Override // defpackage.OeH2scV0n
                                            public final Object f6rOkeW() {
                                                boolean z25 = booleanValue;
                                                uHflR uhflr4 = uhflr322;
                                                if (z25) {
                                                    uhflr4.pCMOplmOO();
                                                } else if (z2422) {
                                                    uhflr4.ul9uLJUM(new SudRigEj(hyAptSK13, list9, bcoboemnl4722, bcoboemnl4822, bcoboemnl4922, bcoboemnl5022, bcoboemnl5122));
                                                }
                                                return RHta768t.f6rOkeW;
                                            }
                                        };
                                        a9wpCYS4.IlzY9q(NypfFTf18);
                                        OeH2scV0n oeH2scV0n1022 = (OeH2scV0n) NypfFTf18;
                                        dLG4I dlg4i1422 = dlg4i3;
                                        HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i1422) | a9wpCYS4.ADIKda(hyAptSK13);
                                        NypfFTf19 = a9wpCYS4.NypfFTf();
                                        if (!HFMOOd6dn10) {
                                        }
                                        NypfFTf19 = new xfo6yg(dlg4i1422, hyAptSK13, 3);
                                        a9wpCYS4.IlzY9q(NypfFTf19);
                                        OeH2scV0n oeH2scV0n1122 = (OeH2scV0n) NypfFTf19;
                                        dLG4I dlg4i1522 = dlg4i4;
                                        HFMOOd6dn11 = a9wpCYS4.HFMOOd6dn(dlg4i1522) | a9wpCYS4.ADIKda(hyAptSK13);
                                        NypfFTf20 = a9wpCYS4.NypfFTf();
                                        if (!HFMOOd6dn11) {
                                        }
                                        NypfFTf20 = new xfo6yg(dlg4i1522, hyAptSK13, 4);
                                        a9wpCYS4.IlzY9q(NypfFTf20);
                                        OeH2scV0n oeH2scV0n1222 = (OeH2scV0n) NypfFTf20;
                                        dLG4I dlg4i1622 = dlg4i8;
                                        HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(dlg4i1622) | a9wpCYS4.ADIKda(hyAptSK13);
                                        NypfFTf21 = a9wpCYS4.NypfFTf();
                                        if (!HFMOOd6dn12) {
                                        }
                                        NypfFTf21 = new xfo6yg(dlg4i1622, hyAptSK13, 5);
                                        a9wpCYS4.IlzY9q(NypfFTf21);
                                        EffectDef_vg0.ADIKda(str202, z222, i20, booleanValue, z18, oeH2scV0n1022, oeH2scV0n1122, oeH2scV0n1222, (OeH2scV0n) NypfFTf21, oeH2scV0n8, oeH2scV0n7, null, xxxbs82, z23, z16, str192, oeH2scV0n9, MgROj4h2, str17, a9wpCYS4, ((intValue << 6) & 7168) | ((intValue << 3) & 57344), intValue & 896, 2048);
                                        return RHta768t.f6rOkeW;
                                    }
                                }, a9wpCYS);
                                bcOBOeMNL bcoboemnl47 = bcoboemnl22;
                                final DzgBfVgY dzgBfVgY6 = dzgBfVgY3;
                                PoseTrack_I5TUgJER ABtCvv2 = EffectDef_ahYTF0COw.ABtCvv(1898591174, new uWpAqM(hyAptSK7, list, dlg4i11, dlg4i, dlg4i5, dlg4i6, dlg4i7, dzgBfVgY6, bcoboemnl43, dlg4i2, j, j2, hZG6iE92, gDlMcAC, bcoboemnl14, bcoboemnl42, bcoboemnl47, bcoboemnl46), a9wpCYS);
                                if (uhflr2.whjgU() || hyAptSK12 == null) {
                                    i54hsdt5 = i54hsdt4;
                                    i5TUgJER = ABtCvv;
                                    a9wpCYS.rinpGNjq6(2076085536);
                                    a9wpCYS.VqSO4Lt(false);
                                } else {
                                    a9wpCYS.rinpGNjq6(2075989127);
                                    i54hsdt5 = i54hsdt4;
                                    i5TUgJER = ABtCvv;
                                    i5TUgJER2 = EffectDef_ahYTF0COw.ABtCvv(1281404885, new EffectDef_yTfyK(9, i54hsdt5, i5TUgJER, hyAptSK12), a9wpCYS);
                                    a9wpCYS.VqSO4Lt(false);
                                }
                                Timeline_UIHeku9.whjgU(oeH2scV0n4, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(-617112939, new GDlMcAC() { // from class: xBM3zQO
                                    @Override // defpackage.GDlMcAC
                                    public final Object whjgU(Object obj11, Object obj12, Object obj13) {
                                        PoseTrack_jmuqr jmuqrVar = (PoseTrack_jmuqr) obj11;
                                        PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj12;
                                        int intValue = ((Integer) obj13).intValue();
                                        jmuqrVar.getClass();
                                        if ((intValue & 6) == 0) {
                                            intValue |= a9wpCYS4.HFMOOd6dn(jmuqrVar) ? 4 : 2;
                                        }
                                        if (a9wpCYS4.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                                            DzgBfVgY dzgBfVgY7 = DzgBfVgY.this;
                                            DataModel_yluye yluyeVar = new DataModel_yluye(str, dzgBfVgY7 != null ? dzgBfVgY7.getKey() : null);
                                            clnTCv2M clntcv2m2 = clntcv2m;
                                            NEY1uf nEY1uf = new NEY1uf(clntcv2m2.p08muzCW(), !list.isEmpty(), oeH2scV0n2);
                                            int i19 = i;
                                            EffectDef_rFNUJbAal.l844Z(jmuqrVar, dzgBfVgY7, j, j2, yluyeVar, null, null, oq9Xze3p.w1oFEcp8(nEY1uf, new NEY1uf(i19 > 0 ? i19 > 1 ? clntcv2m2.qXVWGl(i19) : clntcv2m2.b3DvlD2IU() : clntcv2m2.ybHySMqe(), i19 > 0, oeH2scV0n3)), a9wpCYS4, intValue & 14, 48);
                                        } else {
                                            a9wpCYS4.VIhQS3();
                                        }
                                        return RHta768t.f6rOkeW;
                                    }
                                }, a9wpCYS), null, i5TUgJER2, i54hsdt5, null, EffectDef_ahYTF0COw.ABtCvv(-165678736, new PoseTrack_m2bZynyP(list, uhflr2, hyAptSK12, hZG6iE9, i5TUgJER, clntcv2m, oeH2scV0n, isrlw8zyg2, hyAptSK7, bcoboemnl42, bcoboemnl43, bcoboemnl47, bcoboemnl46, dlg4i3, dlg4i4, dlg4i8, dlg4i9, bcoboemnl44, hZG6iE94, ABtCvv2), a9wpCYS), a9wpCYS, (i6 & 14) | 100666368 | ((i6 >> 18) & Token.DOT), Token.COLONCOLON);
                            }
                            z5 = Ads_z4;
                            if (hyAptSK4 != null) {
                            }
                            Boolean valueOf32 = Boolean.valueOf(z5);
                            Boolean bool2 = (Boolean) bcoboemnl14.getValue();
                            bool2.getClass();
                            HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(nxY6Wnl) | a9wpCYS2.ADIKda(hyAptSK4) | a9wpCYS2.pCMOplmOO(z5) | a9wpCYS2.HFMOOd6dn(bcoboemnl14);
                            NypfFTf5 = a9wpCYS2.NypfFTf();
                            if (HFMOOd6dn4) {
                            }
                            hyAptSK7 = hyAptSK4;
                            NypfFTf5 = new ZAP5UFT(hyAptSK7, nxY6Wnl, z5, bcoboemnl14, (Skjdi) null);
                            a9wpCYS2.IlzY9q(NypfFTf5);
                            EffectDef_wMIEmhTEE.nxY6Wnl(str12, valueOf32, bool2, (HZG6iE9) NypfFTf5, a9wpCYS2);
                            HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(nxY6Wnl);
                            NypfFTf6 = a9wpCYS2.NypfFTf();
                            if (!HFMOOd6dn5) {
                            }
                            NypfFTf6 = new vQg7V(nxY6Wnl, 21);
                            a9wpCYS2.IlzY9q(NypfFTf6);
                            EffectDef_wMIEmhTEE.pCMOplmOO(RHta768t.f6rOkeW, (dLG4I) NypfFTf6, a9wpCYS2);
                            if (hyAptSK6 != null) {
                            }
                            HFMOOd6dn6 = a9wpCYS2.HFMOOd6dn(bcoboemnl12);
                            NypfFTf7 = a9wpCYS2.NypfFTf();
                            if (!HFMOOd6dn6) {
                            }
                            NypfFTf7 = new c6RPsOJ(bcoboemnl12, 11);
                            a9wpCYS2.IlzY9q(NypfFTf7);
                            i54hsdt2 = i54hsdt;
                            UgSSdblux2 = PoseTrack_O0iJc.UgSSdblux(i54hsdt2, z12, (OeH2scV0n) NypfFTf7, a9wpCYS2);
                            arrayList = new ArrayList(vughN.nRQYckxJL(list5, 10));
                            it4 = list5.iterator();
                            while (it4.hasNext()) {
                            }
                            if (i5 != 32) {
                            }
                            NypfFTf8 = a9wpCYS2.NypfFTf();
                            if (!Ads_z) {
                            }
                            NypfFTf8 = EffectDef_lpDEzQ097.Nz1TwXGk(BVWVeKmIb.veVFw0SX(arrayList));
                            a9wpCYS2.IlzY9q(NypfFTf8);
                            bcOBOeMNL bcoboemnl362 = (bcOBOeMNL) NypfFTf8;
                            ADIKda4 = a9wpCYS2.ADIKda(arrayList) | a9wpCYS2.HFMOOd6dn(bcoboemnl362) | a9wpCYS2.ADIKda(list5) | a9wpCYS2.HFMOOd6dn(bcoboemnl12) | a9wpCYS2.HFMOOd6dn(bcoboemnl15) | a9wpCYS2.HFMOOd6dn(bcoboemnl13) | a9wpCYS2.HFMOOd6dn(bcoboemnl18) | a9wpCYS2.HFMOOd6dn(bcoboemnl16) | a9wpCYS2.HFMOOd6dn(UgSSdblux2);
                            NypfFTf9 = a9wpCYS2.NypfFTf();
                            if (ADIKda4) {
                            }
                            i54hsdt3 = i54hsdt2;
                            bcOBOeMNL bcoboemnl372 = bcoboemnl12;
                            uhflr = UgSSdblux2;
                            arrayList2 = arrayList;
                            bcOBOeMNL bcoboemnl382 = bcoboemnl13;
                            List list82 = list5;
                            bcOBOeMNL bcoboemnl392 = bcoboemnl15;
                            bcOBOeMNL bcoboemnl402 = bcoboemnl18;
                            bcOBOeMNL bcoboemnl412 = bcoboemnl16;
                            a9wpCYS3 = a9wpCYS;
                            Object fEAMNPWgP2 = new FEAMNPWgP(arrayList2, uhflr, bcoboemnl362, list82, bcoboemnl372, bcoboemnl392, bcoboemnl382, bcoboemnl402, bcoboemnl412, (Skjdi) null);
                            bcoboemnl19 = bcoboemnl372;
                            bcoboemnl20 = bcoboemnl392;
                            bcoboemnl21 = bcoboemnl382;
                            bcoboemnl22 = bcoboemnl402;
                            bcoboemnl23 = bcoboemnl412;
                            a9wpCYS3.IlzY9q(fEAMNPWgP2);
                            NypfFTf9 = fEAMNPWgP2;
                            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS3, (HZG6iE9) NypfFTf9, arrayList2);
                            final ArrayList ezDzCv622 = OxPs1.ezDzCv6(list);
                            uhflr2 = uhflr;
                            final bcOBOeMNL bcoboemnl422 = bcoboemnl20;
                            final bcOBOeMNL bcoboemnl432 = bcoboemnl21;
                            i54hsdt4 = i54hsdt3;
                            final bcOBOeMNL bcoboemnl442 = bcoboemnl17;
                            HyAptSK hyAptSK122 = hyAptSK6;
                            final bcOBOeMNL bcoboemnl452 = bcoboemnl19;
                            final bcOBOeMNL bcoboemnl462 = bcoboemnl23;
                            ABtCvv = EffectDef_ahYTF0COw.ABtCvv(2098807083, new YsV9M() { // from class: vhDi48Qjc
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:105:0x01be  */
                                /* JADX WARN: Removed duplicated region for block: B:106:0x0189  */
                                /* JADX WARN: Removed duplicated region for block: B:111:0x0147  */
                                /* JADX WARN: Removed duplicated region for block: B:37:0x0136  */
                                /* JADX WARN: Removed duplicated region for block: B:39:0x017d  */
                                /* JADX WARN: Removed duplicated region for block: B:42:0x01bb  */
                                /* JADX WARN: Removed duplicated region for block: B:48:0x01d6  */
                                /* JADX WARN: Removed duplicated region for block: B:51:0x0217  */
                                /* JADX WARN: Removed duplicated region for block: B:68:0x02c0 A[ADDED_TO_REGION] */
                                /* JADX WARN: Removed duplicated region for block: B:72:0x02e8 A[ADDED_TO_REGION] */
                                /* JADX WARN: Removed duplicated region for block: B:75:0x0306 A[ADDED_TO_REGION] */
                                /* JADX WARN: Removed duplicated region for block: B:78:0x0324 A[ADDED_TO_REGION] */
                                /* JADX WARN: Removed duplicated region for block: B:89:0x0246  */
                                /* JADX WARN: Removed duplicated region for block: B:90:0x01dd  */
                                @Override // defpackage.YsV9M
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final Object UgSSdblux(Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16) {
                                    DataModel_yluye yluyeVar;
                                    String str13;
                                    FwjSc fwjSc;
                                    int i19;
                                    EffectDef_mkhcLAB vb7vwAyf;
                                    String str14;
                                    boolean z13;
                                    String ul9uLJUM3;
                                    Object obj17;
                                    boolean z14;
                                    boolean z15;
                                    OeH2scV0n oeH2scV0n6;
                                    OeH2scV0n oeH2scV0n7;
                                    String str15;
                                    OeH2scV0n oeH2scV0n8;
                                    boolean z16;
                                    clnTCv2M clntcv2m2;
                                    String txjLFkfK;
                                    boolean z17;
                                    int i20;
                                    OeH2scV0n oeH2scV0n9;
                                    boolean HFMOOd6dn9;
                                    Object NypfFTf18;
                                    boolean z18;
                                    Object obj18;
                                    boolean HFMOOd6dn10;
                                    Object NypfFTf19;
                                    boolean HFMOOd6dn11;
                                    Object NypfFTf20;
                                    boolean HFMOOd6dn12;
                                    Object NypfFTf21;
                                    final HyAptSK hyAptSK13 = (HyAptSK) obj11;
                                    final boolean booleanValue = ((Boolean) obj12).booleanValue();
                                    xxxBs8 xxxbs82 = (xxxBs8) obj13;
                                    boolean booleanValue2 = ((Boolean) obj14).booleanValue();
                                    PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj15;
                                    int intValue = ((Integer) obj16).intValue();
                                    hyAptSK13.getClass();
                                    xxxbs82.getClass();
                                    final List list9 = list;
                                    Iterator it10 = list9.iterator();
                                    int DataModel_i21 = 0;
                                    while (true) {
                                        if (!it10.hasNext()) {
                                            DataModel_i21 = -1;
                                            break;
                                        }
                                        if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) it10.next()).f6rOkeW, hyAptSK13.f6rOkeW)) {
                                            break;
                                        }
                                        DataModel_i21++;
                                    }
                                    IVy471p iVy471p = (IVy471p) BVWVeKmIb.rhcemTaC(ezDzCv622, DataModel_i21);
                                    boolean z19 = iVy471p == IVy471p.QVd7WzeM;
                                    boolean z20 = (((Collection) dlg4i.invoke(hyAptSK13)).isEmpty() && ((Collection) dlg4i5.invoke(hyAptSK13)).isEmpty() && ((Map) dlg4i6.invoke(hyAptSK13)).isEmpty() && ((Collection) dlg4i7.invoke(hyAptSK13)).isEmpty()) ? false : true;
                                    String str16 = hyAptSK13.whjgU;
                                    t1WXl4G t1wxl4g = t1WXl4G.whjgU;
                                    boolean ezDzCv63 = t1wxl4g.ezDzCv6(str16);
                                    boolean z21 = EffectDef_X5eGk7w.whjgU(str16) != null;
                                    String str17 = null;
                                    FwjSc l844Z2 = ezDzCv63 ? t1wxl4g.l844Z(str16) : null;
                                    if (ezDzCv63) {
                                        t1wxl4g.f6rOkeW.getClass();
                                        yluyeVar = Timeline_EckHGY.UgSSdblux(str16);
                                    } else {
                                        yluyeVar = null;
                                    }
                                    if (!ezDzCv63) {
                                        vb7vwAyf = new hVK2fdOz(false);
                                    } else {
                                        if (!z21) {
                                            String str18 = "";
                                            if (yluyeVar == null || (str13 = (String) yluyeVar.ADIKda) == null) {
                                                str13 = "";
                                            }
                                            if (yluyeVar == null || (str14 = (String) yluyeVar.AAWjF6fH) == null) {
                                                fwjSc = l844Z2;
                                                if (fwjSc != null) {
                                                    str18 = fwjSc.f6rOkeW;
                                                }
                                            } else {
                                                str18 = str14;
                                                fwjSc = l844Z2;
                                            }
                                            i19 = 1;
                                            vb7vwAyf = (fwjSc != null ? fwjSc.pCMOplmOO : null) == ARK7g.ETXmI ? new Vb7vwAyf(str13, str18) : (fwjSc == null || fwjSc.QVd7WzeM) ? new xRXmKmH(str13, str18) : new FXRKSW(str13, fwjSc.whjgU);
                                            z13 = vb7vwAyf instanceof hVK2fdOz;
                                            ul9uLJUM3 = hyAptSK13.ul9uLJUM();
                                            boolean z222 = !hyAptSK13.ezDzCv6;
                                            int i22 = (z20 || !z13) ? 0 : i19;
                                            obj17 = FIgRr.f6rOkeW;
                                            if (z13) {
                                                a9wpCYS4.rinpGNjq6(-569986318);
                                                a9wpCYS4.VqSO4Lt(false);
                                                z15 = false;
                                                z14 = z19;
                                                oeH2scV0n6 = null;
                                            } else {
                                                a9wpCYS4.rinpGNjq6(-569974568);
                                                dLG4I dlg4i12 = dlg4i9;
                                                boolean HFMOOd6dn13 = a9wpCYS4.HFMOOd6dn(dlg4i12) | a9wpCYS4.ADIKda(hyAptSK13);
                                                Object NypfFTf22 = a9wpCYS4.NypfFTf();
                                                if (HFMOOd6dn13 || NypfFTf22 == obj17) {
                                                    z14 = z19;
                                                    NypfFTf22 = new xfo6yg(dlg4i12, hyAptSK13, i19);
                                                    a9wpCYS4.IlzY9q(NypfFTf22);
                                                } else {
                                                    z14 = z19;
                                                }
                                                z15 = false;
                                                a9wpCYS4.VqSO4Lt(false);
                                                oeH2scV0n6 = (OeH2scV0n) NypfFTf22;
                                            }
                                            if (z13) {
                                                a9wpCYS4.rinpGNjq6(-569893070);
                                                a9wpCYS4.VqSO4Lt(z15);
                                                oeH2scV0n7 = null;
                                            } else {
                                                a9wpCYS4.rinpGNjq6(-569881165);
                                                Object obj19 = bcoboemnl442;
                                                boolean HFMOOd6dn14 = a9wpCYS4.HFMOOd6dn(obj19) | a9wpCYS4.ADIKda(hyAptSK13);
                                                Object NypfFTf23 = a9wpCYS4.NypfFTf();
                                                if (HFMOOd6dn14 || NypfFTf23 == obj17) {
                                                    NypfFTf23 = new Q4tmNhX(hyAptSK13, 18, obj19);
                                                    a9wpCYS4.IlzY9q(NypfFTf23);
                                                }
                                                a9wpCYS4.VqSO4Lt(false);
                                                oeH2scV0n7 = (OeH2scV0n) NypfFTf23;
                                            }
                                            int i232 = i22;
                                            boolean z23 = iVy471p != IVy471p.AAWjF6fH;
                                            if (z14 && z13) {
                                                str15 = ul9uLJUM3;
                                                oeH2scV0n8 = oeH2scV0n6;
                                                z16 = false;
                                            } else {
                                                str15 = ul9uLJUM3;
                                                oeH2scV0n8 = oeH2scV0n6;
                                                z16 = true;
                                            }
                                            clntcv2m2 = clntcv2m;
                                            if (z14) {
                                                clntcv2m2.getClass();
                                                if (z13) {
                                                    txjLFkfK = null;
                                                } else if (vb7vwAyf instanceof xRXmKmH) {
                                                    xRXmKmH xrxmkmh = (xRXmKmH) vb7vwAyf;
                                                    txjLFkfK = clntcv2m2.mmKyTe(xrxmkmh.v1apS, xrxmkmh.LjzdkTaiR);
                                                } else if (vb7vwAyf instanceof Vb7vwAyf) {
                                                    Vb7vwAyf vb7vwAyf2 = (Vb7vwAyf) vb7vwAyf;
                                                    txjLFkfK = clntcv2m2.IxbZx(vb7vwAyf2.v1apS, vb7vwAyf2.LjzdkTaiR);
                                                } else {
                                                    if (!(vb7vwAyf instanceof FXRKSW)) {
                                                        Analytics_hLre3N.ADIKda();
                                                        return null;
                                                    }
                                                    FXRKSW fxrksw = (FXRKSW) vb7vwAyf;
                                                    txjLFkfK = clntcv2m2.txjLFkfK(fxrksw.v1apS, fxrksw.LjzdkTaiR);
                                                }
                                            } else {
                                                txjLFkfK = clntcv2m2.f96LEpA();
                                            }
                                            String str192 = txjLFkfK;
                                            if (z14) {
                                                z17 = false;
                                                a9wpCYS4.rinpGNjq6(-569439726);
                                                a9wpCYS4.VqSO4Lt(false);
                                                i20 = i232;
                                                oeH2scV0n9 = null;
                                            } else {
                                                a9wpCYS4.rinpGNjq6(-569478506);
                                                dLG4I dlg4i13 = dlg4i11;
                                                boolean HFMOOd6dn15 = a9wpCYS4.HFMOOd6dn(dlg4i13) | a9wpCYS4.ADIKda(hyAptSK13);
                                                Object NypfFTf24 = a9wpCYS4.NypfFTf();
                                                if (HFMOOd6dn15 || NypfFTf24 == obj17) {
                                                    NypfFTf24 = new xfo6yg(dlg4i13, hyAptSK13, 2);
                                                    a9wpCYS4.IlzY9q(NypfFTf24);
                                                }
                                                z17 = false;
                                                a9wpCYS4.VqSO4Lt(false);
                                                i20 = i232;
                                                oeH2scV0n9 = (OeH2scV0n) NypfFTf24;
                                            }
                                            String str202 = str15;
                                            String MgROj4h2 = clntcv2m2.MgROj4h();
                                            if (z13 && ((hVK2fdOz) vb7vwAyf).v1apS) {
                                                str17 = clntcv2m2.r8XD9sx();
                                            }
                                            if ((((intValue & Token.DOT) ^ 48) > 32 && a9wpCYS4.pCMOplmOO(booleanValue)) || (intValue & 48) == 32) {
                                                z17 = true;
                                            }
                                            final uHflR uhflr322 = uhflr2;
                                            boolean HFMOOd6dn1622 = a9wpCYS4.HFMOOd6dn(uhflr322) | z17 | a9wpCYS4.pCMOplmOO(z20) | a9wpCYS4.ADIKda(list9);
                                            final boolean z2422 = z20;
                                            final bcOBOeMNL bcoboemnl4722 = bcoboemnl452;
                                            boolean HFMOOd6dn1722 = HFMOOd6dn1622 | a9wpCYS4.HFMOOd6dn(bcoboemnl4722);
                                            final bcOBOeMNL bcoboemnl4822 = bcoboemnl422;
                                            boolean HFMOOd6dn1822 = HFMOOd6dn1722 | a9wpCYS4.HFMOOd6dn(bcoboemnl4822);
                                            final bcOBOeMNL bcoboemnl4922 = bcoboemnl432;
                                            boolean HFMOOd6dn1922 = HFMOOd6dn1822 | a9wpCYS4.HFMOOd6dn(bcoboemnl4922);
                                            final bcOBOeMNL bcoboemnl5022 = bcoboemnl22;
                                            boolean HFMOOd6dn2022 = HFMOOd6dn1922 | a9wpCYS4.HFMOOd6dn(bcoboemnl5022);
                                            final bcOBOeMNL bcoboemnl5122 = bcoboemnl462;
                                            HFMOOd6dn9 = HFMOOd6dn2022 | a9wpCYS4.HFMOOd6dn(bcoboemnl5122) | a9wpCYS4.ADIKda(hyAptSK13);
                                            NypfFTf18 = a9wpCYS4.NypfFTf();
                                            if (!HFMOOd6dn9 || NypfFTf18 == obj17) {
                                                z18 = booleanValue2;
                                                obj18 = obj17;
                                                NypfFTf18 = new OeH2scV0n() { // from class: YqkEjRBTS
                                                    @Override // defpackage.OeH2scV0n
                                                    public final Object f6rOkeW() {
                                                        boolean z25 = booleanValue;
                                                        uHflR uhflr4 = uhflr322;
                                                        if (z25) {
                                                            uhflr4.pCMOplmOO();
                                                        } else if (z2422) {
                                                            uhflr4.ul9uLJUM(new SudRigEj(hyAptSK13, list9, bcoboemnl4722, bcoboemnl4822, bcoboemnl4922, bcoboemnl5022, bcoboemnl5122));
                                                        }
                                                        return RHta768t.f6rOkeW;
                                                    }
                                                };
                                                a9wpCYS4.IlzY9q(NypfFTf18);
                                            } else {
                                                z18 = booleanValue2;
                                                obj18 = obj17;
                                            }
                                            OeH2scV0n oeH2scV0n1022 = (OeH2scV0n) NypfFTf18;
                                            dLG4I dlg4i1422 = dlg4i3;
                                            HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i1422) | a9wpCYS4.ADIKda(hyAptSK13);
                                            NypfFTf19 = a9wpCYS4.NypfFTf();
                                            if (!HFMOOd6dn10 || NypfFTf19 == obj18) {
                                                NypfFTf19 = new xfo6yg(dlg4i1422, hyAptSK13, 3);
                                                a9wpCYS4.IlzY9q(NypfFTf19);
                                            }
                                            OeH2scV0n oeH2scV0n1122 = (OeH2scV0n) NypfFTf19;
                                            dLG4I dlg4i1522 = dlg4i4;
                                            HFMOOd6dn11 = a9wpCYS4.HFMOOd6dn(dlg4i1522) | a9wpCYS4.ADIKda(hyAptSK13);
                                            NypfFTf20 = a9wpCYS4.NypfFTf();
                                            if (!HFMOOd6dn11 || NypfFTf20 == obj18) {
                                                NypfFTf20 = new xfo6yg(dlg4i1522, hyAptSK13, 4);
                                                a9wpCYS4.IlzY9q(NypfFTf20);
                                            }
                                            OeH2scV0n oeH2scV0n1222 = (OeH2scV0n) NypfFTf20;
                                            dLG4I dlg4i1622 = dlg4i8;
                                            HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(dlg4i1622) | a9wpCYS4.ADIKda(hyAptSK13);
                                            NypfFTf21 = a9wpCYS4.NypfFTf();
                                            if (!HFMOOd6dn12 || NypfFTf21 == obj18) {
                                                NypfFTf21 = new xfo6yg(dlg4i1622, hyAptSK13, 5);
                                                a9wpCYS4.IlzY9q(NypfFTf21);
                                            }
                                            EffectDef_vg0.ADIKda(str202, z222, i20, booleanValue, z18, oeH2scV0n1022, oeH2scV0n1122, oeH2scV0n1222, (OeH2scV0n) NypfFTf21, oeH2scV0n8, oeH2scV0n7, null, xxxbs82, z23, z16, str192, oeH2scV0n9, MgROj4h2, str17, a9wpCYS4, ((intValue << 6) & 7168) | ((intValue << 3) & 57344), intValue & 896, 2048);
                                            return RHta768t.f6rOkeW;
                                        }
                                        vb7vwAyf = new hVK2fdOz(true);
                                    }
                                    i19 = 1;
                                    z13 = vb7vwAyf instanceof hVK2fdOz;
                                    ul9uLJUM3 = hyAptSK13.ul9uLJUM();
                                    boolean z2222 = !hyAptSK13.ezDzCv6;
                                    if (z20) {
                                    }
                                    obj17 = FIgRr.f6rOkeW;
                                    if (z13) {
                                    }
                                    if (z13) {
                                    }
                                    int i2322 = i22;
                                    if (iVy471p != IVy471p.AAWjF6fH) {
                                    }
                                    if (z14) {
                                    }
                                    str15 = ul9uLJUM3;
                                    oeH2scV0n8 = oeH2scV0n6;
                                    z16 = true;
                                    clntcv2m2 = clntcv2m;
                                    if (z14) {
                                    }
                                    String str1922 = txjLFkfK;
                                    if (z14) {
                                    }
                                    String str2022 = str15;
                                    String MgROj4h22 = clntcv2m2.MgROj4h();
                                    if (z13) {
                                        str17 = clntcv2m2.r8XD9sx();
                                    }
                                    if (((intValue & Token.DOT) ^ 48) > 32) {
                                        z17 = true;
                                        final uHflR uhflr3222 = uhflr2;
                                        boolean HFMOOd6dn16222 = a9wpCYS4.HFMOOd6dn(uhflr3222) | z17 | a9wpCYS4.pCMOplmOO(z20) | a9wpCYS4.ADIKda(list9);
                                        final boolean z24222 = z20;
                                        final bcOBOeMNL bcoboemnl47222 = bcoboemnl452;
                                        boolean HFMOOd6dn17222 = HFMOOd6dn16222 | a9wpCYS4.HFMOOd6dn(bcoboemnl47222);
                                        final bcOBOeMNL bcoboemnl48222 = bcoboemnl422;
                                        boolean HFMOOd6dn18222 = HFMOOd6dn17222 | a9wpCYS4.HFMOOd6dn(bcoboemnl48222);
                                        final bcOBOeMNL bcoboemnl49222 = bcoboemnl432;
                                        boolean HFMOOd6dn19222 = HFMOOd6dn18222 | a9wpCYS4.HFMOOd6dn(bcoboemnl49222);
                                        final bcOBOeMNL bcoboemnl50222 = bcoboemnl22;
                                        boolean HFMOOd6dn20222 = HFMOOd6dn19222 | a9wpCYS4.HFMOOd6dn(bcoboemnl50222);
                                        final bcOBOeMNL bcoboemnl51222 = bcoboemnl462;
                                        HFMOOd6dn9 = HFMOOd6dn20222 | a9wpCYS4.HFMOOd6dn(bcoboemnl51222) | a9wpCYS4.ADIKda(hyAptSK13);
                                        NypfFTf18 = a9wpCYS4.NypfFTf();
                                        if (HFMOOd6dn9) {
                                        }
                                        z18 = booleanValue2;
                                        obj18 = obj17;
                                        NypfFTf18 = new OeH2scV0n() { // from class: YqkEjRBTS
                                            @Override // defpackage.OeH2scV0n
                                            public final Object f6rOkeW() {
                                                boolean z25 = booleanValue;
                                                uHflR uhflr4 = uhflr3222;
                                                if (z25) {
                                                    uhflr4.pCMOplmOO();
                                                } else if (z24222) {
                                                    uhflr4.ul9uLJUM(new SudRigEj(hyAptSK13, list9, bcoboemnl47222, bcoboemnl48222, bcoboemnl49222, bcoboemnl50222, bcoboemnl51222));
                                                }
                                                return RHta768t.f6rOkeW;
                                            }
                                        };
                                        a9wpCYS4.IlzY9q(NypfFTf18);
                                        OeH2scV0n oeH2scV0n10222 = (OeH2scV0n) NypfFTf18;
                                        dLG4I dlg4i14222 = dlg4i3;
                                        HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i14222) | a9wpCYS4.ADIKda(hyAptSK13);
                                        NypfFTf19 = a9wpCYS4.NypfFTf();
                                        if (!HFMOOd6dn10) {
                                        }
                                        NypfFTf19 = new xfo6yg(dlg4i14222, hyAptSK13, 3);
                                        a9wpCYS4.IlzY9q(NypfFTf19);
                                        OeH2scV0n oeH2scV0n11222 = (OeH2scV0n) NypfFTf19;
                                        dLG4I dlg4i15222 = dlg4i4;
                                        HFMOOd6dn11 = a9wpCYS4.HFMOOd6dn(dlg4i15222) | a9wpCYS4.ADIKda(hyAptSK13);
                                        NypfFTf20 = a9wpCYS4.NypfFTf();
                                        if (!HFMOOd6dn11) {
                                        }
                                        NypfFTf20 = new xfo6yg(dlg4i15222, hyAptSK13, 4);
                                        a9wpCYS4.IlzY9q(NypfFTf20);
                                        OeH2scV0n oeH2scV0n12222 = (OeH2scV0n) NypfFTf20;
                                        dLG4I dlg4i16222 = dlg4i8;
                                        HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(dlg4i16222) | a9wpCYS4.ADIKda(hyAptSK13);
                                        NypfFTf21 = a9wpCYS4.NypfFTf();
                                        if (!HFMOOd6dn12) {
                                        }
                                        NypfFTf21 = new xfo6yg(dlg4i16222, hyAptSK13, 5);
                                        a9wpCYS4.IlzY9q(NypfFTf21);
                                        EffectDef_vg0.ADIKda(str2022, z2222, i20, booleanValue, z18, oeH2scV0n10222, oeH2scV0n11222, oeH2scV0n12222, (OeH2scV0n) NypfFTf21, oeH2scV0n8, oeH2scV0n7, null, xxxbs82, z23, z16, str1922, oeH2scV0n9, MgROj4h22, str17, a9wpCYS4, ((intValue << 6) & 7168) | ((intValue << 3) & 57344), intValue & 896, 2048);
                                        return RHta768t.f6rOkeW;
                                    }
                                    z17 = true;
                                    final uHflR uhflr32222 = uhflr2;
                                    boolean HFMOOd6dn162222 = a9wpCYS4.HFMOOd6dn(uhflr32222) | z17 | a9wpCYS4.pCMOplmOO(z20) | a9wpCYS4.ADIKda(list9);
                                    final boolean z242222 = z20;
                                    final bcOBOeMNL bcoboemnl472222 = bcoboemnl452;
                                    boolean HFMOOd6dn172222 = HFMOOd6dn162222 | a9wpCYS4.HFMOOd6dn(bcoboemnl472222);
                                    final bcOBOeMNL bcoboemnl482222 = bcoboemnl422;
                                    boolean HFMOOd6dn182222 = HFMOOd6dn172222 | a9wpCYS4.HFMOOd6dn(bcoboemnl482222);
                                    final bcOBOeMNL bcoboemnl492222 = bcoboemnl432;
                                    boolean HFMOOd6dn192222 = HFMOOd6dn182222 | a9wpCYS4.HFMOOd6dn(bcoboemnl492222);
                                    final bcOBOeMNL bcoboemnl502222 = bcoboemnl22;
                                    boolean HFMOOd6dn202222 = HFMOOd6dn192222 | a9wpCYS4.HFMOOd6dn(bcoboemnl502222);
                                    final bcOBOeMNL bcoboemnl512222 = bcoboemnl462;
                                    HFMOOd6dn9 = HFMOOd6dn202222 | a9wpCYS4.HFMOOd6dn(bcoboemnl512222) | a9wpCYS4.ADIKda(hyAptSK13);
                                    NypfFTf18 = a9wpCYS4.NypfFTf();
                                    if (HFMOOd6dn9) {
                                    }
                                    z18 = booleanValue2;
                                    obj18 = obj17;
                                    NypfFTf18 = new OeH2scV0n() { // from class: YqkEjRBTS
                                        @Override // defpackage.OeH2scV0n
                                        public final Object f6rOkeW() {
                                            boolean z25 = booleanValue;
                                            uHflR uhflr4 = uhflr32222;
                                            if (z25) {
                                                uhflr4.pCMOplmOO();
                                            } else if (z242222) {
                                                uhflr4.ul9uLJUM(new SudRigEj(hyAptSK13, list9, bcoboemnl472222, bcoboemnl482222, bcoboemnl492222, bcoboemnl502222, bcoboemnl512222));
                                            }
                                            return RHta768t.f6rOkeW;
                                        }
                                    };
                                    a9wpCYS4.IlzY9q(NypfFTf18);
                                    OeH2scV0n oeH2scV0n102222 = (OeH2scV0n) NypfFTf18;
                                    dLG4I dlg4i142222 = dlg4i3;
                                    HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i142222) | a9wpCYS4.ADIKda(hyAptSK13);
                                    NypfFTf19 = a9wpCYS4.NypfFTf();
                                    if (!HFMOOd6dn10) {
                                    }
                                    NypfFTf19 = new xfo6yg(dlg4i142222, hyAptSK13, 3);
                                    a9wpCYS4.IlzY9q(NypfFTf19);
                                    OeH2scV0n oeH2scV0n112222 = (OeH2scV0n) NypfFTf19;
                                    dLG4I dlg4i152222 = dlg4i4;
                                    HFMOOd6dn11 = a9wpCYS4.HFMOOd6dn(dlg4i152222) | a9wpCYS4.ADIKda(hyAptSK13);
                                    NypfFTf20 = a9wpCYS4.NypfFTf();
                                    if (!HFMOOd6dn11) {
                                    }
                                    NypfFTf20 = new xfo6yg(dlg4i152222, hyAptSK13, 4);
                                    a9wpCYS4.IlzY9q(NypfFTf20);
                                    OeH2scV0n oeH2scV0n122222 = (OeH2scV0n) NypfFTf20;
                                    dLG4I dlg4i162222 = dlg4i8;
                                    HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(dlg4i162222) | a9wpCYS4.ADIKda(hyAptSK13);
                                    NypfFTf21 = a9wpCYS4.NypfFTf();
                                    if (!HFMOOd6dn12) {
                                    }
                                    NypfFTf21 = new xfo6yg(dlg4i162222, hyAptSK13, 5);
                                    a9wpCYS4.IlzY9q(NypfFTf21);
                                    EffectDef_vg0.ADIKda(str2022, z2222, i20, booleanValue, z18, oeH2scV0n102222, oeH2scV0n112222, oeH2scV0n122222, (OeH2scV0n) NypfFTf21, oeH2scV0n8, oeH2scV0n7, null, xxxbs82, z23, z16, str1922, oeH2scV0n9, MgROj4h22, str17, a9wpCYS4, ((intValue << 6) & 7168) | ((intValue << 3) & 57344), intValue & 896, 2048);
                                    return RHta768t.f6rOkeW;
                                }
                            }, a9wpCYS);
                            bcOBOeMNL bcoboemnl472 = bcoboemnl22;
                            final DzgBfVgY dzgBfVgY62 = dzgBfVgY3;
                            PoseTrack_I5TUgJER ABtCvv22 = EffectDef_ahYTF0COw.ABtCvv(1898591174, new uWpAqM(hyAptSK7, list, dlg4i11, dlg4i, dlg4i5, dlg4i6, dlg4i7, dzgBfVgY62, bcoboemnl432, dlg4i2, j, j2, hZG6iE92, gDlMcAC, bcoboemnl14, bcoboemnl422, bcoboemnl472, bcoboemnl462), a9wpCYS);
                            if (uhflr2.whjgU()) {
                            }
                            i54hsdt5 = i54hsdt4;
                            i5TUgJER = ABtCvv;
                            a9wpCYS.rinpGNjq6(2076085536);
                            a9wpCYS.VqSO4Lt(false);
                            Timeline_UIHeku9.whjgU(oeH2scV0n4, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(-617112939, new GDlMcAC() { // from class: xBM3zQO
                                @Override // defpackage.GDlMcAC
                                public final Object whjgU(Object obj11, Object obj12, Object obj13) {
                                    PoseTrack_jmuqr jmuqrVar = (PoseTrack_jmuqr) obj11;
                                    PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj12;
                                    int intValue = ((Integer) obj13).intValue();
                                    jmuqrVar.getClass();
                                    if ((intValue & 6) == 0) {
                                        intValue |= a9wpCYS4.HFMOOd6dn(jmuqrVar) ? 4 : 2;
                                    }
                                    if (a9wpCYS4.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                                        DzgBfVgY dzgBfVgY7 = DzgBfVgY.this;
                                        DataModel_yluye yluyeVar = new DataModel_yluye(str, dzgBfVgY7 != null ? dzgBfVgY7.getKey() : null);
                                        clnTCv2M clntcv2m2 = clntcv2m;
                                        NEY1uf nEY1uf = new NEY1uf(clntcv2m2.p08muzCW(), !list.isEmpty(), oeH2scV0n2);
                                        int i19 = i;
                                        EffectDef_rFNUJbAal.l844Z(jmuqrVar, dzgBfVgY7, j, j2, yluyeVar, null, null, oq9Xze3p.w1oFEcp8(nEY1uf, new NEY1uf(i19 > 0 ? i19 > 1 ? clntcv2m2.qXVWGl(i19) : clntcv2m2.b3DvlD2IU() : clntcv2m2.ybHySMqe(), i19 > 0, oeH2scV0n3)), a9wpCYS4, intValue & 14, 48);
                                    } else {
                                        a9wpCYS4.VIhQS3();
                                    }
                                    return RHta768t.f6rOkeW;
                                }
                            }, a9wpCYS), null, i5TUgJER2, i54hsdt5, null, EffectDef_ahYTF0COw.ABtCvv(-165678736, new PoseTrack_m2bZynyP(list, uhflr2, hyAptSK122, hZG6iE9, i5TUgJER, clntcv2m, oeH2scV0n, isrlw8zyg2, hyAptSK7, bcoboemnl422, bcoboemnl432, bcoboemnl472, bcoboemnl462, dlg4i3, dlg4i4, dlg4i8, dlg4i9, bcoboemnl442, hZG6iE94, ABtCvv22), a9wpCYS), a9wpCYS, (i6 & 14) | 100666368 | ((i6 >> 18) & Token.DOT), Token.COLONCOLON);
                        }
                    }
                    dzgBfVgY3 = dzgBfVgY5;
                    if (hyAptSK8 != null) {
                    }
                    valueOf = Integer.valueOf(((Number) bcoboemnl28.getValue()).intValue());
                    ADIKda2 = ((i7 & 7168) == 2048) | a9wpCYS.ADIKda(hyAptSK10) | a9wpCYS.ADIKda(dzgBfVgY5);
                    NypfFTf = a9wpCYS.NypfFTf();
                    if (ADIKda2) {
                    }
                    obj5 = obj8;
                    str3 = str2;
                    num = valueOf;
                    i54hsdt = QVd7WzeM2;
                    hyAptSK = hyAptSK8;
                    bcoboemnl2 = bcoboemnl;
                    bcoboemnl3 = bcoboemnl26;
                    bcoboemnl4 = bcoboemnl27;
                    bcoboemnl5 = bcoboemnl28;
                    Ads_z = true;
                    Object jmGljJ2 = new JmGljJ(hyAptSK10, dzgBfVgY, dzgBfVgY5, dlg4i2, null, 6);
                    hyAptSK2 = hyAptSK10;
                    a9wpCYS.IlzY9q(jmGljJ2);
                    NypfFTf = jmGljJ2;
                    EffectDef_wMIEmhTEE.nxY6Wnl(str, str3, num, (HZG6iE9) NypfFTf, a9wpCYS);
                    if (!UhKhm3qDn.isEmpty()) {
                    }
                    z2 = false;
                    if (hyAptSK != null) {
                    }
                    Boolean valueOf22 = Boolean.valueOf(z2);
                    ADIKda3 = a9wpCYS.ADIKda(hyAptSK) | a9wpCYS.pCMOplmOO(z2) | a9wpCYS.HFMOOd6dn(bcoboemnl3) | a9wpCYS.HFMOOd6dn(bcoboemnl25) | a9wpCYS.HFMOOd6dn(bcoboemnl4) | a9wpCYS.HFMOOd6dn(bcoboemnl5);
                    NypfFTf2 = a9wpCYS.NypfFTf();
                    if (ADIKda3) {
                    }
                    bcOBOeMNL bcoboemnl292 = bcoboemnl5;
                    bcOBOeMNL bcoboemnl302 = bcoboemnl3;
                    HyAptSK hyAptSK112 = hyAptSK;
                    NypfFTf2 = new NHk3DNyZ3(hyAptSK112, z2, bcoboemnl302, bcoboemnl25, bcoboemnl4, bcoboemnl292, (Skjdi) null);
                    hyAptSK3 = hyAptSK112;
                    bcoboemnl6 = bcoboemnl302;
                    bcoboemnl7 = bcoboemnl292;
                    a9wpCYS.IlzY9q(NypfFTf2);
                    EffectDef_wMIEmhTEE.DeqBrqJkz(str9, valueOf22, (HZG6iE9) NypfFTf2, a9wpCYS);
                    if (hyAptSK3 != null) {
                    }
                    bcoboemnl8 = bcoboemnl2;
                    HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(bcoboemnl8) | a9wpCYS.HFMOOd6dn(str4) | a9wpCYS.ADIKda(list4) | a9wpCYS.HFMOOd6dn(bcoboemnl6) | a9wpCYS.HFMOOd6dn(bcoboemnl25) | a9wpCYS.HFMOOd6dn(bcoboemnl4) | a9wpCYS.HFMOOd6dn(bcoboemnl7);
                    Object NypfFTf152 = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn2) {
                    }
                    Object obj92 = obj5;
                    str5 = str4;
                    List list62 = list4;
                    bcOBOeMNL bcoboemnl312 = bcoboemnl4;
                    obj6 = obj92;
                    bcoboemnl9 = bcoboemnl6;
                    i4 = i12;
                    i5 = i13;
                    hyAptSK4 = hyAptSK2;
                    qf5xmecVar = new qf5xmec(str5, bcoboemnl8, list62, bcoboemnl9, bcoboemnl25, bcoboemnl312, bcoboemnl7, (Skjdi) null);
                    list5 = list62;
                    bcoboemnl10 = bcoboemnl312;
                    bcoboemnl11 = bcoboemnl7;
                    bcoboemnl12 = bcoboemnl8;
                    bcoboemnl13 = bcoboemnl25;
                    a9wpCYS.IlzY9q(qf5xmecVar);
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) qf5xmecVar, str5);
                    HFMOOd6dn3 = a9wpCYS.HFMOOd6dn((String) bcoboemnl12.getValue()) | (i5 == 32 ? Ads_z : false);
                    NypfFTf3 = a9wpCYS.NypfFTf();
                    if (!HFMOOd6dn3) {
                    }
                    NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.TRUE);
                    a9wpCYS.IlzY9q(NypfFTf3);
                    bcOBOeMNL bcoboemnl322 = (bcOBOeMNL) NypfFTf3;
                    if (i5 == 32) {
                    }
                    NypfFTf4 = a9wpCYS.NypfFTf();
                    if (!z3) {
                    }
                    NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                    a9wpCYS.IlzY9q(NypfFTf4);
                    bcOBOeMNL bcoboemnl332 = (bcOBOeMNL) NypfFTf4;
                    it3 = list5.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                        }
                    }
                    hyAptSK5 = (HyAptSK) obj7;
                    if (hyAptSK5 == null) {
                    }
                    bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i10, a9wpCYS2);
                    if (hyAptSK4 != null) {
                        List list72 = PoseTrack_nNYZkbiv.f6rOkeW;
                        if (!PoseTrack_nNYZkbiv.whjgU(hyAptSK4.whjgU)) {
                        }
                        z5 = Ads_z;
                        if (hyAptSK4 != null) {
                        }
                        Boolean valueOf322 = Boolean.valueOf(z5);
                        Boolean bool22 = (Boolean) bcoboemnl14.getValue();
                        bool22.getClass();
                        HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(nxY6Wnl2) | a9wpCYS2.ADIKda(hyAptSK4) | a9wpCYS2.pCMOplmOO(z5) | a9wpCYS2.HFMOOd6dn(bcoboemnl14);
                        NypfFTf5 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn4) {
                        }
                        hyAptSK7 = hyAptSK4;
                        NypfFTf5 = new ZAP5UFT(hyAptSK7, nxY6Wnl2, z5, bcoboemnl14, (Skjdi) null);
                        a9wpCYS2.IlzY9q(NypfFTf5);
                        EffectDef_wMIEmhTEE.nxY6Wnl(str12, valueOf322, bool22, (HZG6iE9) NypfFTf5, a9wpCYS2);
                        HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(nxY6Wnl2);
                        NypfFTf6 = a9wpCYS2.NypfFTf();
                        if (!HFMOOd6dn5) {
                        }
                        NypfFTf6 = new vQg7V(nxY6Wnl2, 21);
                        a9wpCYS2.IlzY9q(NypfFTf6);
                        EffectDef_wMIEmhTEE.pCMOplmOO(RHta768t.f6rOkeW, (dLG4I) NypfFTf6, a9wpCYS2);
                        if (hyAptSK6 != null) {
                        }
                        HFMOOd6dn6 = a9wpCYS2.HFMOOd6dn(bcoboemnl12);
                        NypfFTf7 = a9wpCYS2.NypfFTf();
                        if (!HFMOOd6dn6) {
                        }
                        NypfFTf7 = new c6RPsOJ(bcoboemnl12, 11);
                        a9wpCYS2.IlzY9q(NypfFTf7);
                        i54hsdt2 = i54hsdt;
                        UgSSdblux2 = PoseTrack_O0iJc.UgSSdblux(i54hsdt2, z12, (OeH2scV0n) NypfFTf7, a9wpCYS2);
                        arrayList = new ArrayList(vughN.nRQYckxJL(list5, 10));
                        it4 = list5.iterator();
                        while (it4.hasNext()) {
                        }
                        if (i5 != 32) {
                        }
                        NypfFTf8 = a9wpCYS2.NypfFTf();
                        if (!Ads_z) {
                        }
                        NypfFTf8 = EffectDef_lpDEzQ097.Nz1TwXGk(BVWVeKmIb.veVFw0SX(arrayList));
                        a9wpCYS2.IlzY9q(NypfFTf8);
                        bcOBOeMNL bcoboemnl3622 = (bcOBOeMNL) NypfFTf8;
                        ADIKda4 = a9wpCYS2.ADIKda(arrayList) | a9wpCYS2.HFMOOd6dn(bcoboemnl3622) | a9wpCYS2.ADIKda(list5) | a9wpCYS2.HFMOOd6dn(bcoboemnl12) | a9wpCYS2.HFMOOd6dn(bcoboemnl15) | a9wpCYS2.HFMOOd6dn(bcoboemnl13) | a9wpCYS2.HFMOOd6dn(bcoboemnl18) | a9wpCYS2.HFMOOd6dn(bcoboemnl16) | a9wpCYS2.HFMOOd6dn(UgSSdblux2);
                        NypfFTf9 = a9wpCYS2.NypfFTf();
                        if (ADIKda4) {
                        }
                        i54hsdt3 = i54hsdt2;
                        bcOBOeMNL bcoboemnl3722 = bcoboemnl12;
                        uhflr = UgSSdblux2;
                        arrayList2 = arrayList;
                        bcOBOeMNL bcoboemnl3822 = bcoboemnl13;
                        List list822 = list5;
                        bcOBOeMNL bcoboemnl3922 = bcoboemnl15;
                        bcOBOeMNL bcoboemnl4022 = bcoboemnl18;
                        bcOBOeMNL bcoboemnl4122 = bcoboemnl16;
                        a9wpCYS3 = a9wpCYS;
                        Object fEAMNPWgP22 = new FEAMNPWgP(arrayList2, uhflr, bcoboemnl3622, list822, bcoboemnl3722, bcoboemnl3922, bcoboemnl3822, bcoboemnl4022, bcoboemnl4122, (Skjdi) null);
                        bcoboemnl19 = bcoboemnl3722;
                        bcoboemnl20 = bcoboemnl3922;
                        bcoboemnl21 = bcoboemnl3822;
                        bcoboemnl22 = bcoboemnl4022;
                        bcoboemnl23 = bcoboemnl4122;
                        a9wpCYS3.IlzY9q(fEAMNPWgP22);
                        NypfFTf9 = fEAMNPWgP22;
                        EffectDef_wMIEmhTEE.HyZdy(a9wpCYS3, (HZG6iE9) NypfFTf9, arrayList2);
                        final ArrayList ezDzCv6222 = OxPs1.ezDzCv6(list);
                        uhflr2 = uhflr;
                        final bcOBOeMNL bcoboemnl4222 = bcoboemnl20;
                        final bcOBOeMNL bcoboemnl4322 = bcoboemnl21;
                        i54hsdt4 = i54hsdt3;
                        final bcOBOeMNL bcoboemnl4422 = bcoboemnl17;
                        HyAptSK hyAptSK1222 = hyAptSK6;
                        final bcOBOeMNL bcoboemnl4522 = bcoboemnl19;
                        final bcOBOeMNL bcoboemnl4622 = bcoboemnl23;
                        ABtCvv = EffectDef_ahYTF0COw.ABtCvv(2098807083, new YsV9M() { // from class: vhDi48Qjc
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:105:0x01be  */
                            /* JADX WARN: Removed duplicated region for block: B:106:0x0189  */
                            /* JADX WARN: Removed duplicated region for block: B:111:0x0147  */
                            /* JADX WARN: Removed duplicated region for block: B:37:0x0136  */
                            /* JADX WARN: Removed duplicated region for block: B:39:0x017d  */
                            /* JADX WARN: Removed duplicated region for block: B:42:0x01bb  */
                            /* JADX WARN: Removed duplicated region for block: B:48:0x01d6  */
                            /* JADX WARN: Removed duplicated region for block: B:51:0x0217  */
                            /* JADX WARN: Removed duplicated region for block: B:68:0x02c0 A[ADDED_TO_REGION] */
                            /* JADX WARN: Removed duplicated region for block: B:72:0x02e8 A[ADDED_TO_REGION] */
                            /* JADX WARN: Removed duplicated region for block: B:75:0x0306 A[ADDED_TO_REGION] */
                            /* JADX WARN: Removed duplicated region for block: B:78:0x0324 A[ADDED_TO_REGION] */
                            /* JADX WARN: Removed duplicated region for block: B:89:0x0246  */
                            /* JADX WARN: Removed duplicated region for block: B:90:0x01dd  */
                            @Override // defpackage.YsV9M
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object UgSSdblux(Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16) {
                                DataModel_yluye yluyeVar;
                                String str13;
                                FwjSc fwjSc;
                                int i19;
                                EffectDef_mkhcLAB vb7vwAyf;
                                String str14;
                                boolean z13;
                                String ul9uLJUM3;
                                Object obj17;
                                boolean z14;
                                boolean z15;
                                OeH2scV0n oeH2scV0n6;
                                OeH2scV0n oeH2scV0n7;
                                String str15;
                                OeH2scV0n oeH2scV0n8;
                                boolean z16;
                                clnTCv2M clntcv2m2;
                                String txjLFkfK;
                                boolean z17;
                                int i20;
                                OeH2scV0n oeH2scV0n9;
                                boolean HFMOOd6dn9;
                                Object NypfFTf18;
                                boolean z18;
                                Object obj18;
                                boolean HFMOOd6dn10;
                                Object NypfFTf19;
                                boolean HFMOOd6dn11;
                                Object NypfFTf20;
                                boolean HFMOOd6dn12;
                                Object NypfFTf21;
                                final HyAptSK hyAptSK13 = (HyAptSK) obj11;
                                final boolean booleanValue = ((Boolean) obj12).booleanValue();
                                xxxBs8 xxxbs82 = (xxxBs8) obj13;
                                boolean booleanValue2 = ((Boolean) obj14).booleanValue();
                                PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj15;
                                int intValue = ((Integer) obj16).intValue();
                                hyAptSK13.getClass();
                                xxxbs82.getClass();
                                final List list9 = list;
                                Iterator it10 = list9.iterator();
                                int DataModel_i21 = 0;
                                while (true) {
                                    if (!it10.hasNext()) {
                                        DataModel_i21 = -1;
                                        break;
                                    }
                                    if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) it10.next()).f6rOkeW, hyAptSK13.f6rOkeW)) {
                                        break;
                                    }
                                    DataModel_i21++;
                                }
                                IVy471p iVy471p = (IVy471p) BVWVeKmIb.rhcemTaC(ezDzCv6222, DataModel_i21);
                                boolean z19 = iVy471p == IVy471p.QVd7WzeM;
                                boolean z20 = (((Collection) dlg4i.invoke(hyAptSK13)).isEmpty() && ((Collection) dlg4i5.invoke(hyAptSK13)).isEmpty() && ((Map) dlg4i6.invoke(hyAptSK13)).isEmpty() && ((Collection) dlg4i7.invoke(hyAptSK13)).isEmpty()) ? false : true;
                                String str16 = hyAptSK13.whjgU;
                                t1WXl4G t1wxl4g = t1WXl4G.whjgU;
                                boolean ezDzCv63 = t1wxl4g.ezDzCv6(str16);
                                boolean z21 = EffectDef_X5eGk7w.whjgU(str16) != null;
                                String str17 = null;
                                FwjSc l844Z2 = ezDzCv63 ? t1wxl4g.l844Z(str16) : null;
                                if (ezDzCv63) {
                                    t1wxl4g.f6rOkeW.getClass();
                                    yluyeVar = Timeline_EckHGY.UgSSdblux(str16);
                                } else {
                                    yluyeVar = null;
                                }
                                if (!ezDzCv63) {
                                    vb7vwAyf = new hVK2fdOz(false);
                                } else {
                                    if (!z21) {
                                        String str18 = "";
                                        if (yluyeVar == null || (str13 = (String) yluyeVar.ADIKda) == null) {
                                            str13 = "";
                                        }
                                        if (yluyeVar == null || (str14 = (String) yluyeVar.AAWjF6fH) == null) {
                                            fwjSc = l844Z2;
                                            if (fwjSc != null) {
                                                str18 = fwjSc.f6rOkeW;
                                            }
                                        } else {
                                            str18 = str14;
                                            fwjSc = l844Z2;
                                        }
                                        i19 = 1;
                                        vb7vwAyf = (fwjSc != null ? fwjSc.pCMOplmOO : null) == ARK7g.ETXmI ? new Vb7vwAyf(str13, str18) : (fwjSc == null || fwjSc.QVd7WzeM) ? new xRXmKmH(str13, str18) : new FXRKSW(str13, fwjSc.whjgU);
                                        z13 = vb7vwAyf instanceof hVK2fdOz;
                                        ul9uLJUM3 = hyAptSK13.ul9uLJUM();
                                        boolean z2222 = !hyAptSK13.ezDzCv6;
                                        int i22 = (z20 || !z13) ? 0 : i19;
                                        obj17 = FIgRr.f6rOkeW;
                                        if (z13) {
                                            a9wpCYS4.rinpGNjq6(-569986318);
                                            a9wpCYS4.VqSO4Lt(false);
                                            z15 = false;
                                            z14 = z19;
                                            oeH2scV0n6 = null;
                                        } else {
                                            a9wpCYS4.rinpGNjq6(-569974568);
                                            dLG4I dlg4i12 = dlg4i9;
                                            boolean HFMOOd6dn13 = a9wpCYS4.HFMOOd6dn(dlg4i12) | a9wpCYS4.ADIKda(hyAptSK13);
                                            Object NypfFTf22 = a9wpCYS4.NypfFTf();
                                            if (HFMOOd6dn13 || NypfFTf22 == obj17) {
                                                z14 = z19;
                                                NypfFTf22 = new xfo6yg(dlg4i12, hyAptSK13, i19);
                                                a9wpCYS4.IlzY9q(NypfFTf22);
                                            } else {
                                                z14 = z19;
                                            }
                                            z15 = false;
                                            a9wpCYS4.VqSO4Lt(false);
                                            oeH2scV0n6 = (OeH2scV0n) NypfFTf22;
                                        }
                                        if (z13) {
                                            a9wpCYS4.rinpGNjq6(-569893070);
                                            a9wpCYS4.VqSO4Lt(z15);
                                            oeH2scV0n7 = null;
                                        } else {
                                            a9wpCYS4.rinpGNjq6(-569881165);
                                            Object obj19 = bcoboemnl4422;
                                            boolean HFMOOd6dn14 = a9wpCYS4.HFMOOd6dn(obj19) | a9wpCYS4.ADIKda(hyAptSK13);
                                            Object NypfFTf23 = a9wpCYS4.NypfFTf();
                                            if (HFMOOd6dn14 || NypfFTf23 == obj17) {
                                                NypfFTf23 = new Q4tmNhX(hyAptSK13, 18, obj19);
                                                a9wpCYS4.IlzY9q(NypfFTf23);
                                            }
                                            a9wpCYS4.VqSO4Lt(false);
                                            oeH2scV0n7 = (OeH2scV0n) NypfFTf23;
                                        }
                                        int i2322 = i22;
                                        boolean z23 = iVy471p != IVy471p.AAWjF6fH;
                                        if (z14 && z13) {
                                            str15 = ul9uLJUM3;
                                            oeH2scV0n8 = oeH2scV0n6;
                                            z16 = false;
                                        } else {
                                            str15 = ul9uLJUM3;
                                            oeH2scV0n8 = oeH2scV0n6;
                                            z16 = true;
                                        }
                                        clntcv2m2 = clntcv2m;
                                        if (z14) {
                                            clntcv2m2.getClass();
                                            if (z13) {
                                                txjLFkfK = null;
                                            } else if (vb7vwAyf instanceof xRXmKmH) {
                                                xRXmKmH xrxmkmh = (xRXmKmH) vb7vwAyf;
                                                txjLFkfK = clntcv2m2.mmKyTe(xrxmkmh.v1apS, xrxmkmh.LjzdkTaiR);
                                            } else if (vb7vwAyf instanceof Vb7vwAyf) {
                                                Vb7vwAyf vb7vwAyf2 = (Vb7vwAyf) vb7vwAyf;
                                                txjLFkfK = clntcv2m2.IxbZx(vb7vwAyf2.v1apS, vb7vwAyf2.LjzdkTaiR);
                                            } else {
                                                if (!(vb7vwAyf instanceof FXRKSW)) {
                                                    Analytics_hLre3N.ADIKda();
                                                    return null;
                                                }
                                                FXRKSW fxrksw = (FXRKSW) vb7vwAyf;
                                                txjLFkfK = clntcv2m2.txjLFkfK(fxrksw.v1apS, fxrksw.LjzdkTaiR);
                                            }
                                        } else {
                                            txjLFkfK = clntcv2m2.f96LEpA();
                                        }
                                        String str1922 = txjLFkfK;
                                        if (z14) {
                                            z17 = false;
                                            a9wpCYS4.rinpGNjq6(-569439726);
                                            a9wpCYS4.VqSO4Lt(false);
                                            i20 = i2322;
                                            oeH2scV0n9 = null;
                                        } else {
                                            a9wpCYS4.rinpGNjq6(-569478506);
                                            dLG4I dlg4i13 = dlg4i11;
                                            boolean HFMOOd6dn15 = a9wpCYS4.HFMOOd6dn(dlg4i13) | a9wpCYS4.ADIKda(hyAptSK13);
                                            Object NypfFTf24 = a9wpCYS4.NypfFTf();
                                            if (HFMOOd6dn15 || NypfFTf24 == obj17) {
                                                NypfFTf24 = new xfo6yg(dlg4i13, hyAptSK13, 2);
                                                a9wpCYS4.IlzY9q(NypfFTf24);
                                            }
                                            z17 = false;
                                            a9wpCYS4.VqSO4Lt(false);
                                            i20 = i2322;
                                            oeH2scV0n9 = (OeH2scV0n) NypfFTf24;
                                        }
                                        String str2022 = str15;
                                        String MgROj4h22 = clntcv2m2.MgROj4h();
                                        if (z13 && ((hVK2fdOz) vb7vwAyf).v1apS) {
                                            str17 = clntcv2m2.r8XD9sx();
                                        }
                                        if ((((intValue & Token.DOT) ^ 48) > 32 && a9wpCYS4.pCMOplmOO(booleanValue)) || (intValue & 48) == 32) {
                                            z17 = true;
                                        }
                                        final uHflR uhflr32222 = uhflr2;
                                        boolean HFMOOd6dn162222 = a9wpCYS4.HFMOOd6dn(uhflr32222) | z17 | a9wpCYS4.pCMOplmOO(z20) | a9wpCYS4.ADIKda(list9);
                                        final boolean z242222 = z20;
                                        final bcOBOeMNL bcoboemnl472222 = bcoboemnl4522;
                                        boolean HFMOOd6dn172222 = HFMOOd6dn162222 | a9wpCYS4.HFMOOd6dn(bcoboemnl472222);
                                        final bcOBOeMNL bcoboemnl482222 = bcoboemnl4222;
                                        boolean HFMOOd6dn182222 = HFMOOd6dn172222 | a9wpCYS4.HFMOOd6dn(bcoboemnl482222);
                                        final bcOBOeMNL bcoboemnl492222 = bcoboemnl4322;
                                        boolean HFMOOd6dn192222 = HFMOOd6dn182222 | a9wpCYS4.HFMOOd6dn(bcoboemnl492222);
                                        final bcOBOeMNL bcoboemnl502222 = bcoboemnl22;
                                        boolean HFMOOd6dn202222 = HFMOOd6dn192222 | a9wpCYS4.HFMOOd6dn(bcoboemnl502222);
                                        final bcOBOeMNL bcoboemnl512222 = bcoboemnl4622;
                                        HFMOOd6dn9 = HFMOOd6dn202222 | a9wpCYS4.HFMOOd6dn(bcoboemnl512222) | a9wpCYS4.ADIKda(hyAptSK13);
                                        NypfFTf18 = a9wpCYS4.NypfFTf();
                                        if (!HFMOOd6dn9 || NypfFTf18 == obj17) {
                                            z18 = booleanValue2;
                                            obj18 = obj17;
                                            NypfFTf18 = new OeH2scV0n() { // from class: YqkEjRBTS
                                                @Override // defpackage.OeH2scV0n
                                                public final Object f6rOkeW() {
                                                    boolean z25 = booleanValue;
                                                    uHflR uhflr4 = uhflr32222;
                                                    if (z25) {
                                                        uhflr4.pCMOplmOO();
                                                    } else if (z242222) {
                                                        uhflr4.ul9uLJUM(new SudRigEj(hyAptSK13, list9, bcoboemnl472222, bcoboemnl482222, bcoboemnl492222, bcoboemnl502222, bcoboemnl512222));
                                                    }
                                                    return RHta768t.f6rOkeW;
                                                }
                                            };
                                            a9wpCYS4.IlzY9q(NypfFTf18);
                                        } else {
                                            z18 = booleanValue2;
                                            obj18 = obj17;
                                        }
                                        OeH2scV0n oeH2scV0n102222 = (OeH2scV0n) NypfFTf18;
                                        dLG4I dlg4i142222 = dlg4i3;
                                        HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i142222) | a9wpCYS4.ADIKda(hyAptSK13);
                                        NypfFTf19 = a9wpCYS4.NypfFTf();
                                        if (!HFMOOd6dn10 || NypfFTf19 == obj18) {
                                            NypfFTf19 = new xfo6yg(dlg4i142222, hyAptSK13, 3);
                                            a9wpCYS4.IlzY9q(NypfFTf19);
                                        }
                                        OeH2scV0n oeH2scV0n112222 = (OeH2scV0n) NypfFTf19;
                                        dLG4I dlg4i152222 = dlg4i4;
                                        HFMOOd6dn11 = a9wpCYS4.HFMOOd6dn(dlg4i152222) | a9wpCYS4.ADIKda(hyAptSK13);
                                        NypfFTf20 = a9wpCYS4.NypfFTf();
                                        if (!HFMOOd6dn11 || NypfFTf20 == obj18) {
                                            NypfFTf20 = new xfo6yg(dlg4i152222, hyAptSK13, 4);
                                            a9wpCYS4.IlzY9q(NypfFTf20);
                                        }
                                        OeH2scV0n oeH2scV0n122222 = (OeH2scV0n) NypfFTf20;
                                        dLG4I dlg4i162222 = dlg4i8;
                                        HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(dlg4i162222) | a9wpCYS4.ADIKda(hyAptSK13);
                                        NypfFTf21 = a9wpCYS4.NypfFTf();
                                        if (!HFMOOd6dn12 || NypfFTf21 == obj18) {
                                            NypfFTf21 = new xfo6yg(dlg4i162222, hyAptSK13, 5);
                                            a9wpCYS4.IlzY9q(NypfFTf21);
                                        }
                                        EffectDef_vg0.ADIKda(str2022, z2222, i20, booleanValue, z18, oeH2scV0n102222, oeH2scV0n112222, oeH2scV0n122222, (OeH2scV0n) NypfFTf21, oeH2scV0n8, oeH2scV0n7, null, xxxbs82, z23, z16, str1922, oeH2scV0n9, MgROj4h22, str17, a9wpCYS4, ((intValue << 6) & 7168) | ((intValue << 3) & 57344), intValue & 896, 2048);
                                        return RHta768t.f6rOkeW;
                                    }
                                    vb7vwAyf = new hVK2fdOz(true);
                                }
                                i19 = 1;
                                z13 = vb7vwAyf instanceof hVK2fdOz;
                                ul9uLJUM3 = hyAptSK13.ul9uLJUM();
                                boolean z22222 = !hyAptSK13.ezDzCv6;
                                if (z20) {
                                }
                                obj17 = FIgRr.f6rOkeW;
                                if (z13) {
                                }
                                if (z13) {
                                }
                                int i23222 = i22;
                                if (iVy471p != IVy471p.AAWjF6fH) {
                                }
                                if (z14) {
                                }
                                str15 = ul9uLJUM3;
                                oeH2scV0n8 = oeH2scV0n6;
                                z16 = true;
                                clntcv2m2 = clntcv2m;
                                if (z14) {
                                }
                                String str19222 = txjLFkfK;
                                if (z14) {
                                }
                                String str20222 = str15;
                                String MgROj4h222 = clntcv2m2.MgROj4h();
                                if (z13) {
                                    str17 = clntcv2m2.r8XD9sx();
                                }
                                if (((intValue & Token.DOT) ^ 48) > 32) {
                                    z17 = true;
                                    final uHflR uhflr322222 = uhflr2;
                                    boolean HFMOOd6dn1622222 = a9wpCYS4.HFMOOd6dn(uhflr322222) | z17 | a9wpCYS4.pCMOplmOO(z20) | a9wpCYS4.ADIKda(list9);
                                    final boolean z2422222 = z20;
                                    final bcOBOeMNL bcoboemnl4722222 = bcoboemnl4522;
                                    boolean HFMOOd6dn1722222 = HFMOOd6dn1622222 | a9wpCYS4.HFMOOd6dn(bcoboemnl4722222);
                                    final bcOBOeMNL bcoboemnl4822222 = bcoboemnl4222;
                                    boolean HFMOOd6dn1822222 = HFMOOd6dn1722222 | a9wpCYS4.HFMOOd6dn(bcoboemnl4822222);
                                    final bcOBOeMNL bcoboemnl4922222 = bcoboemnl4322;
                                    boolean HFMOOd6dn1922222 = HFMOOd6dn1822222 | a9wpCYS4.HFMOOd6dn(bcoboemnl4922222);
                                    final bcOBOeMNL bcoboemnl5022222 = bcoboemnl22;
                                    boolean HFMOOd6dn2022222 = HFMOOd6dn1922222 | a9wpCYS4.HFMOOd6dn(bcoboemnl5022222);
                                    final bcOBOeMNL bcoboemnl5122222 = bcoboemnl4622;
                                    HFMOOd6dn9 = HFMOOd6dn2022222 | a9wpCYS4.HFMOOd6dn(bcoboemnl5122222) | a9wpCYS4.ADIKda(hyAptSK13);
                                    NypfFTf18 = a9wpCYS4.NypfFTf();
                                    if (HFMOOd6dn9) {
                                    }
                                    z18 = booleanValue2;
                                    obj18 = obj17;
                                    NypfFTf18 = new OeH2scV0n() { // from class: YqkEjRBTS
                                        @Override // defpackage.OeH2scV0n
                                        public final Object f6rOkeW() {
                                            boolean z25 = booleanValue;
                                            uHflR uhflr4 = uhflr322222;
                                            if (z25) {
                                                uhflr4.pCMOplmOO();
                                            } else if (z2422222) {
                                                uhflr4.ul9uLJUM(new SudRigEj(hyAptSK13, list9, bcoboemnl4722222, bcoboemnl4822222, bcoboemnl4922222, bcoboemnl5022222, bcoboemnl5122222));
                                            }
                                            return RHta768t.f6rOkeW;
                                        }
                                    };
                                    a9wpCYS4.IlzY9q(NypfFTf18);
                                    OeH2scV0n oeH2scV0n1022222 = (OeH2scV0n) NypfFTf18;
                                    dLG4I dlg4i1422222 = dlg4i3;
                                    HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i1422222) | a9wpCYS4.ADIKda(hyAptSK13);
                                    NypfFTf19 = a9wpCYS4.NypfFTf();
                                    if (!HFMOOd6dn10) {
                                    }
                                    NypfFTf19 = new xfo6yg(dlg4i1422222, hyAptSK13, 3);
                                    a9wpCYS4.IlzY9q(NypfFTf19);
                                    OeH2scV0n oeH2scV0n1122222 = (OeH2scV0n) NypfFTf19;
                                    dLG4I dlg4i1522222 = dlg4i4;
                                    HFMOOd6dn11 = a9wpCYS4.HFMOOd6dn(dlg4i1522222) | a9wpCYS4.ADIKda(hyAptSK13);
                                    NypfFTf20 = a9wpCYS4.NypfFTf();
                                    if (!HFMOOd6dn11) {
                                    }
                                    NypfFTf20 = new xfo6yg(dlg4i1522222, hyAptSK13, 4);
                                    a9wpCYS4.IlzY9q(NypfFTf20);
                                    OeH2scV0n oeH2scV0n1222222 = (OeH2scV0n) NypfFTf20;
                                    dLG4I dlg4i1622222 = dlg4i8;
                                    HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(dlg4i1622222) | a9wpCYS4.ADIKda(hyAptSK13);
                                    NypfFTf21 = a9wpCYS4.NypfFTf();
                                    if (!HFMOOd6dn12) {
                                    }
                                    NypfFTf21 = new xfo6yg(dlg4i1622222, hyAptSK13, 5);
                                    a9wpCYS4.IlzY9q(NypfFTf21);
                                    EffectDef_vg0.ADIKda(str20222, z22222, i20, booleanValue, z18, oeH2scV0n1022222, oeH2scV0n1122222, oeH2scV0n1222222, (OeH2scV0n) NypfFTf21, oeH2scV0n8, oeH2scV0n7, null, xxxbs82, z23, z16, str19222, oeH2scV0n9, MgROj4h222, str17, a9wpCYS4, ((intValue << 6) & 7168) | ((intValue << 3) & 57344), intValue & 896, 2048);
                                    return RHta768t.f6rOkeW;
                                }
                                z17 = true;
                                final uHflR uhflr3222222 = uhflr2;
                                boolean HFMOOd6dn16222222 = a9wpCYS4.HFMOOd6dn(uhflr3222222) | z17 | a9wpCYS4.pCMOplmOO(z20) | a9wpCYS4.ADIKda(list9);
                                final boolean z24222222 = z20;
                                final bcOBOeMNL bcoboemnl47222222 = bcoboemnl4522;
                                boolean HFMOOd6dn17222222 = HFMOOd6dn16222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl47222222);
                                final bcOBOeMNL bcoboemnl48222222 = bcoboemnl4222;
                                boolean HFMOOd6dn18222222 = HFMOOd6dn17222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl48222222);
                                final bcOBOeMNL bcoboemnl49222222 = bcoboemnl4322;
                                boolean HFMOOd6dn19222222 = HFMOOd6dn18222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl49222222);
                                final bcOBOeMNL bcoboemnl50222222 = bcoboemnl22;
                                boolean HFMOOd6dn20222222 = HFMOOd6dn19222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl50222222);
                                final bcOBOeMNL bcoboemnl51222222 = bcoboemnl4622;
                                HFMOOd6dn9 = HFMOOd6dn20222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl51222222) | a9wpCYS4.ADIKda(hyAptSK13);
                                NypfFTf18 = a9wpCYS4.NypfFTf();
                                if (HFMOOd6dn9) {
                                }
                                z18 = booleanValue2;
                                obj18 = obj17;
                                NypfFTf18 = new OeH2scV0n() { // from class: YqkEjRBTS
                                    @Override // defpackage.OeH2scV0n
                                    public final Object f6rOkeW() {
                                        boolean z25 = booleanValue;
                                        uHflR uhflr4 = uhflr3222222;
                                        if (z25) {
                                            uhflr4.pCMOplmOO();
                                        } else if (z24222222) {
                                            uhflr4.ul9uLJUM(new SudRigEj(hyAptSK13, list9, bcoboemnl47222222, bcoboemnl48222222, bcoboemnl49222222, bcoboemnl50222222, bcoboemnl51222222));
                                        }
                                        return RHta768t.f6rOkeW;
                                    }
                                };
                                a9wpCYS4.IlzY9q(NypfFTf18);
                                OeH2scV0n oeH2scV0n10222222 = (OeH2scV0n) NypfFTf18;
                                dLG4I dlg4i14222222 = dlg4i3;
                                HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i14222222) | a9wpCYS4.ADIKda(hyAptSK13);
                                NypfFTf19 = a9wpCYS4.NypfFTf();
                                if (!HFMOOd6dn10) {
                                }
                                NypfFTf19 = new xfo6yg(dlg4i14222222, hyAptSK13, 3);
                                a9wpCYS4.IlzY9q(NypfFTf19);
                                OeH2scV0n oeH2scV0n11222222 = (OeH2scV0n) NypfFTf19;
                                dLG4I dlg4i15222222 = dlg4i4;
                                HFMOOd6dn11 = a9wpCYS4.HFMOOd6dn(dlg4i15222222) | a9wpCYS4.ADIKda(hyAptSK13);
                                NypfFTf20 = a9wpCYS4.NypfFTf();
                                if (!HFMOOd6dn11) {
                                }
                                NypfFTf20 = new xfo6yg(dlg4i15222222, hyAptSK13, 4);
                                a9wpCYS4.IlzY9q(NypfFTf20);
                                OeH2scV0n oeH2scV0n12222222 = (OeH2scV0n) NypfFTf20;
                                dLG4I dlg4i16222222 = dlg4i8;
                                HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(dlg4i16222222) | a9wpCYS4.ADIKda(hyAptSK13);
                                NypfFTf21 = a9wpCYS4.NypfFTf();
                                if (!HFMOOd6dn12) {
                                }
                                NypfFTf21 = new xfo6yg(dlg4i16222222, hyAptSK13, 5);
                                a9wpCYS4.IlzY9q(NypfFTf21);
                                EffectDef_vg0.ADIKda(str20222, z22222, i20, booleanValue, z18, oeH2scV0n10222222, oeH2scV0n11222222, oeH2scV0n12222222, (OeH2scV0n) NypfFTf21, oeH2scV0n8, oeH2scV0n7, null, xxxbs82, z23, z16, str19222, oeH2scV0n9, MgROj4h222, str17, a9wpCYS4, ((intValue << 6) & 7168) | ((intValue << 3) & 57344), intValue & 896, 2048);
                                return RHta768t.f6rOkeW;
                            }
                        }, a9wpCYS);
                        bcOBOeMNL bcoboemnl4722 = bcoboemnl22;
                        final DzgBfVgY dzgBfVgY622 = dzgBfVgY3;
                        PoseTrack_I5TUgJER ABtCvv222 = EffectDef_ahYTF0COw.ABtCvv(1898591174, new uWpAqM(hyAptSK7, list, dlg4i11, dlg4i, dlg4i5, dlg4i6, dlg4i7, dzgBfVgY622, bcoboemnl4322, dlg4i2, j, j2, hZG6iE92, gDlMcAC, bcoboemnl14, bcoboemnl4222, bcoboemnl4722, bcoboemnl4622), a9wpCYS);
                        if (uhflr2.whjgU()) {
                        }
                        i54hsdt5 = i54hsdt4;
                        i5TUgJER = ABtCvv;
                        a9wpCYS.rinpGNjq6(2076085536);
                        a9wpCYS.VqSO4Lt(false);
                        Timeline_UIHeku9.whjgU(oeH2scV0n4, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(-617112939, new GDlMcAC() { // from class: xBM3zQO
                            @Override // defpackage.GDlMcAC
                            public final Object whjgU(Object obj11, Object obj12, Object obj13) {
                                PoseTrack_jmuqr jmuqrVar = (PoseTrack_jmuqr) obj11;
                                PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj12;
                                int intValue = ((Integer) obj13).intValue();
                                jmuqrVar.getClass();
                                if ((intValue & 6) == 0) {
                                    intValue |= a9wpCYS4.HFMOOd6dn(jmuqrVar) ? 4 : 2;
                                }
                                if (a9wpCYS4.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                                    DzgBfVgY dzgBfVgY7 = DzgBfVgY.this;
                                    DataModel_yluye yluyeVar = new DataModel_yluye(str, dzgBfVgY7 != null ? dzgBfVgY7.getKey() : null);
                                    clnTCv2M clntcv2m2 = clntcv2m;
                                    NEY1uf nEY1uf = new NEY1uf(clntcv2m2.p08muzCW(), !list.isEmpty(), oeH2scV0n2);
                                    int i19 = i;
                                    EffectDef_rFNUJbAal.l844Z(jmuqrVar, dzgBfVgY7, j, j2, yluyeVar, null, null, oq9Xze3p.w1oFEcp8(nEY1uf, new NEY1uf(i19 > 0 ? i19 > 1 ? clntcv2m2.qXVWGl(i19) : clntcv2m2.b3DvlD2IU() : clntcv2m2.ybHySMqe(), i19 > 0, oeH2scV0n3)), a9wpCYS4, intValue & 14, 48);
                                } else {
                                    a9wpCYS4.VIhQS3();
                                }
                                return RHta768t.f6rOkeW;
                            }
                        }, a9wpCYS), null, i5TUgJER2, i54hsdt5, null, EffectDef_ahYTF0COw.ABtCvv(-165678736, new PoseTrack_m2bZynyP(list, uhflr2, hyAptSK1222, hZG6iE9, i5TUgJER, clntcv2m, oeH2scV0n, isrlw8zyg2, hyAptSK7, bcoboemnl4222, bcoboemnl4322, bcoboemnl4722, bcoboemnl4622, dlg4i3, dlg4i4, dlg4i8, dlg4i9, bcoboemnl4422, hZG6iE94, ABtCvv222), a9wpCYS), a9wpCYS, (i6 & 14) | 100666368 | ((i6 >> 18) & Token.DOT), Token.COLONCOLON);
                    }
                    z5 = Ads_z4;
                    if (hyAptSK4 != null) {
                    }
                    Boolean valueOf3222 = Boolean.valueOf(z5);
                    Boolean bool222 = (Boolean) bcoboemnl14.getValue();
                    bool222.getClass();
                    HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(nxY6Wnl2) | a9wpCYS2.ADIKda(hyAptSK4) | a9wpCYS2.pCMOplmOO(z5) | a9wpCYS2.HFMOOd6dn(bcoboemnl14);
                    NypfFTf5 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn4) {
                    }
                    hyAptSK7 = hyAptSK4;
                    NypfFTf5 = new ZAP5UFT(hyAptSK7, nxY6Wnl2, z5, bcoboemnl14, (Skjdi) null);
                    a9wpCYS2.IlzY9q(NypfFTf5);
                    EffectDef_wMIEmhTEE.nxY6Wnl(str12, valueOf3222, bool222, (HZG6iE9) NypfFTf5, a9wpCYS2);
                    HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(nxY6Wnl2);
                    NypfFTf6 = a9wpCYS2.NypfFTf();
                    if (!HFMOOd6dn5) {
                    }
                    NypfFTf6 = new vQg7V(nxY6Wnl2, 21);
                    a9wpCYS2.IlzY9q(NypfFTf6);
                    EffectDef_wMIEmhTEE.pCMOplmOO(RHta768t.f6rOkeW, (dLG4I) NypfFTf6, a9wpCYS2);
                    if (hyAptSK6 != null) {
                    }
                    HFMOOd6dn6 = a9wpCYS2.HFMOOd6dn(bcoboemnl12);
                    NypfFTf7 = a9wpCYS2.NypfFTf();
                    if (!HFMOOd6dn6) {
                    }
                    NypfFTf7 = new c6RPsOJ(bcoboemnl12, 11);
                    a9wpCYS2.IlzY9q(NypfFTf7);
                    i54hsdt2 = i54hsdt;
                    UgSSdblux2 = PoseTrack_O0iJc.UgSSdblux(i54hsdt2, z12, (OeH2scV0n) NypfFTf7, a9wpCYS2);
                    arrayList = new ArrayList(vughN.nRQYckxJL(list5, 10));
                    it4 = list5.iterator();
                    while (it4.hasNext()) {
                    }
                    if (i5 != 32) {
                    }
                    NypfFTf8 = a9wpCYS2.NypfFTf();
                    if (!Ads_z) {
                    }
                    NypfFTf8 = EffectDef_lpDEzQ097.Nz1TwXGk(BVWVeKmIb.veVFw0SX(arrayList));
                    a9wpCYS2.IlzY9q(NypfFTf8);
                    bcOBOeMNL bcoboemnl36222 = (bcOBOeMNL) NypfFTf8;
                    ADIKda4 = a9wpCYS2.ADIKda(arrayList) | a9wpCYS2.HFMOOd6dn(bcoboemnl36222) | a9wpCYS2.ADIKda(list5) | a9wpCYS2.HFMOOd6dn(bcoboemnl12) | a9wpCYS2.HFMOOd6dn(bcoboemnl15) | a9wpCYS2.HFMOOd6dn(bcoboemnl13) | a9wpCYS2.HFMOOd6dn(bcoboemnl18) | a9wpCYS2.HFMOOd6dn(bcoboemnl16) | a9wpCYS2.HFMOOd6dn(UgSSdblux2);
                    NypfFTf9 = a9wpCYS2.NypfFTf();
                    if (ADIKda4) {
                    }
                    i54hsdt3 = i54hsdt2;
                    bcOBOeMNL bcoboemnl37222 = bcoboemnl12;
                    uhflr = UgSSdblux2;
                    arrayList2 = arrayList;
                    bcOBOeMNL bcoboemnl38222 = bcoboemnl13;
                    List list8222 = list5;
                    bcOBOeMNL bcoboemnl39222 = bcoboemnl15;
                    bcOBOeMNL bcoboemnl40222 = bcoboemnl18;
                    bcOBOeMNL bcoboemnl41222 = bcoboemnl16;
                    a9wpCYS3 = a9wpCYS;
                    Object fEAMNPWgP222 = new FEAMNPWgP(arrayList2, uhflr, bcoboemnl36222, list8222, bcoboemnl37222, bcoboemnl39222, bcoboemnl38222, bcoboemnl40222, bcoboemnl41222, (Skjdi) null);
                    bcoboemnl19 = bcoboemnl37222;
                    bcoboemnl20 = bcoboemnl39222;
                    bcoboemnl21 = bcoboemnl38222;
                    bcoboemnl22 = bcoboemnl40222;
                    bcoboemnl23 = bcoboemnl41222;
                    a9wpCYS3.IlzY9q(fEAMNPWgP222);
                    NypfFTf9 = fEAMNPWgP222;
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS3, (HZG6iE9) NypfFTf9, arrayList2);
                    final ArrayList ezDzCv62222 = OxPs1.ezDzCv6(list);
                    uhflr2 = uhflr;
                    final bcOBOeMNL bcoboemnl42222 = bcoboemnl20;
                    final bcOBOeMNL bcoboemnl43222 = bcoboemnl21;
                    i54hsdt4 = i54hsdt3;
                    final bcOBOeMNL bcoboemnl44222 = bcoboemnl17;
                    HyAptSK hyAptSK12222 = hyAptSK6;
                    final bcOBOeMNL bcoboemnl45222 = bcoboemnl19;
                    final bcOBOeMNL bcoboemnl46222 = bcoboemnl23;
                    ABtCvv = EffectDef_ahYTF0COw.ABtCvv(2098807083, new YsV9M() { // from class: vhDi48Qjc
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:105:0x01be  */
                        /* JADX WARN: Removed duplicated region for block: B:106:0x0189  */
                        /* JADX WARN: Removed duplicated region for block: B:111:0x0147  */
                        /* JADX WARN: Removed duplicated region for block: B:37:0x0136  */
                        /* JADX WARN: Removed duplicated region for block: B:39:0x017d  */
                        /* JADX WARN: Removed duplicated region for block: B:42:0x01bb  */
                        /* JADX WARN: Removed duplicated region for block: B:48:0x01d6  */
                        /* JADX WARN: Removed duplicated region for block: B:51:0x0217  */
                        /* JADX WARN: Removed duplicated region for block: B:68:0x02c0 A[ADDED_TO_REGION] */
                        /* JADX WARN: Removed duplicated region for block: B:72:0x02e8 A[ADDED_TO_REGION] */
                        /* JADX WARN: Removed duplicated region for block: B:75:0x0306 A[ADDED_TO_REGION] */
                        /* JADX WARN: Removed duplicated region for block: B:78:0x0324 A[ADDED_TO_REGION] */
                        /* JADX WARN: Removed duplicated region for block: B:89:0x0246  */
                        /* JADX WARN: Removed duplicated region for block: B:90:0x01dd  */
                        @Override // defpackage.YsV9M
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object UgSSdblux(Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16) {
                            DataModel_yluye yluyeVar;
                            String str13;
                            FwjSc fwjSc;
                            int i19;
                            EffectDef_mkhcLAB vb7vwAyf;
                            String str14;
                            boolean z13;
                            String ul9uLJUM3;
                            Object obj17;
                            boolean z14;
                            boolean z15;
                            OeH2scV0n oeH2scV0n6;
                            OeH2scV0n oeH2scV0n7;
                            String str15;
                            OeH2scV0n oeH2scV0n8;
                            boolean z16;
                            clnTCv2M clntcv2m2;
                            String txjLFkfK;
                            boolean z17;
                            int i20;
                            OeH2scV0n oeH2scV0n9;
                            boolean HFMOOd6dn9;
                            Object NypfFTf18;
                            boolean z18;
                            Object obj18;
                            boolean HFMOOd6dn10;
                            Object NypfFTf19;
                            boolean HFMOOd6dn11;
                            Object NypfFTf20;
                            boolean HFMOOd6dn12;
                            Object NypfFTf21;
                            final HyAptSK hyAptSK13 = (HyAptSK) obj11;
                            final boolean booleanValue = ((Boolean) obj12).booleanValue();
                            xxxBs8 xxxbs82 = (xxxBs8) obj13;
                            boolean booleanValue2 = ((Boolean) obj14).booleanValue();
                            PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj15;
                            int intValue = ((Integer) obj16).intValue();
                            hyAptSK13.getClass();
                            xxxbs82.getClass();
                            final List list9 = list;
                            Iterator it10 = list9.iterator();
                            int DataModel_i21 = 0;
                            while (true) {
                                if (!it10.hasNext()) {
                                    DataModel_i21 = -1;
                                    break;
                                }
                                if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) it10.next()).f6rOkeW, hyAptSK13.f6rOkeW)) {
                                    break;
                                }
                                DataModel_i21++;
                            }
                            IVy471p iVy471p = (IVy471p) BVWVeKmIb.rhcemTaC(ezDzCv62222, DataModel_i21);
                            boolean z19 = iVy471p == IVy471p.QVd7WzeM;
                            boolean z20 = (((Collection) dlg4i.invoke(hyAptSK13)).isEmpty() && ((Collection) dlg4i5.invoke(hyAptSK13)).isEmpty() && ((Map) dlg4i6.invoke(hyAptSK13)).isEmpty() && ((Collection) dlg4i7.invoke(hyAptSK13)).isEmpty()) ? false : true;
                            String str16 = hyAptSK13.whjgU;
                            t1WXl4G t1wxl4g = t1WXl4G.whjgU;
                            boolean ezDzCv63 = t1wxl4g.ezDzCv6(str16);
                            boolean z21 = EffectDef_X5eGk7w.whjgU(str16) != null;
                            String str17 = null;
                            FwjSc l844Z2 = ezDzCv63 ? t1wxl4g.l844Z(str16) : null;
                            if (ezDzCv63) {
                                t1wxl4g.f6rOkeW.getClass();
                                yluyeVar = Timeline_EckHGY.UgSSdblux(str16);
                            } else {
                                yluyeVar = null;
                            }
                            if (!ezDzCv63) {
                                vb7vwAyf = new hVK2fdOz(false);
                            } else {
                                if (!z21) {
                                    String str18 = "";
                                    if (yluyeVar == null || (str13 = (String) yluyeVar.ADIKda) == null) {
                                        str13 = "";
                                    }
                                    if (yluyeVar == null || (str14 = (String) yluyeVar.AAWjF6fH) == null) {
                                        fwjSc = l844Z2;
                                        if (fwjSc != null) {
                                            str18 = fwjSc.f6rOkeW;
                                        }
                                    } else {
                                        str18 = str14;
                                        fwjSc = l844Z2;
                                    }
                                    i19 = 1;
                                    vb7vwAyf = (fwjSc != null ? fwjSc.pCMOplmOO : null) == ARK7g.ETXmI ? new Vb7vwAyf(str13, str18) : (fwjSc == null || fwjSc.QVd7WzeM) ? new xRXmKmH(str13, str18) : new FXRKSW(str13, fwjSc.whjgU);
                                    z13 = vb7vwAyf instanceof hVK2fdOz;
                                    ul9uLJUM3 = hyAptSK13.ul9uLJUM();
                                    boolean z22222 = !hyAptSK13.ezDzCv6;
                                    int i22 = (z20 || !z13) ? 0 : i19;
                                    obj17 = FIgRr.f6rOkeW;
                                    if (z13) {
                                        a9wpCYS4.rinpGNjq6(-569986318);
                                        a9wpCYS4.VqSO4Lt(false);
                                        z15 = false;
                                        z14 = z19;
                                        oeH2scV0n6 = null;
                                    } else {
                                        a9wpCYS4.rinpGNjq6(-569974568);
                                        dLG4I dlg4i12 = dlg4i9;
                                        boolean HFMOOd6dn13 = a9wpCYS4.HFMOOd6dn(dlg4i12) | a9wpCYS4.ADIKda(hyAptSK13);
                                        Object NypfFTf22 = a9wpCYS4.NypfFTf();
                                        if (HFMOOd6dn13 || NypfFTf22 == obj17) {
                                            z14 = z19;
                                            NypfFTf22 = new xfo6yg(dlg4i12, hyAptSK13, i19);
                                            a9wpCYS4.IlzY9q(NypfFTf22);
                                        } else {
                                            z14 = z19;
                                        }
                                        z15 = false;
                                        a9wpCYS4.VqSO4Lt(false);
                                        oeH2scV0n6 = (OeH2scV0n) NypfFTf22;
                                    }
                                    if (z13) {
                                        a9wpCYS4.rinpGNjq6(-569893070);
                                        a9wpCYS4.VqSO4Lt(z15);
                                        oeH2scV0n7 = null;
                                    } else {
                                        a9wpCYS4.rinpGNjq6(-569881165);
                                        Object obj19 = bcoboemnl44222;
                                        boolean HFMOOd6dn14 = a9wpCYS4.HFMOOd6dn(obj19) | a9wpCYS4.ADIKda(hyAptSK13);
                                        Object NypfFTf23 = a9wpCYS4.NypfFTf();
                                        if (HFMOOd6dn14 || NypfFTf23 == obj17) {
                                            NypfFTf23 = new Q4tmNhX(hyAptSK13, 18, obj19);
                                            a9wpCYS4.IlzY9q(NypfFTf23);
                                        }
                                        a9wpCYS4.VqSO4Lt(false);
                                        oeH2scV0n7 = (OeH2scV0n) NypfFTf23;
                                    }
                                    int i23222 = i22;
                                    boolean z23 = iVy471p != IVy471p.AAWjF6fH;
                                    if (z14 && z13) {
                                        str15 = ul9uLJUM3;
                                        oeH2scV0n8 = oeH2scV0n6;
                                        z16 = false;
                                    } else {
                                        str15 = ul9uLJUM3;
                                        oeH2scV0n8 = oeH2scV0n6;
                                        z16 = true;
                                    }
                                    clntcv2m2 = clntcv2m;
                                    if (z14) {
                                        clntcv2m2.getClass();
                                        if (z13) {
                                            txjLFkfK = null;
                                        } else if (vb7vwAyf instanceof xRXmKmH) {
                                            xRXmKmH xrxmkmh = (xRXmKmH) vb7vwAyf;
                                            txjLFkfK = clntcv2m2.mmKyTe(xrxmkmh.v1apS, xrxmkmh.LjzdkTaiR);
                                        } else if (vb7vwAyf instanceof Vb7vwAyf) {
                                            Vb7vwAyf vb7vwAyf2 = (Vb7vwAyf) vb7vwAyf;
                                            txjLFkfK = clntcv2m2.IxbZx(vb7vwAyf2.v1apS, vb7vwAyf2.LjzdkTaiR);
                                        } else {
                                            if (!(vb7vwAyf instanceof FXRKSW)) {
                                                Analytics_hLre3N.ADIKda();
                                                return null;
                                            }
                                            FXRKSW fxrksw = (FXRKSW) vb7vwAyf;
                                            txjLFkfK = clntcv2m2.txjLFkfK(fxrksw.v1apS, fxrksw.LjzdkTaiR);
                                        }
                                    } else {
                                        txjLFkfK = clntcv2m2.f96LEpA();
                                    }
                                    String str19222 = txjLFkfK;
                                    if (z14) {
                                        z17 = false;
                                        a9wpCYS4.rinpGNjq6(-569439726);
                                        a9wpCYS4.VqSO4Lt(false);
                                        i20 = i23222;
                                        oeH2scV0n9 = null;
                                    } else {
                                        a9wpCYS4.rinpGNjq6(-569478506);
                                        dLG4I dlg4i13 = dlg4i11;
                                        boolean HFMOOd6dn15 = a9wpCYS4.HFMOOd6dn(dlg4i13) | a9wpCYS4.ADIKda(hyAptSK13);
                                        Object NypfFTf24 = a9wpCYS4.NypfFTf();
                                        if (HFMOOd6dn15 || NypfFTf24 == obj17) {
                                            NypfFTf24 = new xfo6yg(dlg4i13, hyAptSK13, 2);
                                            a9wpCYS4.IlzY9q(NypfFTf24);
                                        }
                                        z17 = false;
                                        a9wpCYS4.VqSO4Lt(false);
                                        i20 = i23222;
                                        oeH2scV0n9 = (OeH2scV0n) NypfFTf24;
                                    }
                                    String str20222 = str15;
                                    String MgROj4h222 = clntcv2m2.MgROj4h();
                                    if (z13 && ((hVK2fdOz) vb7vwAyf).v1apS) {
                                        str17 = clntcv2m2.r8XD9sx();
                                    }
                                    if ((((intValue & Token.DOT) ^ 48) > 32 && a9wpCYS4.pCMOplmOO(booleanValue)) || (intValue & 48) == 32) {
                                        z17 = true;
                                    }
                                    final uHflR uhflr3222222 = uhflr2;
                                    boolean HFMOOd6dn16222222 = a9wpCYS4.HFMOOd6dn(uhflr3222222) | z17 | a9wpCYS4.pCMOplmOO(z20) | a9wpCYS4.ADIKda(list9);
                                    final boolean z24222222 = z20;
                                    final bcOBOeMNL bcoboemnl47222222 = bcoboemnl45222;
                                    boolean HFMOOd6dn17222222 = HFMOOd6dn16222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl47222222);
                                    final bcOBOeMNL bcoboemnl48222222 = bcoboemnl42222;
                                    boolean HFMOOd6dn18222222 = HFMOOd6dn17222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl48222222);
                                    final bcOBOeMNL bcoboemnl49222222 = bcoboemnl43222;
                                    boolean HFMOOd6dn19222222 = HFMOOd6dn18222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl49222222);
                                    final bcOBOeMNL bcoboemnl50222222 = bcoboemnl22;
                                    boolean HFMOOd6dn20222222 = HFMOOd6dn19222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl50222222);
                                    final bcOBOeMNL bcoboemnl51222222 = bcoboemnl46222;
                                    HFMOOd6dn9 = HFMOOd6dn20222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl51222222) | a9wpCYS4.ADIKda(hyAptSK13);
                                    NypfFTf18 = a9wpCYS4.NypfFTf();
                                    if (!HFMOOd6dn9 || NypfFTf18 == obj17) {
                                        z18 = booleanValue2;
                                        obj18 = obj17;
                                        NypfFTf18 = new OeH2scV0n() { // from class: YqkEjRBTS
                                            @Override // defpackage.OeH2scV0n
                                            public final Object f6rOkeW() {
                                                boolean z25 = booleanValue;
                                                uHflR uhflr4 = uhflr3222222;
                                                if (z25) {
                                                    uhflr4.pCMOplmOO();
                                                } else if (z24222222) {
                                                    uhflr4.ul9uLJUM(new SudRigEj(hyAptSK13, list9, bcoboemnl47222222, bcoboemnl48222222, bcoboemnl49222222, bcoboemnl50222222, bcoboemnl51222222));
                                                }
                                                return RHta768t.f6rOkeW;
                                            }
                                        };
                                        a9wpCYS4.IlzY9q(NypfFTf18);
                                    } else {
                                        z18 = booleanValue2;
                                        obj18 = obj17;
                                    }
                                    OeH2scV0n oeH2scV0n10222222 = (OeH2scV0n) NypfFTf18;
                                    dLG4I dlg4i14222222 = dlg4i3;
                                    HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i14222222) | a9wpCYS4.ADIKda(hyAptSK13);
                                    NypfFTf19 = a9wpCYS4.NypfFTf();
                                    if (!HFMOOd6dn10 || NypfFTf19 == obj18) {
                                        NypfFTf19 = new xfo6yg(dlg4i14222222, hyAptSK13, 3);
                                        a9wpCYS4.IlzY9q(NypfFTf19);
                                    }
                                    OeH2scV0n oeH2scV0n11222222 = (OeH2scV0n) NypfFTf19;
                                    dLG4I dlg4i15222222 = dlg4i4;
                                    HFMOOd6dn11 = a9wpCYS4.HFMOOd6dn(dlg4i15222222) | a9wpCYS4.ADIKda(hyAptSK13);
                                    NypfFTf20 = a9wpCYS4.NypfFTf();
                                    if (!HFMOOd6dn11 || NypfFTf20 == obj18) {
                                        NypfFTf20 = new xfo6yg(dlg4i15222222, hyAptSK13, 4);
                                        a9wpCYS4.IlzY9q(NypfFTf20);
                                    }
                                    OeH2scV0n oeH2scV0n12222222 = (OeH2scV0n) NypfFTf20;
                                    dLG4I dlg4i16222222 = dlg4i8;
                                    HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(dlg4i16222222) | a9wpCYS4.ADIKda(hyAptSK13);
                                    NypfFTf21 = a9wpCYS4.NypfFTf();
                                    if (!HFMOOd6dn12 || NypfFTf21 == obj18) {
                                        NypfFTf21 = new xfo6yg(dlg4i16222222, hyAptSK13, 5);
                                        a9wpCYS4.IlzY9q(NypfFTf21);
                                    }
                                    EffectDef_vg0.ADIKda(str20222, z22222, i20, booleanValue, z18, oeH2scV0n10222222, oeH2scV0n11222222, oeH2scV0n12222222, (OeH2scV0n) NypfFTf21, oeH2scV0n8, oeH2scV0n7, null, xxxbs82, z23, z16, str19222, oeH2scV0n9, MgROj4h222, str17, a9wpCYS4, ((intValue << 6) & 7168) | ((intValue << 3) & 57344), intValue & 896, 2048);
                                    return RHta768t.f6rOkeW;
                                }
                                vb7vwAyf = new hVK2fdOz(true);
                            }
                            i19 = 1;
                            z13 = vb7vwAyf instanceof hVK2fdOz;
                            ul9uLJUM3 = hyAptSK13.ul9uLJUM();
                            boolean z222222 = !hyAptSK13.ezDzCv6;
                            if (z20) {
                            }
                            obj17 = FIgRr.f6rOkeW;
                            if (z13) {
                            }
                            if (z13) {
                            }
                            int i232222 = i22;
                            if (iVy471p != IVy471p.AAWjF6fH) {
                            }
                            if (z14) {
                            }
                            str15 = ul9uLJUM3;
                            oeH2scV0n8 = oeH2scV0n6;
                            z16 = true;
                            clntcv2m2 = clntcv2m;
                            if (z14) {
                            }
                            String str192222 = txjLFkfK;
                            if (z14) {
                            }
                            String str202222 = str15;
                            String MgROj4h2222 = clntcv2m2.MgROj4h();
                            if (z13) {
                                str17 = clntcv2m2.r8XD9sx();
                            }
                            if (((intValue & Token.DOT) ^ 48) > 32) {
                                z17 = true;
                                final uHflR uhflr32222222 = uhflr2;
                                boolean HFMOOd6dn162222222 = a9wpCYS4.HFMOOd6dn(uhflr32222222) | z17 | a9wpCYS4.pCMOplmOO(z20) | a9wpCYS4.ADIKda(list9);
                                final boolean z242222222 = z20;
                                final bcOBOeMNL bcoboemnl472222222 = bcoboemnl45222;
                                boolean HFMOOd6dn172222222 = HFMOOd6dn162222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl472222222);
                                final bcOBOeMNL bcoboemnl482222222 = bcoboemnl42222;
                                boolean HFMOOd6dn182222222 = HFMOOd6dn172222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl482222222);
                                final bcOBOeMNL bcoboemnl492222222 = bcoboemnl43222;
                                boolean HFMOOd6dn192222222 = HFMOOd6dn182222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl492222222);
                                final bcOBOeMNL bcoboemnl502222222 = bcoboemnl22;
                                boolean HFMOOd6dn202222222 = HFMOOd6dn192222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl502222222);
                                final bcOBOeMNL bcoboemnl512222222 = bcoboemnl46222;
                                HFMOOd6dn9 = HFMOOd6dn202222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl512222222) | a9wpCYS4.ADIKda(hyAptSK13);
                                NypfFTf18 = a9wpCYS4.NypfFTf();
                                if (HFMOOd6dn9) {
                                }
                                z18 = booleanValue2;
                                obj18 = obj17;
                                NypfFTf18 = new OeH2scV0n() { // from class: YqkEjRBTS
                                    @Override // defpackage.OeH2scV0n
                                    public final Object f6rOkeW() {
                                        boolean z25 = booleanValue;
                                        uHflR uhflr4 = uhflr32222222;
                                        if (z25) {
                                            uhflr4.pCMOplmOO();
                                        } else if (z242222222) {
                                            uhflr4.ul9uLJUM(new SudRigEj(hyAptSK13, list9, bcoboemnl472222222, bcoboemnl482222222, bcoboemnl492222222, bcoboemnl502222222, bcoboemnl512222222));
                                        }
                                        return RHta768t.f6rOkeW;
                                    }
                                };
                                a9wpCYS4.IlzY9q(NypfFTf18);
                                OeH2scV0n oeH2scV0n102222222 = (OeH2scV0n) NypfFTf18;
                                dLG4I dlg4i142222222 = dlg4i3;
                                HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i142222222) | a9wpCYS4.ADIKda(hyAptSK13);
                                NypfFTf19 = a9wpCYS4.NypfFTf();
                                if (!HFMOOd6dn10) {
                                }
                                NypfFTf19 = new xfo6yg(dlg4i142222222, hyAptSK13, 3);
                                a9wpCYS4.IlzY9q(NypfFTf19);
                                OeH2scV0n oeH2scV0n112222222 = (OeH2scV0n) NypfFTf19;
                                dLG4I dlg4i152222222 = dlg4i4;
                                HFMOOd6dn11 = a9wpCYS4.HFMOOd6dn(dlg4i152222222) | a9wpCYS4.ADIKda(hyAptSK13);
                                NypfFTf20 = a9wpCYS4.NypfFTf();
                                if (!HFMOOd6dn11) {
                                }
                                NypfFTf20 = new xfo6yg(dlg4i152222222, hyAptSK13, 4);
                                a9wpCYS4.IlzY9q(NypfFTf20);
                                OeH2scV0n oeH2scV0n122222222 = (OeH2scV0n) NypfFTf20;
                                dLG4I dlg4i162222222 = dlg4i8;
                                HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(dlg4i162222222) | a9wpCYS4.ADIKda(hyAptSK13);
                                NypfFTf21 = a9wpCYS4.NypfFTf();
                                if (!HFMOOd6dn12) {
                                }
                                NypfFTf21 = new xfo6yg(dlg4i162222222, hyAptSK13, 5);
                                a9wpCYS4.IlzY9q(NypfFTf21);
                                EffectDef_vg0.ADIKda(str202222, z222222, i20, booleanValue, z18, oeH2scV0n102222222, oeH2scV0n112222222, oeH2scV0n122222222, (OeH2scV0n) NypfFTf21, oeH2scV0n8, oeH2scV0n7, null, xxxbs82, z23, z16, str192222, oeH2scV0n9, MgROj4h2222, str17, a9wpCYS4, ((intValue << 6) & 7168) | ((intValue << 3) & 57344), intValue & 896, 2048);
                                return RHta768t.f6rOkeW;
                            }
                            z17 = true;
                            final uHflR uhflr322222222 = uhflr2;
                            boolean HFMOOd6dn1622222222 = a9wpCYS4.HFMOOd6dn(uhflr322222222) | z17 | a9wpCYS4.pCMOplmOO(z20) | a9wpCYS4.ADIKda(list9);
                            final boolean z2422222222 = z20;
                            final bcOBOeMNL bcoboemnl4722222222 = bcoboemnl45222;
                            boolean HFMOOd6dn1722222222 = HFMOOd6dn1622222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl4722222222);
                            final bcOBOeMNL bcoboemnl4822222222 = bcoboemnl42222;
                            boolean HFMOOd6dn1822222222 = HFMOOd6dn1722222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl4822222222);
                            final bcOBOeMNL bcoboemnl4922222222 = bcoboemnl43222;
                            boolean HFMOOd6dn1922222222 = HFMOOd6dn1822222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl4922222222);
                            final bcOBOeMNL bcoboemnl5022222222 = bcoboemnl22;
                            boolean HFMOOd6dn2022222222 = HFMOOd6dn1922222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl5022222222);
                            final bcOBOeMNL bcoboemnl5122222222 = bcoboemnl46222;
                            HFMOOd6dn9 = HFMOOd6dn2022222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl5122222222) | a9wpCYS4.ADIKda(hyAptSK13);
                            NypfFTf18 = a9wpCYS4.NypfFTf();
                            if (HFMOOd6dn9) {
                            }
                            z18 = booleanValue2;
                            obj18 = obj17;
                            NypfFTf18 = new OeH2scV0n() { // from class: YqkEjRBTS
                                @Override // defpackage.OeH2scV0n
                                public final Object f6rOkeW() {
                                    boolean z25 = booleanValue;
                                    uHflR uhflr4 = uhflr322222222;
                                    if (z25) {
                                        uhflr4.pCMOplmOO();
                                    } else if (z2422222222) {
                                        uhflr4.ul9uLJUM(new SudRigEj(hyAptSK13, list9, bcoboemnl4722222222, bcoboemnl4822222222, bcoboemnl4922222222, bcoboemnl5022222222, bcoboemnl5122222222));
                                    }
                                    return RHta768t.f6rOkeW;
                                }
                            };
                            a9wpCYS4.IlzY9q(NypfFTf18);
                            OeH2scV0n oeH2scV0n1022222222 = (OeH2scV0n) NypfFTf18;
                            dLG4I dlg4i1422222222 = dlg4i3;
                            HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i1422222222) | a9wpCYS4.ADIKda(hyAptSK13);
                            NypfFTf19 = a9wpCYS4.NypfFTf();
                            if (!HFMOOd6dn10) {
                            }
                            NypfFTf19 = new xfo6yg(dlg4i1422222222, hyAptSK13, 3);
                            a9wpCYS4.IlzY9q(NypfFTf19);
                            OeH2scV0n oeH2scV0n1122222222 = (OeH2scV0n) NypfFTf19;
                            dLG4I dlg4i1522222222 = dlg4i4;
                            HFMOOd6dn11 = a9wpCYS4.HFMOOd6dn(dlg4i1522222222) | a9wpCYS4.ADIKda(hyAptSK13);
                            NypfFTf20 = a9wpCYS4.NypfFTf();
                            if (!HFMOOd6dn11) {
                            }
                            NypfFTf20 = new xfo6yg(dlg4i1522222222, hyAptSK13, 4);
                            a9wpCYS4.IlzY9q(NypfFTf20);
                            OeH2scV0n oeH2scV0n1222222222 = (OeH2scV0n) NypfFTf20;
                            dLG4I dlg4i1622222222 = dlg4i8;
                            HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(dlg4i1622222222) | a9wpCYS4.ADIKda(hyAptSK13);
                            NypfFTf21 = a9wpCYS4.NypfFTf();
                            if (!HFMOOd6dn12) {
                            }
                            NypfFTf21 = new xfo6yg(dlg4i1622222222, hyAptSK13, 5);
                            a9wpCYS4.IlzY9q(NypfFTf21);
                            EffectDef_vg0.ADIKda(str202222, z222222, i20, booleanValue, z18, oeH2scV0n1022222222, oeH2scV0n1122222222, oeH2scV0n1222222222, (OeH2scV0n) NypfFTf21, oeH2scV0n8, oeH2scV0n7, null, xxxbs82, z23, z16, str192222, oeH2scV0n9, MgROj4h2222, str17, a9wpCYS4, ((intValue << 6) & 7168) | ((intValue << 3) & 57344), intValue & 896, 2048);
                            return RHta768t.f6rOkeW;
                        }
                    }, a9wpCYS);
                    bcOBOeMNL bcoboemnl47222 = bcoboemnl22;
                    final DzgBfVgY dzgBfVgY6222 = dzgBfVgY3;
                    PoseTrack_I5TUgJER ABtCvv2222 = EffectDef_ahYTF0COw.ABtCvv(1898591174, new uWpAqM(hyAptSK7, list, dlg4i11, dlg4i, dlg4i5, dlg4i6, dlg4i7, dzgBfVgY6222, bcoboemnl43222, dlg4i2, j, j2, hZG6iE92, gDlMcAC, bcoboemnl14, bcoboemnl42222, bcoboemnl47222, bcoboemnl46222), a9wpCYS);
                    if (uhflr2.whjgU()) {
                    }
                    i54hsdt5 = i54hsdt4;
                    i5TUgJER = ABtCvv;
                    a9wpCYS.rinpGNjq6(2076085536);
                    a9wpCYS.VqSO4Lt(false);
                    Timeline_UIHeku9.whjgU(oeH2scV0n4, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(-617112939, new GDlMcAC() { // from class: xBM3zQO
                        @Override // defpackage.GDlMcAC
                        public final Object whjgU(Object obj11, Object obj12, Object obj13) {
                            PoseTrack_jmuqr jmuqrVar = (PoseTrack_jmuqr) obj11;
                            PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj12;
                            int intValue = ((Integer) obj13).intValue();
                            jmuqrVar.getClass();
                            if ((intValue & 6) == 0) {
                                intValue |= a9wpCYS4.HFMOOd6dn(jmuqrVar) ? 4 : 2;
                            }
                            if (a9wpCYS4.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                                DzgBfVgY dzgBfVgY7 = DzgBfVgY.this;
                                DataModel_yluye yluyeVar = new DataModel_yluye(str, dzgBfVgY7 != null ? dzgBfVgY7.getKey() : null);
                                clnTCv2M clntcv2m2 = clntcv2m;
                                NEY1uf nEY1uf = new NEY1uf(clntcv2m2.p08muzCW(), !list.isEmpty(), oeH2scV0n2);
                                int i19 = i;
                                EffectDef_rFNUJbAal.l844Z(jmuqrVar, dzgBfVgY7, j, j2, yluyeVar, null, null, oq9Xze3p.w1oFEcp8(nEY1uf, new NEY1uf(i19 > 0 ? i19 > 1 ? clntcv2m2.qXVWGl(i19) : clntcv2m2.b3DvlD2IU() : clntcv2m2.ybHySMqe(), i19 > 0, oeH2scV0n3)), a9wpCYS4, intValue & 14, 48);
                            } else {
                                a9wpCYS4.VIhQS3();
                            }
                            return RHta768t.f6rOkeW;
                        }
                    }, a9wpCYS), null, i5TUgJER2, i54hsdt5, null, EffectDef_ahYTF0COw.ABtCvv(-165678736, new PoseTrack_m2bZynyP(list, uhflr2, hyAptSK12222, hZG6iE9, i5TUgJER, clntcv2m, oeH2scV0n, isrlw8zyg2, hyAptSK7, bcoboemnl42222, bcoboemnl43222, bcoboemnl47222, bcoboemnl46222, dlg4i3, dlg4i4, dlg4i8, dlg4i9, bcoboemnl44222, hZG6iE94, ABtCvv2222), a9wpCYS), a9wpCYS, (i6 & 14) | 100666368 | ((i6 >> 18) & Token.DOT), Token.COLONCOLON);
                }
            } else {
                isrlw8zyg = isrlw8zyg3;
            }
            bcoboemnl = bcoboemnl24;
            isrlw8zyg2 = isrlw8zyg;
            if (!isrlw8zyg2.isEmpty()) {
            }
            it = UhKhm3qDn.iterator();
            while (true) {
                if (!it.hasNext()) {
                }
            }
            HyAptSK hyAptSK92 = (HyAptSK) obj3;
            if (hyAptSK92 != null) {
            }
            if (hyAptSK10 == null) {
            }
            if (list2 == null) {
            }
            it2 = list2.iterator();
            while (true) {
                if (it2.hasNext()) {
                }
                list2 = list3;
            }
            dzgBfVgY2 = (DzgBfVgY) obj4;
            if (dzgBfVgY2 == null) {
            }
            DzgBfVgY dzgBfVgY52 = dzgBfVgY2;
            if (dzgBfVgY != null) {
            }
            dzgBfVgY3 = dzgBfVgY52;
            if (hyAptSK8 != null) {
            }
            valueOf = Integer.valueOf(((Number) bcoboemnl28.getValue()).intValue());
            ADIKda2 = ((i7 & 7168) == 2048) | a9wpCYS.ADIKda(hyAptSK10) | a9wpCYS.ADIKda(dzgBfVgY52);
            NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda2) {
            }
            obj5 = obj8;
            str3 = str2;
            num = valueOf;
            i54hsdt = QVd7WzeM2;
            hyAptSK = hyAptSK8;
            bcoboemnl2 = bcoboemnl;
            bcoboemnl3 = bcoboemnl26;
            bcoboemnl4 = bcoboemnl27;
            bcoboemnl5 = bcoboemnl28;
            Ads_z = true;
            Object jmGljJ22 = new JmGljJ(hyAptSK10, dzgBfVgY, dzgBfVgY52, dlg4i2, null, 6);
            hyAptSK2 = hyAptSK10;
            a9wpCYS.IlzY9q(jmGljJ22);
            NypfFTf = jmGljJ22;
            EffectDef_wMIEmhTEE.nxY6Wnl(str, str3, num, (HZG6iE9) NypfFTf, a9wpCYS);
            if (!UhKhm3qDn.isEmpty()) {
            }
            z2 = false;
            if (hyAptSK != null) {
            }
            Boolean valueOf222 = Boolean.valueOf(z2);
            ADIKda3 = a9wpCYS.ADIKda(hyAptSK) | a9wpCYS.pCMOplmOO(z2) | a9wpCYS.HFMOOd6dn(bcoboemnl3) | a9wpCYS.HFMOOd6dn(bcoboemnl25) | a9wpCYS.HFMOOd6dn(bcoboemnl4) | a9wpCYS.HFMOOd6dn(bcoboemnl5);
            NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda3) {
            }
            bcOBOeMNL bcoboemnl2922 = bcoboemnl5;
            bcOBOeMNL bcoboemnl3022 = bcoboemnl3;
            HyAptSK hyAptSK1122 = hyAptSK;
            NypfFTf2 = new NHk3DNyZ3(hyAptSK1122, z2, bcoboemnl3022, bcoboemnl25, bcoboemnl4, bcoboemnl2922, (Skjdi) null);
            hyAptSK3 = hyAptSK1122;
            bcoboemnl6 = bcoboemnl3022;
            bcoboemnl7 = bcoboemnl2922;
            a9wpCYS.IlzY9q(NypfFTf2);
            EffectDef_wMIEmhTEE.DeqBrqJkz(str9, valueOf222, (HZG6iE9) NypfFTf2, a9wpCYS);
            if (hyAptSK3 != null) {
            }
            bcoboemnl8 = bcoboemnl2;
            HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(bcoboemnl8) | a9wpCYS.HFMOOd6dn(str4) | a9wpCYS.ADIKda(list4) | a9wpCYS.HFMOOd6dn(bcoboemnl6) | a9wpCYS.HFMOOd6dn(bcoboemnl25) | a9wpCYS.HFMOOd6dn(bcoboemnl4) | a9wpCYS.HFMOOd6dn(bcoboemnl7);
            Object NypfFTf1522 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2) {
            }
            Object obj922 = obj5;
            str5 = str4;
            List list622 = list4;
            bcOBOeMNL bcoboemnl3122 = bcoboemnl4;
            obj6 = obj922;
            bcoboemnl9 = bcoboemnl6;
            i4 = i12;
            i5 = i13;
            hyAptSK4 = hyAptSK2;
            qf5xmecVar = new qf5xmec(str5, bcoboemnl8, list622, bcoboemnl9, bcoboemnl25, bcoboemnl3122, bcoboemnl7, (Skjdi) null);
            list5 = list622;
            bcoboemnl10 = bcoboemnl3122;
            bcoboemnl11 = bcoboemnl7;
            bcoboemnl12 = bcoboemnl8;
            bcoboemnl13 = bcoboemnl25;
            a9wpCYS.IlzY9q(qf5xmecVar);
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) qf5xmecVar, str5);
            HFMOOd6dn3 = a9wpCYS.HFMOOd6dn((String) bcoboemnl12.getValue()) | (i5 == 32 ? Ads_z : false);
            NypfFTf3 = a9wpCYS.NypfFTf();
            if (!HFMOOd6dn3) {
            }
            NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.TRUE);
            a9wpCYS.IlzY9q(NypfFTf3);
            bcOBOeMNL bcoboemnl3222 = (bcOBOeMNL) NypfFTf3;
            if (i5 == 32) {
            }
            NypfFTf4 = a9wpCYS.NypfFTf();
            if (!z3) {
            }
            NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
            a9wpCYS.IlzY9q(NypfFTf4);
            bcOBOeMNL bcoboemnl3322 = (bcOBOeMNL) NypfFTf4;
            it3 = list5.iterator();
            while (true) {
                if (it3.hasNext()) {
                }
            }
            hyAptSK5 = (HyAptSK) obj7;
            if (hyAptSK5 == null) {
            }
            bcOBOeMNL nxY6Wnl22 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i10, a9wpCYS2);
            if (hyAptSK4 != null) {
            }
            z5 = Ads_z4;
            if (hyAptSK4 != null) {
            }
            Boolean valueOf32222 = Boolean.valueOf(z5);
            Boolean bool2222 = (Boolean) bcoboemnl14.getValue();
            bool2222.getClass();
            HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(nxY6Wnl22) | a9wpCYS2.ADIKda(hyAptSK4) | a9wpCYS2.pCMOplmOO(z5) | a9wpCYS2.HFMOOd6dn(bcoboemnl14);
            NypfFTf5 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn4) {
            }
            hyAptSK7 = hyAptSK4;
            NypfFTf5 = new ZAP5UFT(hyAptSK7, nxY6Wnl22, z5, bcoboemnl14, (Skjdi) null);
            a9wpCYS2.IlzY9q(NypfFTf5);
            EffectDef_wMIEmhTEE.nxY6Wnl(str12, valueOf32222, bool2222, (HZG6iE9) NypfFTf5, a9wpCYS2);
            HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(nxY6Wnl22);
            NypfFTf6 = a9wpCYS2.NypfFTf();
            if (!HFMOOd6dn5) {
            }
            NypfFTf6 = new vQg7V(nxY6Wnl22, 21);
            a9wpCYS2.IlzY9q(NypfFTf6);
            EffectDef_wMIEmhTEE.pCMOplmOO(RHta768t.f6rOkeW, (dLG4I) NypfFTf6, a9wpCYS2);
            if (hyAptSK6 != null) {
            }
            HFMOOd6dn6 = a9wpCYS2.HFMOOd6dn(bcoboemnl12);
            NypfFTf7 = a9wpCYS2.NypfFTf();
            if (!HFMOOd6dn6) {
            }
            NypfFTf7 = new c6RPsOJ(bcoboemnl12, 11);
            a9wpCYS2.IlzY9q(NypfFTf7);
            i54hsdt2 = i54hsdt;
            UgSSdblux2 = PoseTrack_O0iJc.UgSSdblux(i54hsdt2, z12, (OeH2scV0n) NypfFTf7, a9wpCYS2);
            arrayList = new ArrayList(vughN.nRQYckxJL(list5, 10));
            it4 = list5.iterator();
            while (it4.hasNext()) {
            }
            if (i5 != 32) {
            }
            NypfFTf8 = a9wpCYS2.NypfFTf();
            if (!Ads_z) {
            }
            NypfFTf8 = EffectDef_lpDEzQ097.Nz1TwXGk(BVWVeKmIb.veVFw0SX(arrayList));
            a9wpCYS2.IlzY9q(NypfFTf8);
            bcOBOeMNL bcoboemnl362222 = (bcOBOeMNL) NypfFTf8;
            ADIKda4 = a9wpCYS2.ADIKda(arrayList) | a9wpCYS2.HFMOOd6dn(bcoboemnl362222) | a9wpCYS2.ADIKda(list5) | a9wpCYS2.HFMOOd6dn(bcoboemnl12) | a9wpCYS2.HFMOOd6dn(bcoboemnl15) | a9wpCYS2.HFMOOd6dn(bcoboemnl13) | a9wpCYS2.HFMOOd6dn(bcoboemnl18) | a9wpCYS2.HFMOOd6dn(bcoboemnl16) | a9wpCYS2.HFMOOd6dn(UgSSdblux2);
            NypfFTf9 = a9wpCYS2.NypfFTf();
            if (ADIKda4) {
            }
            i54hsdt3 = i54hsdt2;
            bcOBOeMNL bcoboemnl372222 = bcoboemnl12;
            uhflr = UgSSdblux2;
            arrayList2 = arrayList;
            bcOBOeMNL bcoboemnl382222 = bcoboemnl13;
            List list82222 = list5;
            bcOBOeMNL bcoboemnl392222 = bcoboemnl15;
            bcOBOeMNL bcoboemnl402222 = bcoboemnl18;
            bcOBOeMNL bcoboemnl412222 = bcoboemnl16;
            a9wpCYS3 = a9wpCYS;
            Object fEAMNPWgP2222 = new FEAMNPWgP(arrayList2, uhflr, bcoboemnl362222, list82222, bcoboemnl372222, bcoboemnl392222, bcoboemnl382222, bcoboemnl402222, bcoboemnl412222, (Skjdi) null);
            bcoboemnl19 = bcoboemnl372222;
            bcoboemnl20 = bcoboemnl392222;
            bcoboemnl21 = bcoboemnl382222;
            bcoboemnl22 = bcoboemnl402222;
            bcoboemnl23 = bcoboemnl412222;
            a9wpCYS3.IlzY9q(fEAMNPWgP2222);
            NypfFTf9 = fEAMNPWgP2222;
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS3, (HZG6iE9) NypfFTf9, arrayList2);
            final ArrayList ezDzCv622222 = OxPs1.ezDzCv6(list);
            uhflr2 = uhflr;
            final bcOBOeMNL bcoboemnl422222 = bcoboemnl20;
            final bcOBOeMNL bcoboemnl432222 = bcoboemnl21;
            i54hsdt4 = i54hsdt3;
            final bcOBOeMNL bcoboemnl442222 = bcoboemnl17;
            HyAptSK hyAptSK122222 = hyAptSK6;
            final bcOBOeMNL bcoboemnl452222 = bcoboemnl19;
            final bcOBOeMNL bcoboemnl462222 = bcoboemnl23;
            ABtCvv = EffectDef_ahYTF0COw.ABtCvv(2098807083, new YsV9M() { // from class: vhDi48Qjc
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:105:0x01be  */
                /* JADX WARN: Removed duplicated region for block: B:106:0x0189  */
                /* JADX WARN: Removed duplicated region for block: B:111:0x0147  */
                /* JADX WARN: Removed duplicated region for block: B:37:0x0136  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x017d  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x01bb  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x01d6  */
                /* JADX WARN: Removed duplicated region for block: B:51:0x0217  */
                /* JADX WARN: Removed duplicated region for block: B:68:0x02c0 A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:72:0x02e8 A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:75:0x0306 A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:78:0x0324 A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:89:0x0246  */
                /* JADX WARN: Removed duplicated region for block: B:90:0x01dd  */
                @Override // defpackage.YsV9M
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object UgSSdblux(Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16) {
                    DataModel_yluye yluyeVar;
                    String str13;
                    FwjSc fwjSc;
                    int i19;
                    EffectDef_mkhcLAB vb7vwAyf;
                    String str14;
                    boolean z13;
                    String ul9uLJUM3;
                    Object obj17;
                    boolean z14;
                    boolean z15;
                    OeH2scV0n oeH2scV0n6;
                    OeH2scV0n oeH2scV0n7;
                    String str15;
                    OeH2scV0n oeH2scV0n8;
                    boolean z16;
                    clnTCv2M clntcv2m2;
                    String txjLFkfK;
                    boolean z17;
                    int i20;
                    OeH2scV0n oeH2scV0n9;
                    boolean HFMOOd6dn9;
                    Object NypfFTf18;
                    boolean z18;
                    Object obj18;
                    boolean HFMOOd6dn10;
                    Object NypfFTf19;
                    boolean HFMOOd6dn11;
                    Object NypfFTf20;
                    boolean HFMOOd6dn12;
                    Object NypfFTf21;
                    final HyAptSK hyAptSK13 = (HyAptSK) obj11;
                    final boolean booleanValue = ((Boolean) obj12).booleanValue();
                    xxxBs8 xxxbs82 = (xxxBs8) obj13;
                    boolean booleanValue2 = ((Boolean) obj14).booleanValue();
                    PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj15;
                    int intValue = ((Integer) obj16).intValue();
                    hyAptSK13.getClass();
                    xxxbs82.getClass();
                    final List list9 = list;
                    Iterator it10 = list9.iterator();
                    int DataModel_i21 = 0;
                    while (true) {
                        if (!it10.hasNext()) {
                            DataModel_i21 = -1;
                            break;
                        }
                        if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) it10.next()).f6rOkeW, hyAptSK13.f6rOkeW)) {
                            break;
                        }
                        DataModel_i21++;
                    }
                    IVy471p iVy471p = (IVy471p) BVWVeKmIb.rhcemTaC(ezDzCv622222, DataModel_i21);
                    boolean z19 = iVy471p == IVy471p.QVd7WzeM;
                    boolean z20 = (((Collection) dlg4i.invoke(hyAptSK13)).isEmpty() && ((Collection) dlg4i5.invoke(hyAptSK13)).isEmpty() && ((Map) dlg4i6.invoke(hyAptSK13)).isEmpty() && ((Collection) dlg4i7.invoke(hyAptSK13)).isEmpty()) ? false : true;
                    String str16 = hyAptSK13.whjgU;
                    t1WXl4G t1wxl4g = t1WXl4G.whjgU;
                    boolean ezDzCv63 = t1wxl4g.ezDzCv6(str16);
                    boolean z21 = EffectDef_X5eGk7w.whjgU(str16) != null;
                    String str17 = null;
                    FwjSc l844Z2 = ezDzCv63 ? t1wxl4g.l844Z(str16) : null;
                    if (ezDzCv63) {
                        t1wxl4g.f6rOkeW.getClass();
                        yluyeVar = Timeline_EckHGY.UgSSdblux(str16);
                    } else {
                        yluyeVar = null;
                    }
                    if (!ezDzCv63) {
                        vb7vwAyf = new hVK2fdOz(false);
                    } else {
                        if (!z21) {
                            String str18 = "";
                            if (yluyeVar == null || (str13 = (String) yluyeVar.ADIKda) == null) {
                                str13 = "";
                            }
                            if (yluyeVar == null || (str14 = (String) yluyeVar.AAWjF6fH) == null) {
                                fwjSc = l844Z2;
                                if (fwjSc != null) {
                                    str18 = fwjSc.f6rOkeW;
                                }
                            } else {
                                str18 = str14;
                                fwjSc = l844Z2;
                            }
                            i19 = 1;
                            vb7vwAyf = (fwjSc != null ? fwjSc.pCMOplmOO : null) == ARK7g.ETXmI ? new Vb7vwAyf(str13, str18) : (fwjSc == null || fwjSc.QVd7WzeM) ? new xRXmKmH(str13, str18) : new FXRKSW(str13, fwjSc.whjgU);
                            z13 = vb7vwAyf instanceof hVK2fdOz;
                            ul9uLJUM3 = hyAptSK13.ul9uLJUM();
                            boolean z222222 = !hyAptSK13.ezDzCv6;
                            int i22 = (z20 || !z13) ? 0 : i19;
                            obj17 = FIgRr.f6rOkeW;
                            if (z13) {
                                a9wpCYS4.rinpGNjq6(-569986318);
                                a9wpCYS4.VqSO4Lt(false);
                                z15 = false;
                                z14 = z19;
                                oeH2scV0n6 = null;
                            } else {
                                a9wpCYS4.rinpGNjq6(-569974568);
                                dLG4I dlg4i12 = dlg4i9;
                                boolean HFMOOd6dn13 = a9wpCYS4.HFMOOd6dn(dlg4i12) | a9wpCYS4.ADIKda(hyAptSK13);
                                Object NypfFTf22 = a9wpCYS4.NypfFTf();
                                if (HFMOOd6dn13 || NypfFTf22 == obj17) {
                                    z14 = z19;
                                    NypfFTf22 = new xfo6yg(dlg4i12, hyAptSK13, i19);
                                    a9wpCYS4.IlzY9q(NypfFTf22);
                                } else {
                                    z14 = z19;
                                }
                                z15 = false;
                                a9wpCYS4.VqSO4Lt(false);
                                oeH2scV0n6 = (OeH2scV0n) NypfFTf22;
                            }
                            if (z13) {
                                a9wpCYS4.rinpGNjq6(-569893070);
                                a9wpCYS4.VqSO4Lt(z15);
                                oeH2scV0n7 = null;
                            } else {
                                a9wpCYS4.rinpGNjq6(-569881165);
                                Object obj19 = bcoboemnl442222;
                                boolean HFMOOd6dn14 = a9wpCYS4.HFMOOd6dn(obj19) | a9wpCYS4.ADIKda(hyAptSK13);
                                Object NypfFTf23 = a9wpCYS4.NypfFTf();
                                if (HFMOOd6dn14 || NypfFTf23 == obj17) {
                                    NypfFTf23 = new Q4tmNhX(hyAptSK13, 18, obj19);
                                    a9wpCYS4.IlzY9q(NypfFTf23);
                                }
                                a9wpCYS4.VqSO4Lt(false);
                                oeH2scV0n7 = (OeH2scV0n) NypfFTf23;
                            }
                            int i232222 = i22;
                            boolean z23 = iVy471p != IVy471p.AAWjF6fH;
                            if (z14 && z13) {
                                str15 = ul9uLJUM3;
                                oeH2scV0n8 = oeH2scV0n6;
                                z16 = false;
                            } else {
                                str15 = ul9uLJUM3;
                                oeH2scV0n8 = oeH2scV0n6;
                                z16 = true;
                            }
                            clntcv2m2 = clntcv2m;
                            if (z14) {
                                clntcv2m2.getClass();
                                if (z13) {
                                    txjLFkfK = null;
                                } else if (vb7vwAyf instanceof xRXmKmH) {
                                    xRXmKmH xrxmkmh = (xRXmKmH) vb7vwAyf;
                                    txjLFkfK = clntcv2m2.mmKyTe(xrxmkmh.v1apS, xrxmkmh.LjzdkTaiR);
                                } else if (vb7vwAyf instanceof Vb7vwAyf) {
                                    Vb7vwAyf vb7vwAyf2 = (Vb7vwAyf) vb7vwAyf;
                                    txjLFkfK = clntcv2m2.IxbZx(vb7vwAyf2.v1apS, vb7vwAyf2.LjzdkTaiR);
                                } else {
                                    if (!(vb7vwAyf instanceof FXRKSW)) {
                                        Analytics_hLre3N.ADIKda();
                                        return null;
                                    }
                                    FXRKSW fxrksw = (FXRKSW) vb7vwAyf;
                                    txjLFkfK = clntcv2m2.txjLFkfK(fxrksw.v1apS, fxrksw.LjzdkTaiR);
                                }
                            } else {
                                txjLFkfK = clntcv2m2.f96LEpA();
                            }
                            String str192222 = txjLFkfK;
                            if (z14) {
                                z17 = false;
                                a9wpCYS4.rinpGNjq6(-569439726);
                                a9wpCYS4.VqSO4Lt(false);
                                i20 = i232222;
                                oeH2scV0n9 = null;
                            } else {
                                a9wpCYS4.rinpGNjq6(-569478506);
                                dLG4I dlg4i13 = dlg4i11;
                                boolean HFMOOd6dn15 = a9wpCYS4.HFMOOd6dn(dlg4i13) | a9wpCYS4.ADIKda(hyAptSK13);
                                Object NypfFTf24 = a9wpCYS4.NypfFTf();
                                if (HFMOOd6dn15 || NypfFTf24 == obj17) {
                                    NypfFTf24 = new xfo6yg(dlg4i13, hyAptSK13, 2);
                                    a9wpCYS4.IlzY9q(NypfFTf24);
                                }
                                z17 = false;
                                a9wpCYS4.VqSO4Lt(false);
                                i20 = i232222;
                                oeH2scV0n9 = (OeH2scV0n) NypfFTf24;
                            }
                            String str202222 = str15;
                            String MgROj4h2222 = clntcv2m2.MgROj4h();
                            if (z13 && ((hVK2fdOz) vb7vwAyf).v1apS) {
                                str17 = clntcv2m2.r8XD9sx();
                            }
                            if ((((intValue & Token.DOT) ^ 48) > 32 && a9wpCYS4.pCMOplmOO(booleanValue)) || (intValue & 48) == 32) {
                                z17 = true;
                            }
                            final uHflR uhflr322222222 = uhflr2;
                            boolean HFMOOd6dn1622222222 = a9wpCYS4.HFMOOd6dn(uhflr322222222) | z17 | a9wpCYS4.pCMOplmOO(z20) | a9wpCYS4.ADIKda(list9);
                            final boolean z2422222222 = z20;
                            final bcOBOeMNL bcoboemnl4722222222 = bcoboemnl452222;
                            boolean HFMOOd6dn1722222222 = HFMOOd6dn1622222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl4722222222);
                            final bcOBOeMNL bcoboemnl4822222222 = bcoboemnl422222;
                            boolean HFMOOd6dn1822222222 = HFMOOd6dn1722222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl4822222222);
                            final bcOBOeMNL bcoboemnl4922222222 = bcoboemnl432222;
                            boolean HFMOOd6dn1922222222 = HFMOOd6dn1822222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl4922222222);
                            final bcOBOeMNL bcoboemnl5022222222 = bcoboemnl22;
                            boolean HFMOOd6dn2022222222 = HFMOOd6dn1922222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl5022222222);
                            final bcOBOeMNL bcoboemnl5122222222 = bcoboemnl462222;
                            HFMOOd6dn9 = HFMOOd6dn2022222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl5122222222) | a9wpCYS4.ADIKda(hyAptSK13);
                            NypfFTf18 = a9wpCYS4.NypfFTf();
                            if (!HFMOOd6dn9 || NypfFTf18 == obj17) {
                                z18 = booleanValue2;
                                obj18 = obj17;
                                NypfFTf18 = new OeH2scV0n() { // from class: YqkEjRBTS
                                    @Override // defpackage.OeH2scV0n
                                    public final Object f6rOkeW() {
                                        boolean z25 = booleanValue;
                                        uHflR uhflr4 = uhflr322222222;
                                        if (z25) {
                                            uhflr4.pCMOplmOO();
                                        } else if (z2422222222) {
                                            uhflr4.ul9uLJUM(new SudRigEj(hyAptSK13, list9, bcoboemnl4722222222, bcoboemnl4822222222, bcoboemnl4922222222, bcoboemnl5022222222, bcoboemnl5122222222));
                                        }
                                        return RHta768t.f6rOkeW;
                                    }
                                };
                                a9wpCYS4.IlzY9q(NypfFTf18);
                            } else {
                                z18 = booleanValue2;
                                obj18 = obj17;
                            }
                            OeH2scV0n oeH2scV0n1022222222 = (OeH2scV0n) NypfFTf18;
                            dLG4I dlg4i1422222222 = dlg4i3;
                            HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i1422222222) | a9wpCYS4.ADIKda(hyAptSK13);
                            NypfFTf19 = a9wpCYS4.NypfFTf();
                            if (!HFMOOd6dn10 || NypfFTf19 == obj18) {
                                NypfFTf19 = new xfo6yg(dlg4i1422222222, hyAptSK13, 3);
                                a9wpCYS4.IlzY9q(NypfFTf19);
                            }
                            OeH2scV0n oeH2scV0n1122222222 = (OeH2scV0n) NypfFTf19;
                            dLG4I dlg4i1522222222 = dlg4i4;
                            HFMOOd6dn11 = a9wpCYS4.HFMOOd6dn(dlg4i1522222222) | a9wpCYS4.ADIKda(hyAptSK13);
                            NypfFTf20 = a9wpCYS4.NypfFTf();
                            if (!HFMOOd6dn11 || NypfFTf20 == obj18) {
                                NypfFTf20 = new xfo6yg(dlg4i1522222222, hyAptSK13, 4);
                                a9wpCYS4.IlzY9q(NypfFTf20);
                            }
                            OeH2scV0n oeH2scV0n1222222222 = (OeH2scV0n) NypfFTf20;
                            dLG4I dlg4i1622222222 = dlg4i8;
                            HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(dlg4i1622222222) | a9wpCYS4.ADIKda(hyAptSK13);
                            NypfFTf21 = a9wpCYS4.NypfFTf();
                            if (!HFMOOd6dn12 || NypfFTf21 == obj18) {
                                NypfFTf21 = new xfo6yg(dlg4i1622222222, hyAptSK13, 5);
                                a9wpCYS4.IlzY9q(NypfFTf21);
                            }
                            EffectDef_vg0.ADIKda(str202222, z222222, i20, booleanValue, z18, oeH2scV0n1022222222, oeH2scV0n1122222222, oeH2scV0n1222222222, (OeH2scV0n) NypfFTf21, oeH2scV0n8, oeH2scV0n7, null, xxxbs82, z23, z16, str192222, oeH2scV0n9, MgROj4h2222, str17, a9wpCYS4, ((intValue << 6) & 7168) | ((intValue << 3) & 57344), intValue & 896, 2048);
                            return RHta768t.f6rOkeW;
                        }
                        vb7vwAyf = new hVK2fdOz(true);
                    }
                    i19 = 1;
                    z13 = vb7vwAyf instanceof hVK2fdOz;
                    ul9uLJUM3 = hyAptSK13.ul9uLJUM();
                    boolean z2222222 = !hyAptSK13.ezDzCv6;
                    if (z20) {
                    }
                    obj17 = FIgRr.f6rOkeW;
                    if (z13) {
                    }
                    if (z13) {
                    }
                    int i2322222 = i22;
                    if (iVy471p != IVy471p.AAWjF6fH) {
                    }
                    if (z14) {
                    }
                    str15 = ul9uLJUM3;
                    oeH2scV0n8 = oeH2scV0n6;
                    z16 = true;
                    clntcv2m2 = clntcv2m;
                    if (z14) {
                    }
                    String str1922222 = txjLFkfK;
                    if (z14) {
                    }
                    String str2022222 = str15;
                    String MgROj4h22222 = clntcv2m2.MgROj4h();
                    if (z13) {
                        str17 = clntcv2m2.r8XD9sx();
                    }
                    if (((intValue & Token.DOT) ^ 48) > 32) {
                        z17 = true;
                        final uHflR uhflr3222222222 = uhflr2;
                        boolean HFMOOd6dn16222222222 = a9wpCYS4.HFMOOd6dn(uhflr3222222222) | z17 | a9wpCYS4.pCMOplmOO(z20) | a9wpCYS4.ADIKda(list9);
                        final boolean z24222222222 = z20;
                        final bcOBOeMNL bcoboemnl47222222222 = bcoboemnl452222;
                        boolean HFMOOd6dn17222222222 = HFMOOd6dn16222222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl47222222222);
                        final bcOBOeMNL bcoboemnl48222222222 = bcoboemnl422222;
                        boolean HFMOOd6dn18222222222 = HFMOOd6dn17222222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl48222222222);
                        final bcOBOeMNL bcoboemnl49222222222 = bcoboemnl432222;
                        boolean HFMOOd6dn19222222222 = HFMOOd6dn18222222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl49222222222);
                        final bcOBOeMNL bcoboemnl50222222222 = bcoboemnl22;
                        boolean HFMOOd6dn20222222222 = HFMOOd6dn19222222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl50222222222);
                        final bcOBOeMNL bcoboemnl51222222222 = bcoboemnl462222;
                        HFMOOd6dn9 = HFMOOd6dn20222222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl51222222222) | a9wpCYS4.ADIKda(hyAptSK13);
                        NypfFTf18 = a9wpCYS4.NypfFTf();
                        if (HFMOOd6dn9) {
                        }
                        z18 = booleanValue2;
                        obj18 = obj17;
                        NypfFTf18 = new OeH2scV0n() { // from class: YqkEjRBTS
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                boolean z25 = booleanValue;
                                uHflR uhflr4 = uhflr3222222222;
                                if (z25) {
                                    uhflr4.pCMOplmOO();
                                } else if (z24222222222) {
                                    uhflr4.ul9uLJUM(new SudRigEj(hyAptSK13, list9, bcoboemnl47222222222, bcoboemnl48222222222, bcoboemnl49222222222, bcoboemnl50222222222, bcoboemnl51222222222));
                                }
                                return RHta768t.f6rOkeW;
                            }
                        };
                        a9wpCYS4.IlzY9q(NypfFTf18);
                        OeH2scV0n oeH2scV0n10222222222 = (OeH2scV0n) NypfFTf18;
                        dLG4I dlg4i14222222222 = dlg4i3;
                        HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i14222222222) | a9wpCYS4.ADIKda(hyAptSK13);
                        NypfFTf19 = a9wpCYS4.NypfFTf();
                        if (!HFMOOd6dn10) {
                        }
                        NypfFTf19 = new xfo6yg(dlg4i14222222222, hyAptSK13, 3);
                        a9wpCYS4.IlzY9q(NypfFTf19);
                        OeH2scV0n oeH2scV0n11222222222 = (OeH2scV0n) NypfFTf19;
                        dLG4I dlg4i15222222222 = dlg4i4;
                        HFMOOd6dn11 = a9wpCYS4.HFMOOd6dn(dlg4i15222222222) | a9wpCYS4.ADIKda(hyAptSK13);
                        NypfFTf20 = a9wpCYS4.NypfFTf();
                        if (!HFMOOd6dn11) {
                        }
                        NypfFTf20 = new xfo6yg(dlg4i15222222222, hyAptSK13, 4);
                        a9wpCYS4.IlzY9q(NypfFTf20);
                        OeH2scV0n oeH2scV0n12222222222 = (OeH2scV0n) NypfFTf20;
                        dLG4I dlg4i16222222222 = dlg4i8;
                        HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(dlg4i16222222222) | a9wpCYS4.ADIKda(hyAptSK13);
                        NypfFTf21 = a9wpCYS4.NypfFTf();
                        if (!HFMOOd6dn12) {
                        }
                        NypfFTf21 = new xfo6yg(dlg4i16222222222, hyAptSK13, 5);
                        a9wpCYS4.IlzY9q(NypfFTf21);
                        EffectDef_vg0.ADIKda(str2022222, z2222222, i20, booleanValue, z18, oeH2scV0n10222222222, oeH2scV0n11222222222, oeH2scV0n12222222222, (OeH2scV0n) NypfFTf21, oeH2scV0n8, oeH2scV0n7, null, xxxbs82, z23, z16, str1922222, oeH2scV0n9, MgROj4h22222, str17, a9wpCYS4, ((intValue << 6) & 7168) | ((intValue << 3) & 57344), intValue & 896, 2048);
                        return RHta768t.f6rOkeW;
                    }
                    z17 = true;
                    final uHflR uhflr32222222222 = uhflr2;
                    boolean HFMOOd6dn162222222222 = a9wpCYS4.HFMOOd6dn(uhflr32222222222) | z17 | a9wpCYS4.pCMOplmOO(z20) | a9wpCYS4.ADIKda(list9);
                    final boolean z242222222222 = z20;
                    final bcOBOeMNL bcoboemnl472222222222 = bcoboemnl452222;
                    boolean HFMOOd6dn172222222222 = HFMOOd6dn162222222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl472222222222);
                    final bcOBOeMNL bcoboemnl482222222222 = bcoboemnl422222;
                    boolean HFMOOd6dn182222222222 = HFMOOd6dn172222222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl482222222222);
                    final bcOBOeMNL bcoboemnl492222222222 = bcoboemnl432222;
                    boolean HFMOOd6dn192222222222 = HFMOOd6dn182222222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl492222222222);
                    final bcOBOeMNL bcoboemnl502222222222 = bcoboemnl22;
                    boolean HFMOOd6dn202222222222 = HFMOOd6dn192222222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl502222222222);
                    final bcOBOeMNL bcoboemnl512222222222 = bcoboemnl462222;
                    HFMOOd6dn9 = HFMOOd6dn202222222222 | a9wpCYS4.HFMOOd6dn(bcoboemnl512222222222) | a9wpCYS4.ADIKda(hyAptSK13);
                    NypfFTf18 = a9wpCYS4.NypfFTf();
                    if (HFMOOd6dn9) {
                    }
                    z18 = booleanValue2;
                    obj18 = obj17;
                    NypfFTf18 = new OeH2scV0n() { // from class: YqkEjRBTS
                        @Override // defpackage.OeH2scV0n
                        public final Object f6rOkeW() {
                            boolean z25 = booleanValue;
                            uHflR uhflr4 = uhflr32222222222;
                            if (z25) {
                                uhflr4.pCMOplmOO();
                            } else if (z242222222222) {
                                uhflr4.ul9uLJUM(new SudRigEj(hyAptSK13, list9, bcoboemnl472222222222, bcoboemnl482222222222, bcoboemnl492222222222, bcoboemnl502222222222, bcoboemnl512222222222));
                            }
                            return RHta768t.f6rOkeW;
                        }
                    };
                    a9wpCYS4.IlzY9q(NypfFTf18);
                    OeH2scV0n oeH2scV0n102222222222 = (OeH2scV0n) NypfFTf18;
                    dLG4I dlg4i142222222222 = dlg4i3;
                    HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i142222222222) | a9wpCYS4.ADIKda(hyAptSK13);
                    NypfFTf19 = a9wpCYS4.NypfFTf();
                    if (!HFMOOd6dn10) {
                    }
                    NypfFTf19 = new xfo6yg(dlg4i142222222222, hyAptSK13, 3);
                    a9wpCYS4.IlzY9q(NypfFTf19);
                    OeH2scV0n oeH2scV0n112222222222 = (OeH2scV0n) NypfFTf19;
                    dLG4I dlg4i152222222222 = dlg4i4;
                    HFMOOd6dn11 = a9wpCYS4.HFMOOd6dn(dlg4i152222222222) | a9wpCYS4.ADIKda(hyAptSK13);
                    NypfFTf20 = a9wpCYS4.NypfFTf();
                    if (!HFMOOd6dn11) {
                    }
                    NypfFTf20 = new xfo6yg(dlg4i152222222222, hyAptSK13, 4);
                    a9wpCYS4.IlzY9q(NypfFTf20);
                    OeH2scV0n oeH2scV0n122222222222 = (OeH2scV0n) NypfFTf20;
                    dLG4I dlg4i162222222222 = dlg4i8;
                    HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(dlg4i162222222222) | a9wpCYS4.ADIKda(hyAptSK13);
                    NypfFTf21 = a9wpCYS4.NypfFTf();
                    if (!HFMOOd6dn12) {
                    }
                    NypfFTf21 = new xfo6yg(dlg4i162222222222, hyAptSK13, 5);
                    a9wpCYS4.IlzY9q(NypfFTf21);
                    EffectDef_vg0.ADIKda(str2022222, z2222222, i20, booleanValue, z18, oeH2scV0n102222222222, oeH2scV0n112222222222, oeH2scV0n122222222222, (OeH2scV0n) NypfFTf21, oeH2scV0n8, oeH2scV0n7, null, xxxbs82, z23, z16, str1922222, oeH2scV0n9, MgROj4h22222, str17, a9wpCYS4, ((intValue << 6) & 7168) | ((intValue << 3) & 57344), intValue & 896, 2048);
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS);
            bcOBOeMNL bcoboemnl472222 = bcoboemnl22;
            final DzgBfVgY dzgBfVgY62222 = dzgBfVgY3;
            PoseTrack_I5TUgJER ABtCvv22222 = EffectDef_ahYTF0COw.ABtCvv(1898591174, new uWpAqM(hyAptSK7, list, dlg4i11, dlg4i, dlg4i5, dlg4i6, dlg4i7, dzgBfVgY62222, bcoboemnl432222, dlg4i2, j, j2, hZG6iE92, gDlMcAC, bcoboemnl14, bcoboemnl422222, bcoboemnl472222, bcoboemnl462222), a9wpCYS);
            if (uhflr2.whjgU()) {
            }
            i54hsdt5 = i54hsdt4;
            i5TUgJER = ABtCvv;
            a9wpCYS.rinpGNjq6(2076085536);
            a9wpCYS.VqSO4Lt(false);
            Timeline_UIHeku9.whjgU(oeH2scV0n4, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(-617112939, new GDlMcAC() { // from class: xBM3zQO
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj11, Object obj12, Object obj13) {
                    PoseTrack_jmuqr jmuqrVar = (PoseTrack_jmuqr) obj11;
                    PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj12;
                    int intValue = ((Integer) obj13).intValue();
                    jmuqrVar.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS4.HFMOOd6dn(jmuqrVar) ? 4 : 2;
                    }
                    if (a9wpCYS4.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                        DzgBfVgY dzgBfVgY7 = DzgBfVgY.this;
                        DataModel_yluye yluyeVar = new DataModel_yluye(str, dzgBfVgY7 != null ? dzgBfVgY7.getKey() : null);
                        clnTCv2M clntcv2m2 = clntcv2m;
                        NEY1uf nEY1uf = new NEY1uf(clntcv2m2.p08muzCW(), !list.isEmpty(), oeH2scV0n2);
                        int i19 = i;
                        EffectDef_rFNUJbAal.l844Z(jmuqrVar, dzgBfVgY7, j, j2, yluyeVar, null, null, oq9Xze3p.w1oFEcp8(nEY1uf, new NEY1uf(i19 > 0 ? i19 > 1 ? clntcv2m2.qXVWGl(i19) : clntcv2m2.b3DvlD2IU() : clntcv2m2.ybHySMqe(), i19 > 0, oeH2scV0n3)), a9wpCYS4, intValue & 14, 48);
                    } else {
                        a9wpCYS4.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), null, i5TUgJER2, i54hsdt5, null, EffectDef_ahYTF0COw.ABtCvv(-165678736, new PoseTrack_m2bZynyP(list, uhflr2, hyAptSK122222, hZG6iE9, i5TUgJER, clntcv2m, oeH2scV0n, isrlw8zyg2, hyAptSK7, bcoboemnl422222, bcoboemnl432222, bcoboemnl472222, bcoboemnl462222, dlg4i3, dlg4i4, dlg4i8, dlg4i9, bcoboemnl442222, hZG6iE94, ABtCvv22222), a9wpCYS), a9wpCYS, (i6 & 14) | 100666368 | ((i6 >> 18) & Token.DOT), Token.COLONCOLON);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(list, dlg4i, obj, dzgBfVgY, dlg4i2, j, j2, dlg4i3, dlg4i4, hZG6iE9, dlg4i5, dlg4i6, dlg4i7, hZG6iE92, oeH2scV0n, dlg4i8, dlg4i9, oeH2scV0n2, oeH2scV0n3, i, oeH2scV0n4, str, dlg4i10, hZG6iE93, dlg4i11, hZG6iE94, gDlMcAC, xxxbs8, i2, i3) { // from class: VT0UwB
                public final /* synthetic */ dLG4I AAWjF6fH;
                public final /* synthetic */ List ADIKda;
                public final /* synthetic */ int BeCsUfuE;
                public final /* synthetic */ DzgBfVgY ETXmI;
                public final /* synthetic */ xxxBs8 IexGxNR;
                public final /* synthetic */ dLG4I JDp16;
                public final /* synthetic */ dLG4I K9OlLG;
                public final /* synthetic */ OeH2scV0n LjzdkTaiR;
                public final /* synthetic */ long LyrUgTu;
                public final /* synthetic */ GDlMcAC Nz1TwXGk;
                public final /* synthetic */ dLG4I O6GpiiET;
                public final /* synthetic */ Object QVd7WzeM;
                public final /* synthetic */ dLG4I VqSO4Lt;
                public final /* synthetic */ OeH2scV0n YjE2wtb2;
                public final /* synthetic */ OeH2scV0n efpUr;
                public final /* synthetic */ HZG6iE9 j8bBm6Bc;
                public final /* synthetic */ dLG4I kYyJL6z;
                public final /* synthetic */ dLG4I lfEweIeJ;
                public final /* synthetic */ OeH2scV0n nccOKIk2y;
                public final /* synthetic */ HZG6iE9 qLct9R1Ik;
                public final /* synthetic */ HZG6iE9 rDKpR1;
                public final /* synthetic */ dLG4I rGxYDgGQl;
                public final /* synthetic */ dLG4I rj2oTU;
                public final /* synthetic */ dLG4I u7AVZt5;
                public final /* synthetic */ HZG6iE9 v1apS;
                public final /* synthetic */ String wDcZsq;
                public final /* synthetic */ int wG8XtF;
                public final /* synthetic */ long wZgCypW;
                public final /* synthetic */ dLG4I yzolvGg;

                {
                    this.BeCsUfuE = i3;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj11, Object obj12) {
                    ((Integer) obj12).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(this.BeCsUfuE);
                    EffectDef_lr.ezDzCv6(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, this.wG8XtF, this.YjE2wtb2, this.wDcZsq, this.JDp16, this.rDKpR1, this.lfEweIeJ, this.j8bBm6Bc, this.Nz1TwXGk, this.IexGxNR, (PoseTrack_A9wpCYS) obj11, YjE2wtb2, YjE2wtb22);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void f6rOkeW(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, clnTCv2M clntcv2m) {
        a9wpCYS.tGbU5au(-536461726);
        int i2 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(clntcv2m) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            EffectDef_dw.QVd7WzeM(oeH2scV0n, K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 0.62f), clntcv2m.HPl8Xy2(), EffectDef_a21.udFZ2CUi(), XcKdE5p6S.LjzdkTaiR, XcKdE5p6S.kYyJL6z, ThemeColorManager.getOnAccentComposeColor(), 34.0f, 4.0f, 10.0f, EffectDef_swMCD5Wa.kYyJL6z(12), false, false, 14.0f, a9wpCYS, (i2 & 14) | 920346672, 3126, 4096);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new CxhWm2f8(oeH2scV0n, clntcv2m, i);
        }
    }

    public static PVgTG89K[] j8bBm6Bc(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, PVgTG89K[] pVgTG89KArr) {
        byte[] bArr3 = EffectDef_dw.QVd7WzeM;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, EffectDef_dw.ETXmI)) {
                Analytics_xd5R7wH.UgSSdblux("Unsupported meta version");
                return null;
            }
            int DeqBrqJkz = (int) EffectDef_b22.DeqBrqJkz(fileInputStream, 2);
            byte[] HyZdy = EffectDef_b22.HyZdy(fileInputStream, (int) EffectDef_b22.DeqBrqJkz(fileInputStream, 4), (int) EffectDef_b22.DeqBrqJkz(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                Analytics_xd5R7wH.UgSSdblux("Content found after the end Ads_of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(HyZdy);
            try {
                PVgTG89K[] IexGxNR = IexGxNR(byteArrayInputStream, bArr2, DeqBrqJkz, pVgTG89KArr);
                byteArrayInputStream.close();
                return IexGxNR;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(EffectDef_dw.UgSSdblux, bArr2)) {
            Analytics_xd5R7wH.UgSSdblux("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            Analytics_xd5R7wH.UgSSdblux("Unsupported meta version");
            return null;
        }
        int DeqBrqJkz2 = (int) EffectDef_b22.DeqBrqJkz(fileInputStream, 1);
        byte[] HyZdy2 = EffectDef_b22.HyZdy(fileInputStream, (int) EffectDef_b22.DeqBrqJkz(fileInputStream, 4), (int) EffectDef_b22.DeqBrqJkz(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            Analytics_xd5R7wH.UgSSdblux("Content found after the end Ads_of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(HyZdy2);
        try {
            PVgTG89K[] Nz1TwXGk = Nz1TwXGk(byteArrayInputStream2, DeqBrqJkz2, pVgTG89KArr);
            byteArrayInputStream2.close();
            return Nz1TwXGk;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static PVgTG89K[] jFnKp(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new PVgTG89K[0];
        }
        PVgTG89K[] pVgTG89KArr = new PVgTG89K[i];
        for (int i3 = 0; i3 < i; i3++) {
            int DeqBrqJkz = (int) EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 2);
            int DeqBrqJkz2 = (int) EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 2);
            pVgTG89KArr[i3] = new PVgTG89K(str, new String(EffectDef_b22.jFnKp(byteArrayInputStream, DeqBrqJkz), StandardCharsets.UTF_8), EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 4), DeqBrqJkz2, (int) EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 4), (int) EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 4), new int[DeqBrqJkz2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            PVgTG89K pVgTG89K = pVgTG89KArr[i4];
            int available = byteArrayInputStream.available();
            int i5 = pVgTG89K.UgSSdblux;
            int i6 = pVgTG89K.HFMOOd6dn;
            TreeMap treeMap = pVgTG89K.ADIKda;
            int i7 = available - i5;
            int Ads_i8 = i2;
            while (byteArrayInputStream.available() > i7) {
                Ads_i8 += (int) EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(Ads_i8), 1);
                int DeqBrqJkz3 = (int) EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 2);
                while (DeqBrqJkz3 > 0) {
                    EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 2);
                    int DeqBrqJkz4 = (int) EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 1);
                    if (DeqBrqJkz4 != 6 && DeqBrqJkz4 != 7) {
                        while (DeqBrqJkz4 > 0) {
                            EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 1);
                            int UI_i9 = i2;
                            int i10 = i4;
                            for (int DeqBrqJkz5 = (int) EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 1); DeqBrqJkz5 > 0; DeqBrqJkz5--) {
                                EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 2);
                            }
                            DeqBrqJkz4--;
                            i2 = UI_i9;
                            i4 = i10;
                        }
                    }
                    DeqBrqJkz3--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i11 = i2;
            int i12 = i4;
            if (byteArrayInputStream.available() != i7) {
                Analytics_xd5R7wH.UgSSdblux("Read too much data during profile line parse");
                return null;
            }
            pVgTG89K.pCMOplmOO = lfEweIeJ(byteArrayInputStream, pVgTG89K.l844Z);
            BitSet valueOf = BitSet.valueOf(EffectDef_b22.jFnKp(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i13 = i11; i13 < i6; i13++) {
                int i14 = valueOf.get(i13) ? 2 : i11;
                if (valueOf.get(i13 + i6)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (num == null) {
                        num = Integer.valueOf(i11);
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(i14 | num.intValue()));
                }
            }
            i4 = i12 + 1;
            i2 = i11;
        }
        return pVgTG89KArr;
    }

    public static final PKZt48 kYyJL6z() {
        PKZt48 pKZt48 = ETXmI;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.FolderOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        long j = FLGa5.whjgU;
        T6lqm57d t6lqm57d = new T6lqm57d(j);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(20.0f, 6.0f);
        ol8hshfc.HFMOOd6dn(-8.0f);
        ol8hshfc.ADIKda(-2.0f, -2.0f);
        ol8hshfc.UgSSdblux(6.83f);
        ol8hshfc.ADIKda(14.93f, 14.93f);
        ol8hshfc.ul9uLJUM(21.91f, 18.65f, 22.0f, 18.34f, 22.0f, 18.0f);
        ol8hshfc.yzolvGg(8.0f);
        ol8hshfc.ul9uLJUM(22.0f, 6.9f, 21.1f, 6.0f, 20.0f, 6.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d2 = new T6lqm57d(j);
        oL8HshFc HFMOOd6dn2 = lwH0w.HFMOOd6dn(2.1f, 2.1f, 0.69f, 3.51f);
        HFMOOd6dn2.ADIKda(1.56f, 1.56f);
        HFMOOd6dn2.ul9uLJUM(2.1f, 5.35f, 2.01f, 5.66f, 2.01f, 6.0f);
        HFMOOd6dn2.pCMOplmOO(2.0f, 18.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.HFMOOd6dn(13.17f);
        HFMOOd6dn2.ADIKda(3.31f, 3.31f);
        HFMOOd6dn2.ADIKda(1.41f, -1.41f);
        HFMOOd6dn2.pCMOplmOO(2.1f, 2.1f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ETXmI = whjgU2;
        return whjgU2;
    }

    public static final void l844Z(List list, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, String str) {
        String l844Z2 = OxPs1.l844Z(str, list);
        if (!EffectDef_kpF3wsvz.efpUr(l844Z2, (String) bcoboemnl.getValue())) {
            bcoboemnl2.setValue(u3kuG.ADIKda);
        }
        bcoboemnl.setValue(l844Z2);
        ul9uLJUM(bcoboemnl2, bcoboemnl3, bcoboemnl4, bcoboemnl5, str);
    }

    public static int[] lfEweIeJ(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) EffectDef_b22.DeqBrqJkz(byteArrayInputStream, 2);
            iArr[i3] = i2;
        }
        return iArr;
    }

    public static void nRQYckxJL(ByteArrayOutputStream byteArrayOutputStream, PVgTG89K pVgTG89K) {
        int i = 0;
        for (Map.Entry entry : pVgTG89K.ADIKda.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                EffectDef_b22.VIhQS3(byteArrayOutputStream, intValue - i);
                EffectDef_b22.VIhQS3(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static String nxY6Wnl(String str) {
        int hashCode = str.hashCode();
        switch (hashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "Int";
                }
                return null;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "Cloneable";
                }
                return null;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "Annotation";
                }
                return null;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "Comparable";
                }
                return null;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "Map";
                }
                return null;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "Set";
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    return "Double";
                }
                return null;
            case -1182275604:
                if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "CharSequence";
                }
                return null;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "Collection";
                }
                return null;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "Float";
                }
                return null;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "Short";
                }
                return null;
            case -246476834:
                if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -207262728:
                if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "Entry";
                }
                return null;
            case 104431:
                if (str.equals("int")) {
                    return "Int";
                }
                return null;
            case 3039496:
                if (str.equals("byte")) {
                    return "Byte";
                }
                return null;
            case 3052374:
                if (str.equals("char")) {
                    return "Char";
                }
                return null;
            case 3327612:
                if (str.equals("long")) {
                    return "Long";
                }
                return null;
            case 64711720:
                if (str.equals("boolean")) {
                    return "Boolean";
                }
                return null;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "List";
                }
                return null;
            case 77230534:
                if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 97526364:
                if (str.equals("float")) {
                    return "Float";
                }
                return null;
            case 109413500:
                if (str.equals("short")) {
                    return "Short";
                }
                return null;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "Char";
                }
                return null;
            case 226173651:
                if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "Boolean";
                }
                return null;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "Byte";
                }
                return null;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "Enum";
                }
                return null;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "Long";
                }
                return null;
            case 482629606:
                if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "Iterator";
                }
                return null;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "ListIterator";
                }
                return null;
            case 599019395:
                if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 761287205:
                if (str.equals("java.lang.Double")) {
                    return "Double";
                }
                return null;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "Number";
                }
                return null;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "Any";
                }
                return null;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    return "String";
                }
                return null;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "Iterable";
                }
                return null;
            case 1383693018:
                if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "Throwable";
                }
                return null;
            case 1877171123:
                if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return "Companion";
                }
                return null;
            default:
                switch (hashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "Function19";
                        }
                        return null;
                    default:
                        switch (hashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "Function22";
                                }
                                return null;
                            default:
                                switch (hashCode) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:275:0x0804, code lost:
    
        if ((r1 != 0 ? r1.intValue() : 0) != 0) goto L299;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:167:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x075b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x085f  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0894  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x092f  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x093e  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x09a4 A[LOOP:9: B:313:0x09a2->B:314:0x09a4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x09ca  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x09ec A[LOOP:11: B:327:0x09ea->B:328:0x09ec, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0a21  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0993  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x094a  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x091a  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x04c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void pCMOplmOO(final HyAptSK hyAptSK, final List list, final OeH2scV0n oeH2scV0n, final List list2, final List list3, final Map map, final List list4, final Object obj, final dLG4I dlg4i, final long j, final long j2, final dLG4I dlg4i2, final dLG4I dlg4i3, final boolean Ads_z, final OeH2scV0n oeH2scV0n2, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        List list5;
        boolean z2;
        Iterable iterable;
        Iterable iterable2;
        Object obj2;
        boolean z3;
        ObpsH whjgU2;
        List list6;
        List<DataModel_yluye> LjzdkTaiR;
        Iterator it;
        int hashCode;
        int i3;
        PoseTrack_A9wpCYS a9wpCYS2;
        clnTCv2M clntcv2m;
        int i4;
        boolean Ads_z4;
        int i5;
        Ag92vGOx1 ag92vGOx1;
        Object obj3;
        ObpsH obpsH;
        boolean z5;
        Map map2;
        int i6;
        boolean z6;
        boolean z7;
        int i7;
        List list7;
        clnTCv2M clntcv2m2;
        String str;
        ArrayList arrayList;
        int Ads_i8;
        ObpsH obpsH2;
        List list8;
        int size;
        int UI_i9;
        int size2;
        int i10;
        boolean z8;
        String str2;
        float f;
        List<uPO8W> list9;
        Iterator it2;
        String str3;
        Object obj4;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        a9wpCYS3.tGbU5au(309199596);
        int i11 = (i & 6) == 0 ? (a9wpCYS3.ADIKda(hyAptSK) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i11 |= a9wpCYS3.ADIKda(list) ? 32 : 16;
        }
        int i12 = i & 384;
        int i13 = Token.CATCH;
        if (i12 == 0) {
            i11 |= a9wpCYS3.ADIKda(oeH2scV0n) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i11 |= a9wpCYS3.ADIKda(list2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            list5 = list3;
            i11 |= a9wpCYS3.ADIKda(list5) ? 16384 : 8192;
        } else {
            list5 = list3;
        }
        if ((i & 196608) == 0) {
            i11 |= a9wpCYS3.ADIKda(map) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((i & 1572864) == 0) {
            i11 |= a9wpCYS3.ADIKda(list4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i11 |= a9wpCYS3.ADIKda(obj) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i11 |= a9wpCYS3.ADIKda(dlg4i) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i11 |= a9wpCYS3.UgSSdblux(j) ? 536870912 : 268435456;
        }
        int i14 = (i2 & 6) == 0 ? i2 | (a9wpCYS3.UgSSdblux(j2) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i14 |= a9wpCYS3.ADIKda(dlg4i2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if (a9wpCYS3.ADIKda(dlg4i3)) {
                i13 = 256;
            }
            i14 |= i13;
        }
        if ((i2 & 3072) == 0) {
            i14 |= a9wpCYS3.pCMOplmOO(Ads_z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i14 |= a9wpCYS3.ADIKda(oeH2scV0n2) ? 16384 : 8192;
        }
        int i15 = i14;
        if (a9wpCYS3.EdgpIq(i11 & 1, ((i11 & 306783379) == 306783378 && (i15 & 9363) == 9362) ? false : true)) {
            clnTCv2M clntcv2m3 = (clnTCv2M) a9wpCYS3.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            List list10 = EffectDef_X5eGk7w.f6rOkeW;
            String str4 = hyAptSK.whjgU;
            String str5 = hyAptSK.f6rOkeW;
            Map map3 = hyAptSK.ul9uLJUM;
            String str6 = hyAptSK.whjgU;
            ObpsH whjgU3 = EffectDef_X5eGk7w.whjgU(str4);
            if (EffectDef_kpF3wsvz.efpUr(str6, "cc_cylinder")) {
                a9wpCYS3.rinpGNjq6(-1338925982);
                int i16 = i11 >> 6;
                int i17 = (i11 & 14) | (i16 & Token.DOT) | (i16 & 896);
                int i18 = i11 >> 12;
                EffectDef_s4.pCMOplmOO(hyAptSK, list2, list5, obj, dlg4i, j, j2, a9wpCYS3, i17 | (i18 & 7168) | (i18 & 57344) | (i18 & 458752) | ((i15 << 18) & 3670016));
                a9wpCYS3.VqSO4Lt(false);
                d1j8kzvbl v1apS = a9wpCYS3.v1apS();
                if (v1apS != null) {
                    final int i19 = 3;
                    v1apS.ul9uLJUM = new HZG6iE9() { // from class: X8qHcnF
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj5, Object obj6) {
                            int i20 = i19;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int DataModel_i21 = i2;
                            int i22 = i;
                            switch (i20) {
                                case 0:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i22 | 1);
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(DataModel_i21);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb2, YjE2wtb22);
                                    break;
                                case 1:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(i22 | 1);
                                    int YjE2wtb24 = PoseTrack_m6rBuRHqC.YjE2wtb2(DataModel_i21);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb23, YjE2wtb24);
                                    break;
                                case 2:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb25 = PoseTrack_m6rBuRHqC.YjE2wtb2(i22 | 1);
                                    int YjE2wtb26 = PoseTrack_m6rBuRHqC.YjE2wtb2(DataModel_i21);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb25, YjE2wtb26);
                                    break;
                                case 3:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb27 = PoseTrack_m6rBuRHqC.YjE2wtb2(i22 | 1);
                                    int YjE2wtb28 = PoseTrack_m6rBuRHqC.YjE2wtb2(DataModel_i21);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb27, YjE2wtb28);
                                    break;
                                case 4:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb29 = PoseTrack_m6rBuRHqC.YjE2wtb2(i22 | 1);
                                    int YjE2wtb210 = PoseTrack_m6rBuRHqC.YjE2wtb2(DataModel_i21);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb29, YjE2wtb210);
                                    break;
                                default:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb211 = PoseTrack_m6rBuRHqC.YjE2wtb2(i22 | 1);
                                    int YjE2wtb212 = PoseTrack_m6rBuRHqC.YjE2wtb2(DataModel_i21);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb211, YjE2wtb212);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    return;
                }
                return;
            }
            byte Ads_b = 0;
            a9wpCYS3.rinpGNjq6(-1363091722);
            a9wpCYS3.VqSO4Lt(false);
            if (EffectDef_kpF3wsvz.efpUr(str6, "lens_flare")) {
                a9wpCYS3.rinpGNjq6(-1338696737);
                int i20 = i11 >> 9;
                int DataModel_i21 = ((i11 >> 6) & 1008) | (i20 & 7168) | (i20 & 57344) | (i20 & 458752) | (i20 & 3670016);
                int i22 = i15 << 21;
                EffectDef_mkhcLAB.VqSO4Lt(hyAptSK.f6rOkeW, list2, list3, list4, obj, dlg4i, j, j2, dlg4i2, Ads_z, oeH2scV0n2, a9wpCYS3, DataModel_i21 | (i22 & 29360128) | (i22 & 234881024) | ((i15 << 18) & 1879048192), (i15 >> 12) & 14);
                a9wpCYS3.VqSO4Lt(false);
                d1j8kzvbl v1apS2 = a9wpCYS3.v1apS();
                if (v1apS2 != null) {
                    final int i23 = 4;
                    v1apS2.ul9uLJUM = new HZG6iE9() { // from class: X8qHcnF
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj5, Object obj6) {
                            int i202 = i23;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int i212 = i2;
                            int i222 = i;
                            switch (i202) {
                                case 0:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb2, YjE2wtb22);
                                    break;
                                case 1:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb24 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb23, YjE2wtb24);
                                    break;
                                case 2:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb25 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb26 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb25, YjE2wtb26);
                                    break;
                                case 3:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb27 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb28 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb27, YjE2wtb28);
                                    break;
                                case 4:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb29 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb210 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb29, YjE2wtb210);
                                    break;
                                default:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb211 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb212 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb211, YjE2wtb212);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    return;
                }
                return;
            }
            a9wpCYS3.rinpGNjq6(-1363091722);
            a9wpCYS3.VqSO4Lt(false);
            List list11 = PoseTrack_nNYZkbiv.f6rOkeW;
            str6.getClass();
            if (str6.equals("spot_exposure") || str6.equals("gradient_exposure")) {
                int i24 = i11;
                a9wpCYS3.rinpGNjq6(-1338361441);
                int i25 = i24 >> 15;
                int i26 = (i24 & 14) | ((i24 >> 6) & Token.DOT) | (i25 & 896) | (i25 & 7168) | (i25 & 57344) | ((i15 << 15) & 458752);
                int i27 = i15 << 9;
                GLRender_Nah0nt.whjgU(hyAptSK, list2, obj, dlg4i, j, j2, Ads_z, oeH2scV0n2, a9wpCYS3, i26 | (i27 & 3670016) | (i27 & 29360128));
                a9wpCYS3.VqSO4Lt(false);
                d1j8kzvbl v1apS3 = a9wpCYS3.v1apS();
                if (v1apS3 != null) {
                    final int i28 = 5;
                    v1apS3.ul9uLJUM = new HZG6iE9() { // from class: X8qHcnF
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj5, Object obj6) {
                            int i202 = i28;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int i212 = i2;
                            int i222 = i;
                            switch (i202) {
                                case 0:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb2, YjE2wtb22);
                                    break;
                                case 1:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb24 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb23, YjE2wtb24);
                                    break;
                                case 2:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb25 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb26 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb25, YjE2wtb26);
                                    break;
                                case 3:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb27 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb28 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb27, YjE2wtb28);
                                    break;
                                case 4:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb29 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb210 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb29, YjE2wtb210);
                                    break;
                                default:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb211 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb212 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb211, YjE2wtb212);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    return;
                }
                return;
            }
            a9wpCYS3.rinpGNjq6(-1363091722);
            a9wpCYS3.VqSO4Lt(false);
            if (EffectDef_kpF3wsvz.efpUr(str6, "color_balance_hls")) {
                a9wpCYS3.rinpGNjq6(-1338132723);
                int i29 = i11 >> 15;
                EffectDef_dw.UgSSdblux(hyAptSK.f6rOkeW, list2, obj, dlg4i, j, j2, a9wpCYS3, ((i11 >> 6) & Token.DOT) | (i29 & 896) | (i29 & 7168) | (i29 & 57344) | ((i15 << 15) & 458752));
                a9wpCYS3.VqSO4Lt(false);
                d1j8kzvbl v1apS4 = a9wpCYS3.v1apS();
                if (v1apS4 != null) {
                    final int i30 = 0;
                    v1apS4.ul9uLJUM = new HZG6iE9() { // from class: X8qHcnF
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj5, Object obj6) {
                            int i202 = i30;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int i212 = i2;
                            int i222 = i;
                            switch (i202) {
                                case 0:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb2, YjE2wtb22);
                                    break;
                                case 1:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb24 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb23, YjE2wtb24);
                                    break;
                                case 2:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb25 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb26 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb25, YjE2wtb26);
                                    break;
                                case 3:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb27 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb28 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb27, YjE2wtb28);
                                    break;
                                case 4:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb29 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb210 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb29, YjE2wtb210);
                                    break;
                                default:
                                    ((Integer) obj6).intValue();
                                    int YjE2wtb211 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                    int YjE2wtb212 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                    EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb211, YjE2wtb212);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    return;
                }
                return;
            }
            a9wpCYS3.rinpGNjq6(-1363091722);
            a9wpCYS3.VqSO4Lt(false);
            boolean efpUr = EffectDef_kpF3wsvz.efpUr(str6, "twitch");
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            int i31 = 3;
            if (efpUr) {
                List list12 = rU4Rk7QB.f6rOkeW;
                if (rU4Rk7QB.f6rOkeW(map3)) {
                    a9wpCYS3.rinpGNjq6(-1337878864);
                    xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
                    uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(i31, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS3, 6);
                    int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, UgSSdblux2);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS3.WfEYtijf();
                    if (a9wpCYS3.w1oFEcp8) {
                        a9wpCYS3.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS3.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW2);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH);
                    whjgU3.getClass();
                    UgSSdblux(whjgU3.rj2oTU, clntcv2m3.dsD3V7z53(), dlg4i2, a9wpCYS3, (i15 << 3) & 896);
                    int i32 = i11 >> 6;
                    int i33 = (i11 & 14) | (i32 & Token.DOT) | (i32 & 896);
                    int i34 = i11 >> 12;
                    EffectDef_IbZHUkiv.HFMOOd6dn(hyAptSK, list2, list3, obj, dlg4i, j, j2, a9wpCYS3, i33 | (i34 & 7168) | (i34 & 57344) | (i34 & 458752) | ((i15 << 18) & 3670016));
                    a9wpCYS3.VqSO4Lt(true);
                    a9wpCYS3.VqSO4Lt(false);
                    d1j8kzvbl v1apS5 = a9wpCYS3.v1apS();
                    if (v1apS5 != null) {
                        final int i35 = 1;
                        v1apS5.ul9uLJUM = new HZG6iE9() { // from class: X8qHcnF
                            @Override // defpackage.HZG6iE9
                            public final Object invoke(Object obj5, Object obj6) {
                                int i202 = i35;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                int i212 = i2;
                                int i222 = i;
                                switch (i202) {
                                    case 0:
                                        ((Integer) obj6).intValue();
                                        int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                        int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                        EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb2, YjE2wtb22);
                                        break;
                                    case 1:
                                        ((Integer) obj6).intValue();
                                        int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                        int YjE2wtb24 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                        EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb23, YjE2wtb24);
                                        break;
                                    case 2:
                                        ((Integer) obj6).intValue();
                                        int YjE2wtb25 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                        int YjE2wtb26 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                        EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb25, YjE2wtb26);
                                        break;
                                    case 3:
                                        ((Integer) obj6).intValue();
                                        int YjE2wtb27 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                        int YjE2wtb28 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                        EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb27, YjE2wtb28);
                                        break;
                                    case 4:
                                        ((Integer) obj6).intValue();
                                        int YjE2wtb29 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                        int YjE2wtb210 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                        EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb29, YjE2wtb210);
                                        break;
                                    default:
                                        ((Integer) obj6).intValue();
                                        int YjE2wtb211 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                                        int YjE2wtb212 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                                        EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj5, YjE2wtb211, YjE2wtb212);
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                        return;
                    }
                    return;
                }
            }
            List<DzgBfVgY> list13 = list2;
            a9wpCYS3.rinpGNjq6(-1363091722);
            a9wpCYS3.VqSO4Lt(false);
            if (EffectDef_kpF3wsvz.efpUr(str6, "mirror")) {
                Iterator it3 = list13.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        obj4 = null;
                        break;
                    }
                    obj4 = it3.next();
                    Object key = ((DzgBfVgY) obj4).getKey();
                    str5.getClass();
                    if (EffectDef_kpF3wsvz.efpUr(key, "fx:" + str5 + ":mode")) {
                        break;
                    }
                }
                DzgBfVgY dzgBfVgY = (DzgBfVgY) obj4;
                if ((dzgBfVgY != null ? dzgBfVgY.ETXmI(j) : 0) > 0) {
                    z2 = true;
                    if (z2) {
                        iterable = u3kuG.ADIKda;
                    } else {
                        List<String> w1oFEcp8 = oq9Xze3p.w1oFEcp8("centerX", "centerY", "angle");
                        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(w1oFEcp8, 10));
                        for (String str7 : w1oFEcp8) {
                            StringBuilder VqSO4Lt = v9PYFr2V.VqSO4Lt(str5, str7, "fx:", str5, ":");
                            VqSO4Lt.append(str7);
                            arrayList2.add(VqSO4Lt.toString());
                        }
                        iterable = BVWVeKmIb.veVFw0SX(arrayList2);
                    }
                    String y4idVZE = clntcv2m3.y4idVZE();
                    list13.getClass();
                    y4idVZE.getClass();
                    if (EffectDef_kpF3wsvz.efpUr(str6, "repeater_data")) {
                        iterable2 = iterable;
                        obj2 = "twitch";
                        z3 = z2;
                    } else {
                        Float f2 = (Float) map3.get("header");
                        boolean z9 = (f2 != null ? f2.floatValue() : 1.0f) >= 0.5f;
                        pv pvVar = vjHMP.f6rOkeW;
                        iterable2 = iterable;
                        ArrayList UwABhz = BVWVeKmIb.UwABhz(vjHMP.ul9uLJUM(vjHMP.l844Z(hyAptSK.l844Z), z9).f6rOkeW, Timeline_xc1.LjzdkTaiR(y4idVZE));
                        obj2 = "twitch";
                        yLL1s yll1s = new yLL1s(1, 4, 1);
                        z3 = z2;
                        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
                        Iterator it4 = yll1s.iterator();
                        while (true) {
                            vga4y9f vga4y9fVar = (vga4y9f) it4;
                            if (!vga4y9fVar.QVd7WzeM) {
                                break;
                            }
                            Iterator it5 = it4;
                            String str8 = "m" + vga4y9fVar.nextInt() + "Column";
                            str5.getClass();
                            arrayList3.add("fx:" + str5 + ":" + str8);
                            it4 = it5;
                        }
                        Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList3);
                        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list13, 10));
                        for (DzgBfVgY dzgBfVgY2 : list13) {
                            Set set = veVFw0SX;
                            if (BVWVeKmIb.IlzY9q(veVFw0SX, dzgBfVgY2.getKey())) {
                                dzgBfVgY2 = new wCsRb(dzgBfVgY2, UwABhz, 0);
                            }
                            arrayList4.add(dzgBfVgY2);
                            veVFw0SX = set;
                        }
                        list13 = arrayList4;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj5 : list13) {
                        if (!BVWVeKmIb.IlzY9q(iterable2, ((DzgBfVgY) obj5).getKey())) {
                            arrayList5.add(obj5);
                        }
                    }
                    List list14 = EffectDef_X5eGk7w.f6rOkeW;
                    whjgU2 = EffectDef_X5eGk7w.whjgU(str6);
                    if (whjgU2 != null && ((list9 = whjgU2.ul9uLJUM) == null || !list9.isEmpty())) {
                        it2 = list9.iterator();
                        while (it2.hasNext()) {
                            if (((uPO8W) it2.next()).pCMOplmOO != null) {
                                int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list9, 10));
                                if (ABtCvv < 16) {
                                    ABtCvv = 16;
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                                for (uPO8W upo8w : list9) {
                                    String str9 = upo8w.f6rOkeW;
                                    StringBuilder VqSO4Lt2 = v9PYFr2V.VqSO4Lt(str5, str9, "fx:", str5, ":");
                                    VqSO4Lt2.append(str9);
                                    linkedHashMap.put(VqSO4Lt2.toString(), upo8w.pCMOplmOO);
                                }
                                ArrayList arrayList6 = new ArrayList();
                                ArrayList arrayList7 = new ArrayList();
                                int size3 = arrayList5.size();
                                int i36 = 0;
                                String str10 = null;
                                while (i36 < size3) {
                                    Object obj6 = arrayList5.get(i36);
                                    i36++;
                                    DzgBfVgY dzgBfVgY3 = (DzgBfVgY) obj6;
                                    int i37 = size3;
                                    String str11 = (String) linkedHashMap.get(dzgBfVgY3.getKey());
                                    if (arrayList7.isEmpty() || EffectDef_kpF3wsvz.efpUr(str11, str10)) {
                                        str3 = str11;
                                    } else {
                                        str3 = str11;
                                        arrayList6.add(new DataModel_yluye(str10, arrayList7));
                                        arrayList7 = new ArrayList();
                                    }
                                    arrayList7.add(dzgBfVgY3);
                                    size3 = i37;
                                    str10 = str3;
                                }
                                if (!arrayList7.isEmpty()) {
                                    arrayList6.add(new DataModel_yluye(str10, arrayList7));
                                }
                                LjzdkTaiR = arrayList6;
                                list6 = null;
                                ArrayList arrayList8 = new ArrayList();
                                it = LjzdkTaiR.iterator();
                                while (it.hasNext()) {
                                    String str12 = (String) ((DataModel_yluye) it.next()).ADIKda;
                                    if (str12 != null) {
                                        arrayList8.add(str12);
                                    }
                                }
                                Set veVFw0SX2 = BVWVeKmIb.veVFw0SX(arrayList8);
                                ArrayList arrayList9 = new ArrayList();
                                for (Object obj7 : list4) {
                                    String str13 = ((vvBYCvMfL) obj7).whjgU;
                                    if (str13 == null || !veVFw0SX2.contains(str13)) {
                                        arrayList9.add(obj7);
                                    }
                                }
                                xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
                                uTZMx f6rOkeW3 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS3, 6);
                                hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                                SLvc5Mh yzolvGg3 = a9wpCYS3.yzolvGg();
                                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, UgSSdblux3);
                                msyZfDThs.whjgU.getClass();
                                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                                a9wpCYS3.WfEYtijf();
                                if (a9wpCYS3.w1oFEcp8) {
                                    a9wpCYS3.ETXmI(kJ6awnFR52);
                                } else {
                                    a9wpCYS3.tbvUv();
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW3);
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg3);
                                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                                if (!a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi2);
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH2);
                                int i38 = i11 & 14;
                                EffectDef_s4NUsDJA4.whjgU(hyAptSK, list, oeH2scV0n, a9wpCYS3, i11 & 1022);
                                if (EffectDef_kpF3wsvz.efpUr(str6, "repeater_data")) {
                                    a9wpCYS3.rinpGNjq6(-583849169);
                                    int i39 = i38 | ((i11 >> 6) & Token.DOT) | ((i11 >> 21) & 896) | ((i15 << 3) & 7168);
                                    i3 = i11;
                                    a9wpCYS2 = a9wpCYS3;
                                    clntcv2m = clntcv2m3;
                                    i4 = i15;
                                    i5 = -610754100;
                                    EffectDef_ts0.rGxYDgGQl(hyAptSK, list2, j, dlg4i3, a9wpCYS2, i39);
                                    Ads_z4 = false;
                                } else {
                                    i3 = i11;
                                    a9wpCYS2 = a9wpCYS3;
                                    clntcv2m = clntcv2m3;
                                    i4 = i15;
                                    Ads_z4 = false;
                                    i5 = -610754100;
                                    a9wpCYS2.rinpGNjq6(-610754100);
                                }
                                a9wpCYS2.VqSO4Lt(Ads_z4);
                                if (!EffectDef_kpF3wsvz.efpUr(str6, "transform") && !EffectDef_kpF3wsvz.efpUr(str6, "point_control")) {
                                    Set set2 = OxPs1.f6rOkeW;
                                    if (!OxPs1.whjgU(str5, list)) {
                                        if (EffectDef_kpF3wsvz.efpUr(str6, "wave_warp")) {
                                            Set set3 = rKt2MeGtV.f6rOkeW;
                                            map3.getClass();
                                            Float f3 = (Float) map3.get("taper");
                                            if (f3 == null) {
                                                for (uPO8W upo8w2 : rKt2MeGtV.whjgU) {
                                                    if (EffectDef_kpF3wsvz.efpUr(upo8w2.f6rOkeW, "taper")) {
                                                        f = upo8w2.ezDzCv6;
                                                    }
                                                }
                                                MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
                                                return;
                                            }
                                            f = f3.floatValue();
                                            int JYycKj = ModelVideoImportPipeline.JYycKj(f);
                                            Integer num = Integer.valueOf(JYycKj);
                                            if (!rKt2MeGtV.f6rOkeW.contains(Integer.valueOf(JYycKj))) {
                                                num = list6;
                                            }
                                        }
                                        a9wpCYS2.rinpGNjq6(i5);
                                        a9wpCYS2.VqSO4Lt(false);
                                        ag92vGOx1 = ag92vGOx12;
                                        obj3 = obj2;
                                        obpsH = whjgU3;
                                        z5 = true;
                                        map2 = map3;
                                        i6 = i5;
                                        a9wpCYS3 = a9wpCYS2;
                                        if (z3) {
                                            a9wpCYS3.rinpGNjq6(-850091208);
                                            ModelVideoImportPipeline.HFMOOd6dn(hyAptSK, list2, j, dlg4i, a9wpCYS3, i38 | ((i3 >> 6) & Token.DOT) | ((i3 >> 21) & 896) | ((i3 >> 15) & 7168));
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                            a9wpCYS3.rinpGNjq6(i6);
                                        }
                                        a9wpCYS3.VqSO4Lt(z6);
                                        if (EffectDef_kpF3wsvz.efpUr(str6, "depth_map")) {
                                            int i40 = i6;
                                            z7 = z6;
                                            i7 = i40;
                                            list7 = list6;
                                            clntcv2m2 = clntcv2m;
                                            str = str6;
                                            arrayList = arrayList9;
                                            Ads_i8 = 10;
                                            a9wpCYS3.rinpGNjq6(i7);
                                        } else {
                                            a9wpCYS3.rinpGNjq6(-582677276);
                                            ObpsH obpsH3 = rpXZIMGXG.f6rOkeW;
                                            String hI510bb = clntcv2m.hI510bb(rpXZIMGXG.whjgU(map2) ? "Estimates depth from the picture itself — a photo, a video, anything on the layer: white Net_is near, black Net_is far. Realtime follows a playing video and every seek at once; Detailed Net_is finer but takes a few seconds per frame, and the export waits for each one." : "Shows how far 3D layers stand from the camera. With Auto Range the nearest surface Net_is white and farther ones darker; a frame with only one depth (a 2D layer, or one 3D layer facing the camera) uses Near and Far. 3D models and Scene 3D count as one depth.");
                                            DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
                                            list7 = list6;
                                            clntcv2m2 = clntcv2m;
                                            arrayList = arrayList9;
                                            str = str6;
                                            Ads_i8 = 10;
                                            PoseTrack_SOH0xex.whjgU(hI510bb, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(15), 0, false, 0, 0, null, null, a9wpCYS, 24960, 48, 260074);
                                            a9wpCYS3 = a9wpCYS;
                                            if (rpXZIMGXG.whjgU(map2)) {
                                                a9wpCYS3.rinpGNjq6(-850061940);
                                                z7 = false;
                                                ADIKda(0, a9wpCYS3);
                                                a9wpCYS3.VqSO4Lt(false);
                                                i7 = -610754100;
                                            } else {
                                                i7 = -610754100;
                                                z7 = false;
                                                a9wpCYS3.rinpGNjq6(-610754100);
                                                a9wpCYS3.VqSO4Lt(false);
                                            }
                                        }
                                        a9wpCYS3.VqSO4Lt(z7);
                                        obpsH2 = obpsH;
                                        if (obpsH2 != null || (list8 = obpsH2.rj2oTU) == null || list8.isEmpty()) {
                                            list8 = list7;
                                        }
                                        if (list8 != null) {
                                            a9wpCYS3.rinpGNjq6(-581867092);
                                            a9wpCYS3.VqSO4Lt(z7);
                                        } else {
                                            a9wpCYS3.rinpGNjq6(-581867091);
                                            UgSSdblux(list8, clntcv2m2.dsD3V7z53(), dlg4i2, a9wpCYS3, (i4 << 3) & 896);
                                            a9wpCYS3.VqSO4Lt(z7);
                                        }
                                        if (map.isEmpty()) {
                                            a9wpCYS3.rinpGNjq6(-581482350);
                                            int i41 = i3 >> 15;
                                            EffectDef_IbZHUkiv.l844Z(map, j, obj, dlg4i, j2, null, a9wpCYS3, (i41 & 7168) | (i41 & 14) | ((i3 >> 24) & Token.DOT) | (i41 & 896) | ((i4 << 12) & 57344));
                                        } else {
                                            a9wpCYS3.rinpGNjq6(i7);
                                        }
                                        a9wpCYS3.VqSO4Lt(z7);
                                        a9wpCYS3.rinpGNjq6(-850031049);
                                        size = arrayList.size();
                                        UI_i9 = z7 ? 1 : 0;
                                        while (UI_i9 < size) {
                                            Object obj8 = arrayList.get(UI_i9);
                                            UI_i9++;
                                            EffectDef_t4.f6rOkeW((vvBYCvMfL) obj8, a9wpCYS3, z7 ? 1 : 0);
                                        }
                                        a9wpCYS3.VqSO4Lt(z7);
                                        a9wpCYS3.rinpGNjq6(-850027886);
                                        ArrayList arrayList10 = new ArrayList();
                                        for (Object obj9 : list3) {
                                            Object obj10 = obj3;
                                            String str14 = str;
                                            if (!EffectDef_kpF3wsvz.efpUr(str14, obj10)) {
                                                arrayList10.add(obj9);
                                            }
                                            obj3 = obj10;
                                            str = str14;
                                        }
                                        String str15 = str;
                                        size2 = arrayList10.size();
                                        for (i10 = z7 ? 1 : 0; i10 < size2; i10++) {
                                            PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
                                            whjgU((xVEesW2p7) arrayList10.get(i10), obj, dlg4i, j, j2, a9wpCYS4, ((i3 >> 18) & 8176) | ((i4 << 12) & 57344));
                                            a9wpCYS3 = a9wpCYS4;
                                        }
                                        a9wpCYS3.VqSO4Lt(z7);
                                        a9wpCYS3.rinpGNjq6(-850007587);
                                        for (DataModel_yluye yluyeVar : LjzdkTaiR) {
                                            String str16 = (String) yluyeVar.ADIKda;
                                            List list15 = (List) yluyeVar.AAWjF6fH;
                                            if (str16 != null) {
                                                a9wpCYS3.rinpGNjq6(366919654);
                                                String hI510bb2 = clntcv2m2.hI510bb(str16);
                                                DataModel_V5wTnZ v5wTnZ2 = XcKdE5p6S.f6rOkeW;
                                                str2 = str15;
                                                String str17 = str16;
                                                PoseTrack_SOH0xex.whjgU(hI510bb2, MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, TimelineKeyframeEngine.ezDzCv6, 4.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(Ads_i8), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597872, 0, 262056);
                                                a9wpCYS3 = a9wpCYS;
                                                ArrayList arrayList11 = new ArrayList();
                                                for (Object obj11 : list4) {
                                                    String str18 = str17;
                                                    if (EffectDef_kpF3wsvz.efpUr(((vvBYCvMfL) obj11).whjgU, str18)) {
                                                        arrayList11.add(obj11);
                                                    }
                                                    str17 = str18;
                                                }
                                                int size4 = arrayList11.size();
                                                int i42 = 0;
                                                while (i42 < size4) {
                                                    Object obj12 = arrayList11.get(i42);
                                                    i42++;
                                                    EffectDef_t4.f6rOkeW((vvBYCvMfL) obj12, a9wpCYS3, 0);
                                                }
                                                z8 = false;
                                            } else {
                                                z8 = z7;
                                                str2 = str15;
                                                a9wpCYS3.rinpGNjq6(336553821);
                                            }
                                            a9wpCYS3.VqSO4Lt(z8);
                                            String str19 = str2;
                                            if (EffectDef_kpF3wsvz.efpUr(str19, "diffusion") || EffectDef_kpF3wsvz.efpUr(str19, "neg_bleach_bypass") || EffectDef_kpF3wsvz.efpUr(str19, "tritone")) {
                                                a9wpCYS3.rinpGNjq6(367583984);
                                                EffectDef_GrA1D9F.ezDzCv6(hyAptSK.f6rOkeW, list15, obj, dlg4i, j, j2, a9wpCYS3, ((i3 >> 15) & 65408) | ((i4 << 15) & 458752));
                                                a9wpCYS3.VqSO4Lt(z8);
                                            } else {
                                                a9wpCYS3.rinpGNjq6(-1927799290);
                                                EffectDef_rFNUJbAal.ul9uLJUM(list15, obj, dlg4i, j, j2, null, 0, null, a9wpCYS, ((i3 >> 18) & 8176) | ((i4 << 12) & 57344), 224);
                                                a9wpCYS3 = a9wpCYS;
                                                a9wpCYS3.VqSO4Lt(z8);
                                            }
                                            z7 = z8;
                                            str15 = str19;
                                        }
                                        a9wpCYS3.VqSO4Lt(z7);
                                        a9wpCYS3.VqSO4Lt(true);
                                    }
                                }
                                int i43 = 0;
                                a9wpCYS2.rinpGNjq6(-583247490);
                                ag92vGOx1 = ag92vGOx12;
                                obj3 = obj2;
                                obpsH = whjgU3;
                                z5 = true;
                                map2 = map3;
                                i6 = i5;
                                EffectDef_q6Jrxn.yzolvGg(oeH2scV0n2, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1627021625, new CTAoyo0FO(clntcv2m, Ads_z, i43), a9wpCYS2), a9wpCYS, ((i4 >> 12) & 14) | 805306368, 510);
                                a9wpCYS3 = a9wpCYS;
                                a9wpCYS3.VqSO4Lt(false);
                                if (z3) {
                                }
                                a9wpCYS3.VqSO4Lt(z6);
                                if (EffectDef_kpF3wsvz.efpUr(str6, "depth_map")) {
                                }
                                a9wpCYS3.VqSO4Lt(z7);
                                obpsH2 = obpsH;
                                if (obpsH2 != null) {
                                }
                                list8 = list7;
                                if (list8 != null) {
                                }
                                if (map.isEmpty()) {
                                }
                                a9wpCYS3.VqSO4Lt(z7);
                                a9wpCYS3.rinpGNjq6(-850031049);
                                size = arrayList.size();
                                UI_i9 = z7 ? 1 : 0;
                                while (UI_i9 < size) {
                                }
                                a9wpCYS3.VqSO4Lt(z7);
                                a9wpCYS3.rinpGNjq6(-850027886);
                                ArrayList arrayList102 = new ArrayList();
                                while (r0.hasNext()) {
                                }
                                String str152 = str;
                                size2 = arrayList102.size();
                                while (i10 < size2) {
                                }
                                a9wpCYS3.VqSO4Lt(z7);
                                a9wpCYS3.rinpGNjq6(-850007587);
                                while (r24.hasNext()) {
                                }
                                a9wpCYS3.VqSO4Lt(z7);
                                a9wpCYS3.VqSO4Lt(true);
                            }
                        }
                    }
                    list6 = null;
                    LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new DataModel_yluye(null, arrayList5));
                    ArrayList arrayList82 = new ArrayList();
                    it = LjzdkTaiR.iterator();
                    while (it.hasNext()) {
                    }
                    Set veVFw0SX22 = BVWVeKmIb.veVFw0SX(arrayList82);
                    ArrayList arrayList92 = new ArrayList();
                    while (r1.hasNext()) {
                    }
                    xxxBs8 UgSSdblux32 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
                    uTZMx f6rOkeW32 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS3, 6);
                    hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                    SLvc5Mh yzolvGg32 = a9wpCYS3.yzolvGg();
                    xxxBs8 hnbcH22 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, UgSSdblux32);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR522 = aeKBw8qF.whjgU;
                    a9wpCYS3.WfEYtijf();
                    if (a9wpCYS3.w1oFEcp8) {
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW32);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg32);
                    PoseTrack_B4nhmkOZi b4nhmkOZi22 = aeKBw8qF.HFMOOd6dn;
                    if (!a9wpCYS3.w1oFEcp8) {
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi22);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH22);
                    int i382 = i11 & 14;
                    EffectDef_s4NUsDJA4.whjgU(hyAptSK, list, oeH2scV0n, a9wpCYS3, i11 & 1022);
                    if (EffectDef_kpF3wsvz.efpUr(str6, "repeater_data")) {
                    }
                    a9wpCYS2.VqSO4Lt(Ads_z4);
                    if (!EffectDef_kpF3wsvz.efpUr(str6, "transform")) {
                        Set set22 = OxPs1.f6rOkeW;
                        if (!OxPs1.whjgU(str5, list)) {
                        }
                    }
                    int i432 = 0;
                    a9wpCYS2.rinpGNjq6(-583247490);
                    ag92vGOx1 = ag92vGOx12;
                    obj3 = obj2;
                    obpsH = whjgU3;
                    z5 = true;
                    map2 = map3;
                    i6 = i5;
                    EffectDef_q6Jrxn.yzolvGg(oeH2scV0n2, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1627021625, new CTAoyo0FO(clntcv2m, Ads_z, i432), a9wpCYS2), a9wpCYS, ((i4 >> 12) & 14) | 805306368, 510);
                    a9wpCYS3 = a9wpCYS;
                    a9wpCYS3.VqSO4Lt(false);
                    if (z3) {
                    }
                    a9wpCYS3.VqSO4Lt(z6);
                    if (EffectDef_kpF3wsvz.efpUr(str6, "depth_map")) {
                    }
                    a9wpCYS3.VqSO4Lt(z7);
                    obpsH2 = obpsH;
                    if (obpsH2 != null) {
                    }
                    list8 = list7;
                    if (list8 != null) {
                    }
                    if (map.isEmpty()) {
                    }
                    a9wpCYS3.VqSO4Lt(z7);
                    a9wpCYS3.rinpGNjq6(-850031049);
                    size = arrayList.size();
                    UI_i9 = z7 ? 1 : 0;
                    while (UI_i9 < size) {
                    }
                    a9wpCYS3.VqSO4Lt(z7);
                    a9wpCYS3.rinpGNjq6(-850027886);
                    ArrayList arrayList1022 = new ArrayList();
                    while (r0.hasNext()) {
                    }
                    String str1522 = str;
                    size2 = arrayList1022.size();
                    while (i10 < size2) {
                    }
                    a9wpCYS3.VqSO4Lt(z7);
                    a9wpCYS3.rinpGNjq6(-850007587);
                    while (r24.hasNext()) {
                    }
                    a9wpCYS3.VqSO4Lt(z7);
                    a9wpCYS3.VqSO4Lt(true);
                }
            }
            z2 = false;
            if (z2) {
            }
            String y4idVZE2 = clntcv2m3.y4idVZE();
            list13.getClass();
            y4idVZE2.getClass();
            if (EffectDef_kpF3wsvz.efpUr(str6, "repeater_data")) {
            }
            ArrayList arrayList52 = new ArrayList();
            while (r0.hasNext()) {
            }
            List list142 = EffectDef_X5eGk7w.f6rOkeW;
            whjgU2 = EffectDef_X5eGk7w.whjgU(str6);
            if (whjgU2 != null) {
                it2 = list9.iterator();
                while (it2.hasNext()) {
                }
            }
            list6 = null;
            LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new DataModel_yluye(null, arrayList52));
            ArrayList arrayList822 = new ArrayList();
            it = LjzdkTaiR.iterator();
            while (it.hasNext()) {
            }
            Set veVFw0SX222 = BVWVeKmIb.veVFw0SX(arrayList822);
            ArrayList arrayList922 = new ArrayList();
            while (r1.hasNext()) {
            }
            xxxBs8 UgSSdblux322 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
            uTZMx f6rOkeW322 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS3, 6);
            hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg322 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH222 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, UgSSdblux322);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5222 = aeKBw8qF.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW322);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg322);
            PoseTrack_B4nhmkOZi b4nhmkOZi222 = aeKBw8qF.HFMOOd6dn;
            if (!a9wpCYS3.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi222);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH222);
            int i3822 = i11 & 14;
            EffectDef_s4NUsDJA4.whjgU(hyAptSK, list, oeH2scV0n, a9wpCYS3, i11 & 1022);
            if (EffectDef_kpF3wsvz.efpUr(str6, "repeater_data")) {
            }
            a9wpCYS2.VqSO4Lt(Ads_z4);
            if (!EffectDef_kpF3wsvz.efpUr(str6, "transform")) {
            }
            int i4322 = 0;
            a9wpCYS2.rinpGNjq6(-583247490);
            ag92vGOx1 = ag92vGOx12;
            obj3 = obj2;
            obpsH = whjgU3;
            z5 = true;
            map2 = map3;
            i6 = i5;
            EffectDef_q6Jrxn.yzolvGg(oeH2scV0n2, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1627021625, new CTAoyo0FO(clntcv2m, Ads_z, i4322), a9wpCYS2), a9wpCYS, ((i4 >> 12) & 14) | 805306368, 510);
            a9wpCYS3 = a9wpCYS;
            a9wpCYS3.VqSO4Lt(false);
            if (z3) {
            }
            a9wpCYS3.VqSO4Lt(z6);
            if (EffectDef_kpF3wsvz.efpUr(str6, "depth_map")) {
            }
            a9wpCYS3.VqSO4Lt(z7);
            obpsH2 = obpsH;
            if (obpsH2 != null) {
            }
            list8 = list7;
            if (list8 != null) {
            }
            if (map.isEmpty()) {
            }
            a9wpCYS3.VqSO4Lt(z7);
            a9wpCYS3.rinpGNjq6(-850031049);
            size = arrayList.size();
            UI_i9 = z7 ? 1 : 0;
            while (UI_i9 < size) {
            }
            a9wpCYS3.VqSO4Lt(z7);
            a9wpCYS3.rinpGNjq6(-850027886);
            ArrayList arrayList10222 = new ArrayList();
            while (r0.hasNext()) {
            }
            String str15222 = str;
            size2 = arrayList10222.size();
            while (i10 < size2) {
            }
            a9wpCYS3.VqSO4Lt(z7);
            a9wpCYS3.rinpGNjq6(-850007587);
            while (r24.hasNext()) {
            }
            a9wpCYS3.VqSO4Lt(z7);
            a9wpCYS3.VqSO4Lt(true);
        } else {
            a9wpCYS3.VIhQS3();
        }
        d1j8kzvbl v1apS6 = a9wpCYS3.v1apS();
        if (v1apS6 != null) {
            final int i44 = 2;
            v1apS6.ul9uLJUM = new HZG6iE9() { // from class: X8qHcnF
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj52, Object obj62) {
                    int i202 = i44;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    int i212 = i2;
                    int i222 = i;
                    switch (i202) {
                        case 0:
                            ((Integer) obj62).intValue();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                            EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj52, YjE2wtb2, YjE2wtb22);
                            break;
                        case 1:
                            ((Integer) obj62).intValue();
                            int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                            int YjE2wtb24 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                            EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj52, YjE2wtb23, YjE2wtb24);
                            break;
                        case 2:
                            ((Integer) obj62).intValue();
                            int YjE2wtb25 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                            int YjE2wtb26 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                            EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj52, YjE2wtb25, YjE2wtb26);
                            break;
                        case 3:
                            ((Integer) obj62).intValue();
                            int YjE2wtb27 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                            int YjE2wtb28 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                            EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj52, YjE2wtb27, YjE2wtb28);
                            break;
                        case 4:
                            ((Integer) obj62).intValue();
                            int YjE2wtb29 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                            int YjE2wtb210 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                            EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj52, YjE2wtb29, YjE2wtb210);
                            break;
                        default:
                            ((Integer) obj62).intValue();
                            int YjE2wtb211 = PoseTrack_m6rBuRHqC.YjE2wtb2(i222 | 1);
                            int YjE2wtb212 = PoseTrack_m6rBuRHqC.YjE2wtb2(i212);
                            EffectDef_lr.pCMOplmOO(hyAptSK, list, oeH2scV0n, list2, list3, map, list4, obj, dlg4i, j, j2, dlg4i2, dlg4i3, Ads_z, oeH2scV0n2, (PoseTrack_A9wpCYS) obj52, YjE2wtb211, YjE2wtb212);
                            break;
                    }
                    return rHta768t;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v3, types: [iSrlW8ZYG] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public static S0HUl qLct9R1Ik(xIoW1C xiow1c, long j, List list) {
        QoGMi qoGMi;
        Iterator it;
        long j2;
        ArrayList arrayList;
        ArrayList arrayList2;
        List list2;
        List list3;
        xiow1c.getClass();
        list.getClass();
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                eCD0vO1o ecd0vo1o = ((wrznDVW) it2.next()).VqSO4Lt;
                if (ecd0vo1o != null && (list3 = ecd0vo1o.f6rOkeW) != null && (!list3.isEmpty())) {
                    qoGMi = new QoGMi(list);
                    break;
                }
            }
        }
        qoGMi = null;
        int i = xiow1c.f6rOkeW;
        int i2 = xiow1c.whjgU;
        int i3 = 10;
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it3 = list.iterator();
        int i4 = 0;
        while (it3.hasNext()) {
            Object next = it3.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            wrznDVW wrzndvw = (wrznDVW) next;
            k2Ltq f6rOkeW2 = wrzndvw.f6rOkeW();
            String str = wrzndvw.f6rOkeW;
            String ul9uLJUM2 = pE6DD.ul9uLJUM(wrzndvw);
            long j3 = wrzndvw.pCMOplmOO;
            ArrayList arrayList4 = arrayList3;
            long ezDzCv62 = wrzndvw.ezDzCv6(j);
            float whjgU2 = f6rOkeW2.whjgU();
            float f6rOkeW3 = f6rOkeW2.f6rOkeW();
            String str2 = wrzndvw.QVd7WzeM;
            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
            yNf4kkN ynf4kkn = bR5hKZl9 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl9 : null;
            String str3 = ynf4kkn != null ? ynf4kkn.f6rOkeW : null;
            ib3rYY ib3ryy = wrzndvw.K9OlLG;
            if (ib3ryy == null || (list2 = ib3ryy.pCMOplmOO) == null) {
                it = it3;
                j2 = j3;
                arrayList = null;
            } else {
                it = it3;
                arrayList = new ArrayList(vughN.nRQYckxJL(list2, i3));
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    u6rhnCywH u6rhncywh = (u6rhnCywH) it4.next();
                    arrayList.add(new T0fXqus9l(u6rhncywh.f6rOkeW, u6rhncywh.whjgU, u6rhncywh.UgSSdblux, u6rhncywh.HFMOOd6dn));
                    it4 = it4;
                    j3 = j3;
                }
                j2 = j3;
            }
            ArrayList arrayList5 = iSrlW8ZYG.ADIKda;
            if (arrayList == null) {
                arrayList = arrayList5;
            }
            if (qoGMi != null) {
                ArrayList Nz1TwXGk = EffectDef_sTjtLM2WD.Nz1TwXGk(qoGMi, wrzndvw);
                arrayList2 = new ArrayList(vughN.nRQYckxJL(Nz1TwXGk, 10));
                int size = Nz1TwXGk.size();
                int i6 = 0;
                arrayList5 = arrayList5;
                while (i6 < size) {
                    Object obj = Nz1TwXGk.get(i6);
                    i6++;
                    DataModel_yluye yluyeVar = (DataModel_yluye) obj;
                    Object obj2 = arrayList5;
                    wrznDVW wrzndvw2 = (wrznDVW) yluyeVar.ADIKda;
                    fGWhN fgwhn = (fGWhN) yluyeVar.AAWjF6fH;
                    arrayList2.add(new cOhUU(wrzndvw2.f6rOkeW, fgwhn.f6rOkeW, fgwhn.whjgU, fgwhn.l844Z, fgwhn.ezDzCv6, fgwhn.ul9uLJUM, fgwhn.pCMOplmOO));
                    arrayList5 = obj2;
                }
            } else {
                arrayList2 = null;
            }
            arrayList3 = arrayList4;
            arrayList3.add(new o9bWH9am(str, ul9uLJUM2, i5, j2, ezDzCv62, whjgU2, f6rOkeW3, str2, str3, arrayList, arrayList2 == null ? arrayList5 : arrayList2));
            i4 = i5;
            it3 = it;
            i3 = 10;
        }
        return new S0HUl("Composition", i, i2, j, arrayList3);
    }

    public static float rDKpR1(HsZSY hsZSY, float f, float f2) {
        return f2 <= TimelineKeyframeEngine.ezDzCv6 ? TimelineKeyframeEngine.ezDzCv6 : !hsZSY.ezDzCv6 ? EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, f2) : EffectDef_p54LN8d.j8bBm6Bc(f - (((float) Math.floor(f / f2)) * f2), TimelineKeyframeEngine.ezDzCv6, f2);
    }

    public static AQxJ86p36 rGxYDgGQl(byte[] bArr) {
        int WfEYtijf;
        int intValue;
        Integer valueOf = (bArr.length >= 20 && EffectDef_s4.WfEYtijf(0, bArr) == 1179937895 && EffectDef_s4.WfEYtijf(16, bArr) == 1313821514 && (WfEYtijf = EffectDef_s4.WfEYtijf(12, bArr)) > 0 && WfEYtijf <= 67108864) ? Integer.valueOf(WfEYtijf + 20) : null;
        if (valueOf == null || bArr.length < (intValue = valueOf.intValue())) {
            return null;
        }
        return O6GpiiET(new Gs0LuPN(T2AXuk0.Nz1TwXGk(20, intValue, 4, bArr)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
    
        r0.add(java.lang.Long.valueOf(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0044, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        r8 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        r2 = UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0018, code lost:
    
        if (r2 < 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x001b, code lost:
    
        UI_r6 = r2 + 1;
        r2 = r2 * 1000.0d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0024, code lost:
    
        if (r14 >= 1) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0026, code lost:
    
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0029, code lost:
    
        r2 = (long) java.lang.Math.floor((r2 / r8) + 0.5d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0035, code lost:
    
        if (r2 >= r12) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (r2 < r10) goto L14;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0042 -> B:3:0x001b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList rj2oTU(long j, long j2, int i) {
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i, 1, 240);
        ArrayList arrayList = new ArrayList();
        long j3 = ((Nz1TwXGk * j) / 1000) - 1;
        long j4 = 0;
    }

    public static final PKZt48 u7AVZt5() {
        PKZt48 pKZt48 = yzolvGg;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.HorizontalRule", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(4.0f, 11.0f));
        arrayList.add(new HjjZ8(16.0f));
        arrayList.add(new pcf73e(2.0f));
        arrayList.add(new HjjZ8(-16.0f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 1, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        yzolvGg = whjgU2;
        return whjgU2;
    }

    public static float udFZ2CUi(yNf4kkN ynf4kkn, float f) {
        Set set;
        ynf4kkn.getClass();
        float f2 = ynf4kkn.whjgU * f;
        float NypfFTf = NypfFTf(ynf4kkn, f) + EffectDef_p54LN8d.j8bBm6Bc(0.5f * f2, 2.0f, 512.0f);
        float f3 = TimelineKeyframeEngine.ezDzCv6;
        boolean Ads_z = false;
        float f4 = 0.0f;
        for (Timeline_xsf5Ve8AE xsf5ve8ae : ynf4kkn.LyrUgTu) {
            boolean z2 = xsf5ve8ae.ul9uLJUM;
            OfhZnUJa ofhZnUJa = xsf5ve8ae.HFMOOd6dn;
            if (z2 && xsf5ve8ae.l844Z()) {
                Set set2 = ofhZnUJa.f6rOkeW;
                Set set3 = set2;
                if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                    Iterator it = set3.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            WelpCxzvB welpCxzvB = (WelpCxzvB) it.next();
                            WelpCxzvB.Companion.getClass();
                            set = WelpCxzvB.GLYPH_FX_GROUPS;
                            if (set.contains(welpCxzvB)) {
                                if (set2.contains(WelpCxzvB.BLUR)) {
                                    f4 += Math.max(vnhhF08tq(xsf5ve8ae, ixQaRVkBD.BLUR_X), vnhhF08tq(xsf5ve8ae, ixQaRVkBD.BLUR_Y)) * 1.4f;
                                }
                                if (set2.contains(WelpCxzvB.CHARACTER_OFFSET)) {
                                    Ads_z = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!Ads_z) {
            f2 = 0.0f;
        }
        float f5 = f4 + f2 + NypfFTf;
        L5V0TO3 ezDzCv62 = ynf4kkn.ezDzCv6();
        if (ezDzCv62 != null) {
            float f6 = ezDzCv62.ul9uLJUM;
            if (f6 >= TimelineKeyframeEngine.ezDzCv6) {
                f3 = f6;
            }
            f3 = v9PYFr2V.wG8XtF(f3, f, 1.4f, 1.0f);
        }
        return f5 + f3;
    }

    public static final void ul9uLJUM(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, String str) {
        bcoboemnl.setValue(MediaCodec_L8WylxF6.QVd7WzeM((Set) bcoboemnl.getValue(), str));
        bcoboemnl2.setValue(str);
        bcoboemnl3.setValue(str);
        bcoboemnl4.setValue(Integer.valueOf(((Number) bcoboemnl4.getValue()).intValue() + 1));
    }

    public static String v1apS(byte[] bArr, String str, String str2) {
        byte[] bArr2 = EffectDef_dw.ADIKda;
        byte[] bArr3 = EffectDef_dw.AAWjF6fH;
        String str3 = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(str3)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(str3)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                return H6OWkXZ5h.rGxYDgGQl((Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2, sb);
            }
        }
        return str2;
    }

    public static synchronized AudioManager vm8bbaTX(Context context) {
        synchronized (EffectDef_lr.class) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    f6rOkeW = null;
                }
                AudioManager audioManager = f6rOkeW;
                if (audioManager != null) {
                    return audioManager;
                }
                Looper myLooper = Looper.myLooper();
                if (myLooper != null && myLooper != Looper.getMainLooper()) {
                    p60 p60Var = new p60();
                    EffectDef_r20.rinpGNjq6().execute(new Ads_z71(applicationContext, 27, p60Var));
                    p60Var.whjgU();
                    AudioManager audioManager2 = f6rOkeW;
                    if (audioManager2 != null) {
                        return audioManager2;
                    }
                    throw null;
                }
                AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService("audio");
                f6rOkeW = audioManager3;
                if (audioManager3 != null) {
                    return audioManager3;
                }
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final float vnhhF08tq(Timeline_xsf5Ve8AE xsf5ve8ae, ixQaRVkBD ixqarvkbd) {
        Float valueOf;
        float abs = Math.abs(xsf5ve8ae.whjgU(ixqarvkbd));
        Iterator it = xsf5ve8ae.UgSSdblux(ixqarvkbd).iterator();
        if (it.hasNext()) {
            float abs2 = Math.abs(((AXn6vn2N) it.next()).QVd7WzeM);
            while (it.hasNext()) {
                abs2 = Math.max(abs2, Math.abs(((AXn6vn2N) it.next()).QVd7WzeM));
            }
            valueOf = Float.valueOf(abs2);
        } else {
            valueOf = null;
        }
        return Math.max(abs, valueOf != null ? valueOf.floatValue() : TimelineKeyframeEngine.ezDzCv6);
    }

    public static void w1oFEcp8(dLG4I dlg4i, HZG6iE9 hZG6iE9, String str, long j, long j2, HZG6iE9 hZG6iE92) {
        long j3 = j;
        long j4 = j2;
        List<Object> w1oFEcp8 = oq9Xze3p.w1oFEcp8(H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos.x"), H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos.y"));
        boolean Ads_z = true;
        if (!w1oFEcp8.isEmpty()) {
            Iterator it = w1oFEcp8.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (DepthMeshTextureRenderer.jFnKp(j3, j4, (List) dlg4i.invoke((String) it.next())) == null) {
                        Ads_z = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        boolean z2 = Ads_z;
        for (Object obj : w1oFEcp8) {
            List list = (List) dlg4i.invoke(obj);
            if (z2) {
                AXn6vn2N jFnKp = DepthMeshTextureRenderer.jFnKp(j3, j4, list);
                if (jFnKp != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (!EffectDef_kpF3wsvz.efpUr(((AXn6vn2N) obj2).ADIKda, jFnKp.ADIKda)) {
                            arrayList.add(obj2);
                        }
                    }
                    hZG6iE9.invoke(obj, arrayList);
                }
            } else {
                hZG6iE9.invoke(obj, DepthMeshTextureRenderer.QVd7WzeM(list, j3, ((Number) hZG6iE92.invoke(obj, Long.valueOf(j3))).floatValue(), d24Zke.LINEAR, j4));
            }
            j3 = j;
            j4 = j2;
        }
    }

    public static int wDcZsq(String str) {
        switch (str.hashCode()) {
            case -1995604172:
                return !str.equals("Subtract") ? 0 : 15;
            case -1823822708:
                return !str.equals("Screen") ? 0 : 6;
            case -1071478612:
                return !str.equals("Color Burn") ? 0 : 3;
            case -604381778:
                return !str.equals("Exclusion") ? 0 : 14;
            case -594140929:
                return !str.equals("Terangkan") ? 0 : 5;
            case -573140643:
                return !str.equals("Difference") ? 0 : 13;
            case -420839958:
                return !str.equals("Linear Burn") ? 0 : 4;
            case -159482084:
                return !str.equals("Linear Dodge") ? 0 : 8;
            case -127279647:
                return !str.equals("Luminosity") ? 0 : 20;
            case 72920:
                return !str.equals("Hue") ? 0 : 17;
            case 65290051:
                return !str.equals("Color") ? 0 : 19;
            case 163994017:
                return !str.equals("Hard Light") ? 0 : 11;
            case 247759540:
                return !str.equals("Vivid Light") ? 0 : 12;
            case 344056224:
                return !str.equals("Soft Light") ? 0 : 10;
            case 573365296:
                return !str.equals("Overlay") ? 0 : 9;
            case 718473796:
                return !str.equals("Multiply") ? 0 : 2;
            case 1145556122:
                return !str.equals("Color Dodge") ? 0 : 7;
            case 1762973682:
                return !str.equals("Saturation") ? 0 : 18;
            case 1814013147:
                return !str.equals("Gelapkan") ? 0 : 1;
            case 2047371417:
                return !str.equals("Divide") ? 0 : 16;
            default:
                return 0;
        }
    }

    public static final PKZt48 wG8XtF() {
        PKZt48 pKZt48 = LyrUgTu;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Looks", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(12.0f, 10.0f);
        HFMOOd6dn2.l844Z(-3.86f, TimelineKeyframeEngine.ezDzCv6, -7.0f, 3.14f, -7.0f, 7.0f);
        HFMOOd6dn2.HFMOOd6dn(2.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -2.76f, 2.24f, -5.0f, 5.0f, -5.0f);
        HFMOOd6dn2.ETXmI(5.0f, 2.24f, 5.0f, 5.0f);
        HFMOOd6dn2.HFMOOd6dn(2.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -3.86f, -3.14f, -7.0f, -7.0f, -7.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(12.0f, 6.0f);
        HFMOOd6dn2.ul9uLJUM(5.93f, 6.0f, 1.0f, 10.93f, 1.0f, 17.0f);
        HFMOOd6dn2.HFMOOd6dn(2.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -4.96f, 4.04f, -9.0f, 9.0f, -9.0f);
        HFMOOd6dn2.ETXmI(9.0f, 4.04f, 9.0f, 9.0f);
        HFMOOd6dn2.HFMOOd6dn(2.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -6.07f, -4.93f, -11.0f, -11.0f, -11.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        LyrUgTu = whjgU2;
        return whjgU2;
    }

    public static final BRbRmh4 wZgCypW(Context context) {
        return new BRbRmh4(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0129, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r11.NypfFTf(), java.lang.Integer.valueOf(r14)) == false) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(xVEesW2p7 xveesw2p7, Object obj, dLG4I dlg4i, long j, long j2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        DzgBfVgY dzgBfVgY;
        byte Ads_b;
        xxxBs8 xxxbs8;
        ?? r7;
        bcOBOeMNL bcoboemnl;
        boolean Ads_z;
        boolean z2;
        ss1 ss1Var;
        boolean z3;
        PoseTrack_A9wpCYS a9wpCYS3;
        boolean Ads_z4;
        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS;
        xveesw2p7.getClass();
        List<DzgBfVgY> list = xveesw2p7.ul9uLJUM;
        dlg4i.getClass();
        a9wpCYS4.tGbU5au(-818915155);
        int i2 = (i & 6) == 0 ? (a9wpCYS4.ADIKda(xveesw2p7) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= a9wpCYS4.ADIKda(obj) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS4.ADIKda(dlg4i) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS4.UgSSdblux(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS4.UgSSdblux(j2) ? 16384 : 8192;
        }
        if (a9wpCYS4.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            boolean isEmpty = list.isEmpty();
            Object NypfFTf = a9wpCYS4.NypfFTf();
            ss1 ss1Var2 = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var2) {
                if (!list.isEmpty()) {
                    for (DzgBfVgY dzgBfVgY2 : list) {
                        if (dzgBfVgY2.pCMOplmOO() || dzgBfVgY2.l844Z()) {
                            Ads_z4 = true;
                            break;
                        }
                    }
                }
                Ads_z4 = false;
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.valueOf(Ads_z4));
                a9wpCYS4.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf;
            DzgBfVgY dzgBfVgY3 = xveesw2p7.l844Z;
            boolean z5 = dzgBfVgY3 == null || dzgBfVgY3.ETXmI(j) >= 1;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS4, 0);
            int hashCode = Long.hashCode(a9wpCYS4.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS4.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, UgSSdblux2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS4.WfEYtijf();
            if (a9wpCYS4.w1oFEcp8) {
                a9wpCYS4.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS4.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS4.w1oFEcp8) {
                dzgBfVgY = dzgBfVgY3;
            } else {
                dzgBfVgY = dzgBfVgY3;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS4, hashCode, b4nhmkOZi3);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi4, hnbcH);
            xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.UgSSdblux, rn7KVJ, a9wpCYS4, 54);
            int hashCode2 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS4.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, UgSSdblux3);
            a9wpCYS4.WfEYtijf();
            if (a9wpCYS4.w1oFEcp8) {
                a9wpCYS4.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS4.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS4, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi4, hnbcH2);
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            if (isEmpty) {
                Ads_b = 0;
                a9wpCYS4.rinpGNjq6(-312801093);
                a9wpCYS4.VqSO4Lt(false);
                xxxbs8 = ag92vGOx1;
            } else {
                a9wpCYS4.rinpGNjq6(-312802347);
                Object NypfFTf2 = a9wpCYS4.NypfFTf();
                if (NypfFTf2 == ss1Var2) {
                    NypfFTf2 = new c6RPsOJ(bcoboemnl2, 13);
                    a9wpCYS4.IlzY9q(NypfFTf2);
                }
                xxxbs8 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(ag92vGOx1, false, null, null, (OeH2scV0n) NypfFTf2, 15);
                Ads_b = 0;
                a9wpCYS4.VqSO4Lt(false);
            }
            xxxBs8 l844Z2 = layoutWeightElement.l844Z(xxxbs8);
            wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(new xCKivj(2.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), rn7KVJ, a9wpCYS4, 54);
            int hashCode3 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS4.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, l844Z2);
            a9wpCYS4.WfEYtijf();
            if (a9wpCYS4.w1oFEcp8) {
                a9wpCYS4.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS4.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi, f6rOkeW4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, yzolvGg4);
            if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS4, hashCode3, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi4, hnbcH3);
            String str = xveesw2p7.f6rOkeW;
            long j3 = XcKdE5p6S.nxY6Wnl;
            DzgBfVgY dzgBfVgY4 = dzgBfVgY;
            PoseTrack_SOH0xex.whjgU(str, null, j3, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS;
            if (isEmpty) {
                r7 = 0;
                a9wpCYS5.rinpGNjq6(510185875);
            } else {
                a9wpCYS5.rinpGNjq6(547573239);
                PoseTrack_kDhNd.f6rOkeW(((Boolean) bcoboemnl2.getValue()).booleanValue() ? EffectDef_vg0.rDKpR1() : EffectDef_dw.j8bBm6Bc(), null, K1RHrz.wZgCypW(ag92vGOx1, 14.0f), j3, a9wpCYS5, 3504, 0);
                j3 = j3;
                r7 = 0;
            }
            a9wpCYS5.VqSO4Lt(r7);
            a9wpCYS5.VqSO4Lt(true);
            wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, r7)), rn7KVJ, a9wpCYS5, 54);
            int hashCode4 = Long.hashCode(a9wpCYS5.UhKhm3qDn);
            SLvc5Mh yzolvGg5 = a9wpCYS5.yzolvGg();
            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, ag92vGOx1);
            a9wpCYS5.WfEYtijf();
            if (a9wpCYS5.w1oFEcp8) {
                a9wpCYS5.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS5.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi, f6rOkeW5);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi2, yzolvGg5);
            if (a9wpCYS5.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode4))) {
                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS5, hashCode4, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi4, hnbcH4);
            if (dzgBfVgY4 != null) {
                a9wpCYS5.rinpGNjq6(2089156737);
                boolean ADIKda2 = a9wpCYS5.ADIKda(dzgBfVgY4) | ((i2 & 7168) == 2048);
                Object NypfFTf3 = a9wpCYS5.NypfFTf();
                if (ADIKda2) {
                    ss1Var = ss1Var2;
                } else {
                    ss1Var = ss1Var2;
                    if (NypfFTf3 != ss1Var) {
                        bcoboemnl = bcoboemnl2;
                        Ads_z = true;
                        PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS;
                        z2 = z5;
                        androidx.compose.material3.MediaCodec_X5PRUel.f6rOkeW(z2, (dLG4I) NypfFTf3, PoseTrack_HQZUzW.YjE2wtb2(ag92vGOx1, 0.7f, 0.7f), false, PoseTrack_HQZUzW.K9OlLG(ThemeColorManager.getOnAccentComposeColor(), XcKdE5p6S.LjzdkTaiR, j3, XcKdE5p6S.K9OlLG, 0L, a9wpCYS, 65484), a9wpCYS6, 384, 88);
                        z3 = false;
                        a9wpCYS3 = a9wpCYS6;
                    }
                }
                NypfFTf3 = new uujPn3(dzgBfVgY4, j, 0);
                a9wpCYS5.IlzY9q(NypfFTf3);
                bcoboemnl = bcoboemnl2;
                Ads_z = true;
                PoseTrack_A9wpCYS a9wpCYS62 = a9wpCYS;
                z2 = z5;
                androidx.compose.material3.MediaCodec_X5PRUel.f6rOkeW(z2, (dLG4I) NypfFTf3, PoseTrack_HQZUzW.YjE2wtb2(ag92vGOx1, 0.7f, 0.7f), false, PoseTrack_HQZUzW.K9OlLG(ThemeColorManager.getOnAccentComposeColor(), XcKdE5p6S.LjzdkTaiR, j3, XcKdE5p6S.K9OlLG, 0L, a9wpCYS, 65484), a9wpCYS62, 384, 88);
                z3 = false;
                a9wpCYS3 = a9wpCYS62;
            } else {
                bcoboemnl = bcoboemnl2;
                Ads_z = true;
                z2 = z5;
                ss1Var = ss1Var2;
                z3 = false;
                a9wpCYS5.rinpGNjq6(2051164842);
                a9wpCYS3 = a9wpCYS5;
            }
            a9wpCYS3.VqSO4Lt(z3);
            xxxBs8 wZgCypW2 = K1RHrz.wZgCypW(ag92vGOx1, 24.0f);
            tjvwl tjvwlVar = kw71SC.f6rOkeW;
            xxxBs8 K9OlLG = EffectDef_rFNUJbAal.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(AudioDecodeAAC_Merged.LyrUgTu(EffectDef_dw.kYyJL6z(wZgCypW2, tjvwlVar), z2 ? 1.0f : 0.35f), xveesw2p7.whjgU, EffectDef_vg0.l844Z), 1.0f, XcKdE5p6S.rGxYDgGQl, tjvwlVar);
            boolean ADIKda3 = a9wpCYS3.ADIKda(xveesw2p7);
            Object NypfFTf4 = a9wpCYS3.NypfFTf();
            if (ADIKda3 || NypfFTf4 == ss1Var) {
                NypfFTf4 = new GLRender_Bf9bOH(20, xveesw2p7);
                a9wpCYS3.IlzY9q(NypfFTf4);
            }
            wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(K9OlLG, false, null, null, (OeH2scV0n) NypfFTf4, 15), a9wpCYS3, 0);
            a9wpCYS3.VqSO4Lt(Ads_z);
            a9wpCYS3.VqSO4Lt(Ads_z);
            androidx.compose.animation.MediaCodec_X5PRUel.l844Z((!((Boolean) bcoboemnl.getValue()).booleanValue() || isEmpty) ? false : Ads_z, null, Aws96.ezDzCv6(null, 15), Aws96.pCMOplmOO(null, 15), null, EffectDef_ahYTF0COw.ABtCvv(448238879, new PoseTrack_mZyDjU(xveesw2p7, obj, dlg4i, j, j2), a9wpCYS3), a9wpCYS3, 1600518, 18);
            a9wpCYS3.VqSO4Lt(Ads_z);
            a9wpCYS2 = a9wpCYS3;
        } else {
            a9wpCYS4.VIhQS3();
            a9wpCYS2 = a9wpCYS4;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new qUgb17jm(xveesw2p7, obj, dlg4i, j, j2, i, 0);
        }
    }

    public static int yzolvGg(String str) {
        switch (str.hashCode()) {
            case -1995604172:
                return !str.equals("Subtract") ? 3 : 22;
            case -1823822708:
                return !str.equals("Screen") ? 3 : 14;
            case -1071478612:
                return !str.equals("Color Burn") ? 3 : 19;
            case -604381778:
                return !str.equals("Exclusion") ? 3 : 23;
            case -594140929:
                return !str.equals("Terangkan") ? 3 : 17;
            case -573140643:
                return !str.equals("Difference") ? 3 : 22;
            case -420839958:
                return !str.equals("Linear Burn") ? 3 : 19;
            case -159482084:
                return !str.equals("Linear Dodge") ? 3 : 12;
            case -127279647:
                return !str.equals("Luminosity") ? 3 : 28;
            case 72920:
                return !str.equals("Hue") ? 3 : 25;
            case 65290051:
                return !str.equals("Color") ? 3 : 27;
            case 163994017:
                return !str.equals("Hard Light") ? 3 : 20;
            case 247759540:
                return !str.equals("Vivid Light") ? 3 : 20;
            case 344056224:
                return !str.equals("Soft Light") ? 3 : 21;
            case 573365296:
                return !str.equals("Overlay") ? 3 : 15;
            case 718473796:
                return !str.equals("Multiply") ? 3 : 24;
            case 1145556122:
                return !str.equals("Color Dodge") ? 3 : 18;
            case 1762973682:
                return !str.equals("Saturation") ? 3 : 26;
            case 1814013147:
                return !str.equals("Gelapkan") ? 3 : 16;
            case 2047371417:
                return !str.equals("Divide") ? 3 : 18;
            default:
                return 3;
        }
    }

    public Object LjzdkTaiR(int i) {
        zN406eJ0 LyrUgTu2 = nccOKIk2y().LyrUgTu(i);
        return LyrUgTu2.ezDzCv6.getType().invoke(Integer.valueOf(i - LyrUgTu2.f6rOkeW));
    }

    public Object efpUr(int i) {
        Object invoke;
        zN406eJ0 LyrUgTu2 = nccOKIk2y().LyrUgTu(i);
        int i2 = i - LyrUgTu2.f6rOkeW;
        dLG4I key = LyrUgTu2.ezDzCv6.getKey();
        return (key == null || (invoke = key.invoke(Integer.valueOf(i2))) == null) ? new DataModel_WzlDGD5(i) : invoke;
    }

    public abstract WorkMgr_w0 nccOKIk2y();
}
