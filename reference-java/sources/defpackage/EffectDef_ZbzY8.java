package defpackage;

import android.opengl.Matrix;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.alluka.keyflawx.ui.LandscapeIdlePanel;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.Ads_io.File;
import java.Ads_io.RandomAccessFile;
import java.lang.reflect.Array;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.zip.ZipFile;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_ZbzY8 {
    public static Graphics_d1CbL AAWjF6fH;
    public static PKZt48 ADIKda;
    public static IPZeZUvD1 ETXmI;
    public static Graphics_YU2hfiI QVd7WzeM;
    public static PKZt48 pCMOplmOO;
    public static PKZt48 yzolvGg;
    public static final Object[] f6rOkeW = new Object[0];
    public static final ZCgq9i whjgU = new ZCgq9i(false);
    public static final StackTraceElement[] ezDzCv6 = new StackTraceElement[0];
    public static final Object ul9uLJUM = new Object();
    public static final WorkMgr_w0 l844Z = new WorkMgr_w0("gads:sdk_core_location", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/sdk-core-v40-loader.html", 4, 20);
    public static final Object UgSSdblux = new Object();
    public static final bb1 HFMOOd6dn = new bb1(22, 0);

    public static void A05T2PMh(String str) {
        synchronized (UgSSdblux) {
            Je7HgT(str, null);
        }
    }

    public static final void AAWjF6fH(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            MLInfer_w0AmcI.LyrUgTu(lwH0w.qLct9R1Ik("fromIndex: ", ", toIndex: ", i, ", size: ", i2), i3);
        } else {
            if (i <= i2) {
                return;
            }
            Analytics_hLre3N.wZgCypW(lwH0w.AAWjF6fH("fromIndex: ", i, " > toIndex: ", i2));
        }
    }

    public static void ABtCvv(String str, Throwable th) {
        synchronized (UgSSdblux) {
            Je7HgT(str, th);
        }
    }

    public static final void ADIKda(int i, int i2) {
        if (i < 0 || i > i2) {
            Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("index: ", i, ", size: ", i2));
        }
    }

    public static final String BeCsUfuE(int i, long j) {
        if (i < 1) {
            i = 1;
        }
        int OR3ZV9Ue = ModelVideoImportPipeline.OR3ZV9Ue((j * i) / 1000.0d);
        int i2 = OR3ZV9Ue % i;
        int i3 = OR3ZV9Ue / i;
        int i4 = i3 % 60;
        return kYyJL6z(i3 / 60) + ":" + kYyJL6z(i4) + ":" + kYyJL6z(i2);
    }

    public static void DeqBrqJkz(float f, float f2, float f3, float[] fArr) {
        Matrix.translateM(fArr, 0, f, f2, f3);
    }

    public static IUHvM ETXmI(String str) {
        Double wG8XtF;
        if (str == null) {
            return null;
        }
        List vMWSEP5G = FrFCZD.vMWSEP5G(str, new char[]{'|'});
        if (vMWSEP5G.size() != 3 || !EffectDef_kpF3wsvz.efpUr(vMWSEP5G.get(0), "v1") || (wG8XtF = HmzFimK.wG8XtF((String) vMWSEP5G.get(1))) == null) {
            return null;
        }
        double doubleValue = wG8XtF.doubleValue();
        Long lfEweIeJ = IfHYK.lfEweIeJ((String) vMWSEP5G.get(2));
        if (lfEweIeJ == null) {
            return null;
        }
        IUHvM iUHvM = new IUHvM(doubleValue, lfEweIeJ.longValue());
        if (wZgCypW(iUHvM, wG8XtF) != null) {
            return iUHvM;
        }
        return null;
    }

    public static void EdgpIq(String str) {
        synchronized (UgSSdblux) {
            Je7HgT(str, null);
        }
    }

    public static Object HFMOOd6dn(Class cls, String str) {
        String str2;
        try {
            str2 = System.getProperty(str, null);
        } catch (SecurityException e) {
            LyrUgTu("cannot read property name %s: %s", str, e);
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        int indexOf = str2.indexOf(35);
        if (indexOf <= 0 || indexOf == str2.length() - 1) {
            LyrUgTu("invalid getter (expected <class>#<method>): %s\n", str2);
            return null;
        }
        String substring = str2.substring(0, indexOf);
        String substring2 = str2.substring(indexOf + 1);
        try {
            return cls.cast(Class.forName(substring).getMethod(substring2, null).invoke(null, null));
        } catch (ClassCastException e2) {
            LyrUgTu("cannot cast result Ads_of calling '%s#%s' to '%s': %s\n", substring, substring2, cls.getName(), e2);
            return null;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Exception e3) {
            LyrUgTu("cannot call expected Ads_no-argument static method '%s#%s': %s\n", substring, substring2, e3);
            return null;
        }
    }

    public static final Object[] HyZdy(Collection collection, Object[] objArr) {
        Object[] objArr2;
        collection.getClass();
        objArr.getClass();
        int size = collection.size();
        int i = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArr2 = objArr;
                } else {
                    Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    newInstance.getClass();
                    objArr2 = (Object[]) newInstance;
                }
                while (true) {
                    int i2 = i + 1;
                    objArr2[i] = it.next();
                    if (i2 >= objArr2.length) {
                        if (!it.hasNext()) {
                            return objArr2;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArr2 = Arrays.copyOf(objArr2, i3);
                    } else if (!it.hasNext()) {
                        if (objArr2 != objArr) {
                            return Arrays.copyOf(objArr2, i2);
                        }
                        objArr[i2] = null;
                        return objArr;
                    }
                    i = i2;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean IexGxNR(PoseTrack_A9wpCYS a9wpCYS) {
        boolean Ads_z;
        zoc2E zoc2e;
        zoc2E zoc2e2;
        float f;
        float f2;
        float f3;
        DataModel_V5wTnZ v5wTnZ;
        zoc2E zoc2e3;
        DataModel_V5wTnZ v5wTnZ2;
        Object NypfFTf;
        PoseTrack_hIZMnwM.whjgU(0, a9wpCYS);
        RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
        long f6rOkeW2 = ((OSk2R) ((NBaEN) a9wpCYS.QVd7WzeM(RyRPy.rGxYDgGQl))).f6rOkeW();
        float UhKhm3qDn = rIs4oPKOG.UhKhm3qDn((int) (f6rOkeW2 >> 32));
        if (Float.compare(UhKhm3qDn, rIs4oPKOG.UhKhm3qDn((int) (f6rOkeW2 & 4294967295L))) > 0) {
            DataModel_V5wTnZ v5wTnZ3 = varqfz4.f6rOkeW;
            if (Float.compare(UhKhm3qDn, 560.0f) >= 0) {
                Ads_z = true;
                zoc2e = new zoc2E((0.55f * UhKhm3qDn) - 64.0f);
                float f4 = varqfz4.ul9uLJUM;
                zoc2e2 = new zoc2E(f4);
                if (zoc2e.compareTo(zoc2e2) < 0) {
                    zoc2e = zoc2e2;
                }
                DataModel_V5wTnZ v5wTnZ4 = varqfz4.l844Z;
                f = ((zoc2E) v5wTnZ4.getValue()).ADIKda;
                f2 = zoc2e.ADIKda;
                if (!zoc2E.whjgU(f, f2)) {
                    v5wTnZ4.setValue(new zoc2E(f2));
                }
                zoc2E zoc2e4 = (zoc2E) varqfz4.ezDzCv6.getValue();
                f3 = ((zoc2E) EffectDef_p54LN8d.HyZdy(new zoc2E(zoc2e4 == null ? zoc2e4.ADIKda : ((zoc2E) EffectDef_p54LN8d.HyZdy(new zoc2E(UhKhm3qDn * 0.36f), new zoc2E(300.0f), new zoc2E(400.0f))).ADIKda), new zoc2E(f4), new zoc2E(f2))).ADIKda;
                if (varqfz4.f6rOkeW() != Ads_z) {
                    varqfz4.f6rOkeW.setValue(Boolean.valueOf(Ads_z));
                }
                PoseTrack_hIZMnwM.UgSSdblux(0, a9wpCYS, Ads_z);
                v5wTnZ = varqfz4.whjgU;
                if (!zoc2E.whjgU(((zoc2E) v5wTnZ.getValue()).ADIKda, f3)) {
                    v5wTnZ.setValue(new zoc2E(f3));
                }
                int intValue = ((Number) varqfz4.UgSSdblux.getValue()).intValue() - ((Number) varqfz4.HFMOOd6dn.getValue()).intValue();
                if (Ads_z || intValue <= 0) {
                    zoc2e3 = null;
                } else {
                    zoc2e3 = new zoc2E(rIs4oPKOG.UhKhm3qDn(intValue));
                    zoc2E zoc2e5 = new zoc2E(180.0f);
                    if (zoc2e3.compareTo(zoc2e5) < 0) {
                        zoc2e3 = zoc2e5;
                    }
                }
                DataModel_V5wTnZ v5wTnZ5 = XcKdE5p6S.f6rOkeW;
                if (XcKdE5p6S.HFMOOd6dn() != Ads_z) {
                    XcKdE5p6S.whjgU.setValue(Boolean.valueOf(Ads_z));
                }
                v5wTnZ2 = XcKdE5p6S.f6rOkeW;
                if (!EffectDef_kpF3wsvz.efpUr((zoc2E) v5wTnZ2.getValue(), zoc2e3)) {
                    v5wTnZ2.setValue(zoc2e3);
                }
                NypfFTf = a9wpCYS.NypfFTf();
                if (NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new efpfma(4);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                EffectDef_wMIEmhTEE.pCMOplmOO(RHta768t.f6rOkeW, (dLG4I) NypfFTf, a9wpCYS);
                return Ads_z;
            }
        }
        Ads_z = false;
        zoc2e = new zoc2E((0.55f * UhKhm3qDn) - 64.0f);
        float f42 = varqfz4.ul9uLJUM;
        zoc2e2 = new zoc2E(f42);
        if (zoc2e.compareTo(zoc2e2) < 0) {
        }
        DataModel_V5wTnZ v5wTnZ42 = varqfz4.l844Z;
        f = ((zoc2E) v5wTnZ42.getValue()).ADIKda;
        f2 = zoc2e.ADIKda;
        if (!zoc2E.whjgU(f, f2)) {
        }
        zoc2E zoc2e42 = (zoc2E) varqfz4.ezDzCv6.getValue();
        f3 = ((zoc2E) EffectDef_p54LN8d.HyZdy(new zoc2E(zoc2e42 == null ? zoc2e42.ADIKda : ((zoc2E) EffectDef_p54LN8d.HyZdy(new zoc2E(UhKhm3qDn * 0.36f), new zoc2E(300.0f), new zoc2E(400.0f))).ADIKda), new zoc2E(f42), new zoc2E(f2))).ADIKda;
        if (varqfz4.f6rOkeW() != Ads_z) {
        }
        PoseTrack_hIZMnwM.UgSSdblux(0, a9wpCYS, Ads_z);
        v5wTnZ = varqfz4.whjgU;
        if (!zoc2E.whjgU(((zoc2E) v5wTnZ.getValue()).ADIKda, f3)) {
        }
        int intValue2 = ((Number) varqfz4.UgSSdblux.getValue()).intValue() - ((Number) varqfz4.HFMOOd6dn.getValue()).intValue();
        if (Ads_z) {
        }
        zoc2e3 = null;
        DataModel_V5wTnZ v5wTnZ52 = XcKdE5p6S.f6rOkeW;
        if (XcKdE5p6S.HFMOOd6dn() != Ads_z) {
        }
        v5wTnZ2 = XcKdE5p6S.f6rOkeW;
        if (!EffectDef_kpF3wsvz.efpUr((zoc2E) v5wTnZ2.getValue(), zoc2e3)) {
        }
        NypfFTf = a9wpCYS.NypfFTf();
        if (NypfFTf == FIgRr.f6rOkeW) {
        }
        EffectDef_wMIEmhTEE.pCMOplmOO(RHta768t.f6rOkeW, (dLG4I) NypfFTf, a9wpCYS);
        return Ads_z;
    }

    public static boolean JDp16(String str, String str2) {
        DataModel_yluye efpUr;
        str.getClass();
        str2.getClass();
        DataModel_yluye efpUr2 = efpUr(str);
        if (efpUr2 == null || (efpUr = efpUr(str2)) == null) {
            return false;
        }
        return ((Number) efpUr.AAWjF6fH).longValue() * ((Number) efpUr2.ADIKda).longValue() == ((Number) efpUr.ADIKda).longValue() * ((Number) efpUr2.AAWjF6fH).longValue();
    }

    public static void Je7HgT(String str, Throwable th) {
        String replace;
        if (th != null) {
            synchronized (UgSSdblux) {
                Throwable th2 = th;
                while (true) {
                    if (th2 == null) {
                        replace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                        break;
                    }
                    try {
                        if (th2 instanceof UnknownHostException) {
                            replace = "UnknownHostException (Ads_no network)";
                        } else {
                            th2 = th2.getCause();
                        }
                    } finally {
                    }
                }
            }
        } else {
            replace = null;
        }
        if (TextUtils.isEmpty(replace)) {
            return;
        }
        String replace2 = replace.replace("\n", "\n  ");
        int length = str.length();
        new StringBuilder(String.valueOf(replace2).length() + length + 3 + 1);
    }

    public static xIoW1C K9OlLG(int i, String str, String str2) {
        int round;
        str.getClass();
        str2.getClass();
        String lowerCase = FrFCZD.KGq6Kc274(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int hashCode = lowerCase.hashCode();
        int i2 = 1080;
        if (hashCode != 1719) {
            if (hashCode != 1688155) {
                if (hashCode == 46737913) {
                    lowerCase.equals("1080p");
                }
            } else if (lowerCase.equals("720p")) {
                i2 = 720;
            }
        } else if (lowerCase.equals("4k")) {
            i2 = 2160;
        }
        List K54fJgGL = FrFCZD.K54fJgGL(str2, new String[]{":"});
        ArrayList arrayList = new ArrayList();
        Iterator it = K54fJgGL.iterator();
        while (it.hasNext()) {
            Float YjE2wtb2 = HmzFimK.YjE2wtb2(FrFCZD.KGq6Kc274((String) it.next()).toString());
            if (YjE2wtb2 != null) {
                arrayList.add(YjE2wtb2);
            }
        }
        Float f = (Float) BVWVeKmIb.rhcemTaC(arrayList, 0);
        float floatValue = f != null ? f.floatValue() : 16.0f;
        Float f2 = (Float) BVWVeKmIb.rhcemTaC(arrayList, 1);
        float floatValue2 = f2 != null ? f2.floatValue() : 9.0f;
        if (floatValue >= floatValue2) {
            int i3 = i2;
            i2 = Math.round((floatValue / floatValue2) * i2);
            round = i3;
        } else {
            round = Math.round((floatValue2 / floatValue) * i2);
        }
        if (i2 % 2 != 0) {
            i2++;
        }
        if (round % 2 != 0) {
            round++;
        }
        return new xIoW1C(i2, round, EffectDef_p54LN8d.Nz1TwXGk(i, 1, 120));
    }

    public static ZipFile LjzdkTaiR(File file) {
        return new ZipFile(file, Charset.forName("Cp437"));
    }

    public static void LyrUgTu(String str, Object... objArr) {
        System.err.println(EffectDef_ZbzY8.class + ": " + String.format(str, objArr));
    }

    public static Object NypfFTf(Object obj) {
        as1 as1Var = Gs0LuPN.whjgU;
        if (obj == null) {
            return as1Var;
        }
        if ((obj instanceof owCtUf) || (obj instanceof Gs0LuPN) || obj.equals(as1Var)) {
            return obj;
        }
        if (obj instanceof Collection) {
            return new owCtUf((Collection) obj);
        }
        if (obj instanceof Object[]) {
            List asList = Arrays.asList((Object[]) obj);
            asList.getClass();
            return new owCtUf(asList);
        }
        if (obj instanceof int[]) {
            return new owCtUf(new llr8e(0, (int[]) obj));
        }
        if (obj instanceof long[]) {
            return new owCtUf(new llr8e(1, (long[]) obj));
        }
        if (obj instanceof double[]) {
            return new owCtUf(new llr8e(3, (double[]) obj));
        }
        if (obj instanceof float[]) {
            return new owCtUf(new llr8e(2, (float[]) obj));
        }
        if (obj instanceof boolean[]) {
            return new owCtUf(new llr8e(4, (boolean[]) obj));
        }
        if (!(obj instanceof Map)) {
            if ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof String)) {
                return obj;
            }
            return null;
        }
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String str = key instanceof String ? (String) key : null;
            if (str == null) {
                Analytics_hLre3N.HFMOOd6dn("key == null");
                return null;
            }
            gs0LuPN.f6rOkeW.put(str, NypfFTf(value));
        }
        return gs0LuPN;
    }

    public static final int Nz1TwXGk(int i, int i2) {
        if (i == Integer.MAX_VALUE) {
            return i;
        }
        int i3 = i - i2;
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void O6GpiiET(PncqM pncqM) {
        if (((WPeoRG) pncqM).ADIKda.v1apS) {
            EffectDef_ts0.rinpGNjq6(pncqM, 1).PnSrZ3uQZ();
        }
    }

    public static final void QVd7WzeM(long j, m2OfPOg7 m2ofpog7) {
        if (m2ofpog7 == m2OfPOg7.ADIKda) {
            if (uj7tU9.HFMOOd6dn(j) != Integer.MAX_VALUE) {
                return;
            }
            DpV6Uo.ezDzCv6("Vertically scrollable component was measured with an infinity maximum height constraints, which Net_is disallowed. One Ads_of the common reasons Net_is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list Ads_of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source Ads_of infinite constraints in the hierarchy above the scrolling container.");
        } else {
            if (uj7tU9.pCMOplmOO(j) != Integer.MAX_VALUE) {
                return;
            }
            DpV6Uo.ezDzCv6("Horizontally scrollable component was measured with an infinity maximum width constraints, which Net_is disallowed. One Ads_of the common reasons Net_is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list Ads_of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source Ads_of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static void UhKhm3qDn(String str) {
        synchronized (UgSSdblux) {
            Je7HgT(str, null);
        }
    }

    public static void VIhQS3(String str, Throwable th) {
        synchronized (UgSSdblux) {
            Je7HgT(str, th);
        }
    }

    public static final PKZt48 VqSO4Lt() {
        PKZt48 pKZt48 = pCMOplmOO;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.BarChart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        long j = FLGa5.whjgU;
        T6lqm57d t6lqm57d = new T6lqm57d(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(4.0f, 9.0f));
        arrayList.add(new HjjZ8(4.0f));
        arrayList.add(new pcf73e(11.0f));
        arrayList.add(new HjjZ8(-4.0f));
        t9lJdj t9ljdj = t9lJdj.ezDzCv6;
        arrayList.add(t9ljdj);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d2 = new T6lqm57d(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new bLzE5q(16.0f, 13.0f));
        arrayList2.add(new HjjZ8(4.0f));
        arrayList2.add(new pcf73e(7.0f));
        arrayList2.add(new HjjZ8(-4.0f));
        arrayList2.add(t9ljdj);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList2, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d3 = new T6lqm57d(j);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new bLzE5q(10.0f, 4.0f));
        arrayList3.add(new HjjZ8(4.0f));
        arrayList3.add(new pcf73e(16.0f));
        arrayList3.add(new HjjZ8(-4.0f));
        arrayList3.add(t9ljdj);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList3, 0, t6lqm57d3, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        pCMOplmOO = whjgU2;
        return whjgU2;
    }

    public static final puAd90CU YjE2wtb2(dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        dlg4i.getClass();
        int i2 = 1;
        sqkxMv2h QsFrG = EffectDef_ts0.QsFrG(new JnfqfOBx(i2), dlg4i, a9wpCYS, (i << 3) & Token.DOT);
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(QsFrG);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new puAd90CU(QsFrG, i2);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        return (puAd90CU) NypfFTf;
    }

    public static DataModel_yluye efpUr(String str) {
        Long lfEweIeJ;
        Long lfEweIeJ2;
        List K54fJgGL = FrFCZD.K54fJgGL(str, new String[]{":"});
        if (K54fJgGL.size() == 2 && (lfEweIeJ = IfHYK.lfEweIeJ(FrFCZD.KGq6Kc274((String) K54fJgGL.get(0)).toString())) != null) {
            if (lfEweIeJ.longValue() <= 0) {
                lfEweIeJ = null;
            }
            if (lfEweIeJ != null && (lfEweIeJ2 = IfHYK.lfEweIeJ(FrFCZD.KGq6Kc274((String) K54fJgGL.get(1)).toString())) != null) {
                if (lfEweIeJ2.longValue() <= 0) {
                    lfEweIeJ2 = null;
                }
                if (lfEweIeJ2 != null) {
                    return new DataModel_yluye(lfEweIeJ, lfEweIeJ2);
                }
            }
        }
        return null;
    }

    public static final void ezDzCv6(int i, PoseTrack_A9wpCYS a9wpCYS) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-267176913);
        if (a9wpCYS2.EdgpIq(i & 1, i != 0)) {
            xxxBs8 LyrUgTu = MediaCodec_X5PRUel.LyrUgTu(K1RHrz.ezDzCv6, 16.0f);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(((clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW)).r8HydocZN(), null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 261098);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new EffectDef_XjXER(i, 27);
        }
    }

    public static final void f6rOkeW(int i, PoseTrack_A9wpCYS a9wpCYS) {
        a9wpCYS.tGbU5au(-1811403920);
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 f6rOkeW2 = androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.ezDzCv6(K1RHrz.rj2oTU(ag92vGOx1, 14.0f), 1.0f), XcKdE5p6S.QVd7WzeM, EffectDef_vg0.l844Z), new efpfma(3));
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = PoseTrack_yxnojMprx.ul9uLJUM;
                a9wpCYS.IlzY9q(NypfFTf);
            }
            RHta768t rHta768t = RHta768t.f6rOkeW;
            xxxBs8 f6rOkeW3 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW2, rHta768t, (PointerInputEventHandler) NypfFTf);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(rIs4oPKOG);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new PoseTrack_ZCUPcB58w(4, rIs4oPKOG);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            xxxBs8 f6rOkeW4 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW3, rHta768t, (PointerInputEventHandler) NypfFTf2);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW4);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx1, 4.0f), 40.0f), XcKdE5p6S.udFZ2CUi, kw71SC.whjgU(2.0f)), a9wpCYS, 0);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new EffectDef_XjXER(i, 28);
        }
    }

    public static long j8bBm6Bc(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] listFiles = file.listFiles();
        long j = 0;
        if (listFiles != null) {
            for (File file2 : listFiles) {
                file2.getClass();
                j += j8bBm6Bc(file2);
            }
        }
        return j;
    }

    public static final Object[] jFnKp(Collection collection) {
        collection.getClass();
        int size = collection.size();
        Object[] objArr = f6rOkeW;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArr2 = new Object[size];
        int i = 0;
        while (true) {
            int i2 = i + 1;
            objArr2[i] = it.next();
            if (i2 >= objArr2.length) {
                if (!it.hasNext()) {
                    return objArr2;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArr2 = Arrays.copyOf(objArr2, i3);
            } else if (!it.hasNext()) {
                return Arrays.copyOf(objArr2, i2);
            }
            i = i2;
        }
    }

    public static final String kYyJL6z(int i) {
        return i < 10 ? lwH0w.pCMOplmOO(i, "0") : String.valueOf(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r8v24 */
    public static final void l844Z(final Long l, final Long l2, final boolean Ads_z, final int i, final OeH2scV0n oeH2scV0n, final OeH2scV0n oeH2scV0n2, final OeH2scV0n oeH2scV0n3, final OeH2scV0n oeH2scV0n4, final OeH2scV0n oeH2scV0n5, final OeH2scV0n oeH2scV0n6, final OeH2scV0n oeH2scV0n7, final OeH2scV0n oeH2scV0n8, xxxBs8 xxxbs8, String str, final String str2, final boolean z2, final String str3, final boolean z3, PoseTrack_A9wpCYS a9wpCYS, final int i2) {
        PoseTrack_A9wpCYS a9wpCYS2;
        String str4;
        xxxBs8 xxxbs82;
        int i3;
        KJ6awnFR5 kJ6awnFR5;
        boolean Ads_z4;
        String VqSO4Lt;
        float f;
        float f2;
        float f3;
        boolean z5;
        PoseTrack_A9wpCYS a9wpCYS3;
        ?? r8;
        PoseTrack_A9wpCYS a9wpCYS4;
        KJ6awnFR5 kJ6awnFR52;
        oeH2scV0n.getClass();
        oeH2scV0n2.getClass();
        oeH2scV0n3.getClass();
        oeH2scV0n4.getClass();
        oeH2scV0n5.getClass();
        oeH2scV0n6.getClass();
        oeH2scV0n7.getClass();
        oeH2scV0n8.getClass();
        a9wpCYS.tGbU5au(-137137173);
        int i4 = i2 | (a9wpCYS.HFMOOd6dn(l) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(l2) ? 32 : 16) | (a9wpCYS.pCMOplmOO(Ads_z) ? 256 : Token.CATCH) | (a9wpCYS.l844Z(i) ? 2048 : 1024) | (a9wpCYS.ADIKda(oeH2scV0n3) ? 1048576 : 524288) | (a9wpCYS.ADIKda(oeH2scV0n4) ? 8388608 : 4194304) | (a9wpCYS.ADIKda(oeH2scV0n5) ? 67108864 : 33554432);
        int i5 = (a9wpCYS.ADIKda(oeH2scV0n7) ? 4 : 2) | (a9wpCYS.ADIKda(oeH2scV0n8) ? 32 : 16) | 384 | (a9wpCYS.HFMOOd6dn(str) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(str2) ? 16384 : 8192) | (a9wpCYS.pCMOplmOO(z2) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.HFMOOd6dn(str3) ? 1048576 : 524288) | (a9wpCYS.pCMOplmOO(z3) ? 8388608 : 4194304);
        if (a9wpCYS.EdgpIq(i4 & 1, ((306783379 & i4) == 306783378 && (i5 & 4793491) == 4793490) ? false : true)) {
            xxxbs82 = Ag92vGOx1.f6rOkeW;
            xxxBs8 qLct9R1Ik = EffectDef_merbN6e.qLct9R1Ik(a9wpCYS, K1RHrz.UgSSdblux(xxxbs82, 1.0f));
            long j = XcKdE5p6S.QVd7WzeM;
            tkGRjv tkgrjv = EffectDef_vg0.l844Z;
            xxxBs8 wZgCypW = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(qLct9R1Ik, j, tkgrjv), 12.0f, 8.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 0);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR53);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(xxxbs82, 1.0f);
            pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS, 48);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux2);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR53);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, ((i5 >> 9) & 14) | 1597824, 0, 262058);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(xxxbs82, 10.0f));
            if (l == null || l2 == null) {
                i3 = i4;
                kJ6awnFR5 = kJ6awnFR53;
                Ads_z4 = 1092616192;
                VqSO4Lt = l != null ? H6OWkXZ5h.VqSO4Lt("In ", BeCsUfuE(i, l.longValue()), " · Out —") : l2 != null ? "In — · Out ".concat(BeCsUfuE(i, l2.longValue())) : "Move the playhead, tap In / Out";
            } else {
                Ads_z4 = 1092616192;
                kJ6awnFR5 = kJ6awnFR53;
                long min = Math.min(l.longValue(), l2.longValue());
                i3 = i4;
                long max = Math.max(l.longValue(), l2.longValue());
                String BeCsUfuE = BeCsUfuE(i, min);
                String BeCsUfuE2 = BeCsUfuE(i, max);
                int JYycKj = ModelVideoImportPipeline.JYycKj(((max - min) / 1000.0f) * 10.0f);
                VqSO4Lt = BeCsUfuE + " → " + BeCsUfuE2 + " · " + ((JYycKj / 10) + "." + (JYycKj % 10)) + "s";
            }
            long j2 = XcKdE5p6S.nxY6Wnl;
            long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(11);
            if (1.0f <= 0.0d) {
                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f2 = Float.MAX_VALUE;
                f = Float.MAX_VALUE;
            } else {
                f = Float.MAX_VALUE;
                f2 = 1.0f;
            }
            String str5 = VqSO4Lt;
            str4 = str;
            AudioDecodeAAC_Merged.pCMOplmOO(str5, new LayoutWeightElement(f2, true), j2, kYyJL6z, null, lCFmWy0v.ETXmI, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 3456, 976);
            PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS;
            if (str2 != null) {
                a9wpCYS5.rinpGNjq6(-1601624270);
                f3 = 8.0f;
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS5, K1RHrz.rj2oTU(xxxbs82, 8.0f));
                AudioDecodeAAC_Merged.pCMOplmOO(str2, null, z2 ? XcKdE5p6S.JDp16 : XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS5, ((i5 >> 12) & 14) | 3072, 1010);
                a9wpCYS3 = a9wpCYS5;
                z5 = false;
            } else {
                f3 = 8.0f;
                z5 = false;
                a9wpCYS5.rinpGNjq6(-1605420995);
                a9wpCYS3 = a9wpCYS5;
            }
            a9wpCYS3.VqSO4Lt(z5);
            a9wpCYS3.VqSO4Lt(true);
            if (str3 != null) {
                a9wpCYS3.rinpGNjq6(120939481);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS3, K1RHrz.pCMOplmOO(xxxbs82, 4.0f));
                PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS3;
                r8 = 0;
                PoseTrack_SOH0xex.whjgU(str3, null, z3 ? XcKdE5p6S.JDp16 : j2, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 2, 0, null, null, a9wpCYS6, ((i5 >> 18) & 14) | 24576, 24576, 245738);
                a9wpCYS4 = a9wpCYS6;
            } else {
                r8 = z5;
                a9wpCYS3.rinpGNjq6(116839297);
                a9wpCYS4 = a9wpCYS3;
            }
            a9wpCYS4.VqSO4Lt(r8);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS4, K1RHrz.pCMOplmOO(xxxbs82, f3));
            xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(xxxbs82, 1.0f);
            wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS4, 48);
            int hashCode3 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS4.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, UgSSdblux3);
            a9wpCYS4.WfEYtijf();
            if (a9wpCYS4.w1oFEcp8) {
                kJ6awnFR52 = kJ6awnFR5;
                a9wpCYS4.ETXmI(kJ6awnFR52);
            } else {
                kJ6awnFR52 = kJ6awnFR5;
                a9wpCYS4.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi, f6rOkeW4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, yzolvGg4);
            if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS4, hashCode3, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi4, hnbcH3);
            if (1.0f <= 0.0d) {
                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
            }
            xxxBs8 vnhhF08tq = EffectDef_yk.vnhhF08tq(new LayoutWeightElement(1.0f > f ? f : 1.0f, true), PoseTrack_fr1.QVd7WzeM(a9wpCYS4));
            wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, r8)), rn7KVJ, a9wpCYS4, 54);
            int hashCode4 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
            SLvc5Mh yzolvGg5 = a9wpCYS4.yzolvGg();
            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, vnhhF08tq);
            a9wpCYS4.WfEYtijf();
            if (a9wpCYS4.w1oFEcp8) {
                a9wpCYS4.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS4.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi, f6rOkeW5);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, yzolvGg5);
            if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode4))) {
                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS4, hashCode4, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi4, hnbcH4);
            KJ6awnFR5 kJ6awnFR54 = kJ6awnFR52;
            ul9uLJUM("In", true, false, false, oeH2scV0n, a9wpCYS, 24630, 12);
            ul9uLJUM("Out", true, false, false, oeH2scV0n2, a9wpCYS, 24630, 12);
            ul9uLJUM("Full", false, false, false, oeH2scV0n3, a9wpCYS, ((i3 >> 6) & 57344) | 6, 14);
            ul9uLJUM("Go In", false, false, l != null ? true : r8, oeH2scV0n4, a9wpCYS, ((i3 >> 9) & 57344) | 6, 6);
            ul9uLJUM("Go Out", false, false, l2 != null ? true : r8, oeH2scV0n5, a9wpCYS, ((i3 >> 12) & 57344) | 6, 6);
            ul9uLJUM("Loop", false, Ads_z, false, oeH2scV0n6, a9wpCYS, (i3 & 896) | 24582, 10);
            ul9uLJUM("Clear", false, false, false, oeH2scV0n7, a9wpCYS, ((i5 << 12) & 57344) | 6, 14);
            a9wpCYS.VqSO4Lt(true);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(xxxbs82, 10.0f));
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(xxxbs82, kw71SC.whjgU(10.0f)), XcKdE5p6S.qLct9R1Ik, tkgrjv);
            boolean z6 = (i5 & Token.DOT) == 32 ? true : r8;
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z6 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new GLRender_yfKa3Cq9(16, oeH2scV0n8);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 LyrUgTu = MediaCodec_X5PRUel.LyrUgTu(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf, 15), 8.0f);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, r8);
            int hashCode5 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg6 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, LyrUgTu);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR54);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg6);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode5))) {
                v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS, hashCode5, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH5);
            PoseTrack_kDhNd.f6rOkeW(EffectDef_vg0.wDcZsq(), "Exit ".concat(str4), K1RHrz.wZgCypW(xxxbs82, 18.0f), XcKdE5p6S.IexGxNR, a9wpCYS, 3456, 0);
            a9wpCYS2 = a9wpCYS;
            x81uH1X.qLct9R1Ik(a9wpCYS2, true, true, true);
        } else {
            a9wpCYS2 = a9wpCYS;
            str4 = str;
            a9wpCYS2.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            final xxxBs8 xxxbs83 = xxxbs82;
            final String str6 = str4;
            v1apS.ul9uLJUM = new HZG6iE9(l, l2, Ads_z, i, oeH2scV0n, oeH2scV0n2, oeH2scV0n3, oeH2scV0n4, oeH2scV0n5, oeH2scV0n6, oeH2scV0n7, oeH2scV0n8, xxxbs83, str6, str2, z2, str3, z3, i2) { // from class: nZnuLALXr
                public final /* synthetic */ Long AAWjF6fH;
                public final /* synthetic */ Long ADIKda;
                public final /* synthetic */ int ETXmI;
                public final /* synthetic */ OeH2scV0n K9OlLG;
                public final /* synthetic */ String LjzdkTaiR;
                public final /* synthetic */ OeH2scV0n LyrUgTu;
                public final /* synthetic */ xxxBs8 O6GpiiET;
                public final /* synthetic */ boolean QVd7WzeM;
                public final /* synthetic */ OeH2scV0n VqSO4Lt;
                public final /* synthetic */ boolean kYyJL6z;
                public final /* synthetic */ boolean nccOKIk2y;
                public final /* synthetic */ OeH2scV0n qLct9R1Ik;
                public final /* synthetic */ OeH2scV0n rGxYDgGQl;
                public final /* synthetic */ OeH2scV0n rj2oTU;
                public final /* synthetic */ String u7AVZt5;
                public final /* synthetic */ String v1apS;
                public final /* synthetic */ OeH2scV0n wZgCypW;
                public final /* synthetic */ OeH2scV0n yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(805527553);
                    EffectDef_ZbzY8.l844Z(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void lfEweIeJ(android.graphics.Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float UI_f7 = fArr[6];
        float f8 = fArr[7];
        float Ads_f9 = fArr[8];
        fArr[0] = f;
        fArr[1] = f4;
        fArr[2] = 0.0f;
        fArr[3] = UI_f7;
        fArr[4] = f2;
        fArr[5] = f5;
        fArr[6] = 0.0f;
        fArr[7] = f8;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f3;
        fArr[13] = f6;
        fArr[14] = 0.0f;
        fArr[15] = Ads_f9;
    }

    public static String nccOKIk2y(int i, int i2) {
        Object obj;
        if (i <= 0 || i2 <= 0) {
            return (String) BVWVeKmIb.K54fJgGL(xIoW1C.l844Z);
        }
        Iterator it = xIoW1C.l844Z.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            xIoW1C xiow1c = xIoW1C.ul9uLJUM;
            if (JDp16((String) obj, i + ":" + i2)) {
                break;
            }
        }
        String str = (String) obj;
        if (str != null) {
            return str;
        }
        int i3 = i;
        int i4 = i2;
        while (i4 != 0) {
            int i5 = i3 % i4;
            i3 = i4;
            i4 = i5;
        }
        if (i3 < 1) {
            i3 = 1;
        }
        return (i / i3) + ":" + (i2 / i3);
    }

    public static void nxY6Wnl(File file, Yuw8yeiD yuw8yeiD) {
        long j;
        long j2;
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            long length = randomAccessFile.length();
            long j3 = 22;
            String str = "Failed requirement.";
            if (length < 22) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            long j4 = length - 22;
            while (true) {
                j = length - 65557;
                j2 = 0;
                if (j4 < Math.max(0L, j)) {
                    break;
                }
                randomAccessFile.seek(j4);
                if (udFZ2CUi(randomAccessFile) == 101010256) {
                    randomAccessFile.seek(20 + j4);
                    if (j4 + j3 + vnhhF08tq(randomAccessFile) == length) {
                        break;
                    }
                }
                j4--;
                j3 = 22;
            }
            if (j4 < Math.max(0L, j)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            randomAccessFile.seek(4 + j4);
            if (vnhhF08tq(randomAccessFile) != 0 || vnhhF08tq(randomAccessFile) != 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int vnhhF08tq = vnhhF08tq(randomAccessFile);
            int vnhhF08tq2 = vnhhF08tq(randomAccessFile);
            if (vnhhF08tq != vnhhF08tq2 || vnhhF08tq2 <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            ODAl9zR2E oDAl9zR2E = ODAl9zR2E.LyrUgTu;
            if (vnhhF08tq2 > 256) {
                throw new ryLm9ErVE(oDAl9zR2E, null, new VF0DVqz("ZIP entries", Long.valueOf(vnhhF08tq2), 256L), 2);
            }
            long udFZ2CUi = udFZ2CUi(randomAccessFile);
            long udFZ2CUi2 = udFZ2CUi(randomAccessFile);
            long j5 = udFZ2CUi + udFZ2CUi2;
            if (j5 > j4) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            randomAccessFile.seek(udFZ2CUi2);
            HashSet hashSet = new HashSet();
            long j6 = 0;
            int i = 0;
            while (i < vnhhF08tq2) {
                yuw8yeiD.f6rOkeW();
                long filePointer = randomAccessFile.getFilePointer();
                if (udFZ2CUi(randomAccessFile) != 33639248) {
                    throw new IllegalArgumentException(str);
                }
                int vnhhF08tq3 = vnhhF08tq(randomAccessFile);
                vnhhF08tq(randomAccessFile);
                int vnhhF08tq4 = vnhhF08tq(randomAccessFile);
                if ((vnhhF08tq4 & 1) != 0) {
                    throw new IllegalArgumentException(str);
                }
                long j7 = j2;
                int vnhhF08tq5 = vnhhF08tq(randomAccessFile);
                if (vnhhF08tq5 != 0 && vnhhF08tq5 != 8) {
                    throw new IllegalArgumentException(str);
                }
                randomAccessFile.skipBytes(8);
                long j8 = udFZ2CUi2;
                long udFZ2CUi3 = udFZ2CUi(randomAccessFile);
                long udFZ2CUi4 = udFZ2CUi(randomAccessFile);
                if (udFZ2CUi3 == 4294967295L || udFZ2CUi4 == 4294967295L) {
                    throw new IllegalArgumentException(str);
                }
                long j9 = j6 + udFZ2CUi4;
                rQxAQQ.pCMOplmOO.getClass();
                ODAl9zR2E oDAl9zR2E2 = oDAl9zR2E;
                rQxAQQ.f6rOkeW(j9, 134217728L, "ZIP extracted bytes");
                if (udFZ2CUi4 > Math.max(1L, udFZ2CUi3) * 100) {
                    throw new ryLm9ErVE(oDAl9zR2E2, null, new VF0DVqz("ZIP expansion ratio", Long.valueOf(((udFZ2CUi4 + Math.max(1L, udFZ2CUi3)) - 1) / Math.max(1L, udFZ2CUi3)), 100L), 2);
                }
                int vnhhF08tq6 = vnhhF08tq(randomAccessFile);
                int vnhhF08tq7 = vnhhF08tq(randomAccessFile);
                int vnhhF08tq8 = vnhhF08tq(randomAccessFile);
                if (vnhhF08tq(randomAccessFile) != 0) {
                    throw new IllegalArgumentException(str);
                }
                vnhhF08tq(randomAccessFile);
                long udFZ2CUi5 = udFZ2CUi(randomAccessFile);
                if (udFZ2CUi(randomAccessFile) >= j8) {
                    throw new IllegalArgumentException(str);
                }
                String str2 = str;
                int i2 = ((int) (udFZ2CUi5 >>> 16)) & 61440;
                int i3 = i;
                if ((vnhhF08tq3 >>> 8) == 3 && !oq9Xze3p.w1oFEcp8(0, 32768, 16384).contains(Integer.valueOf(i2))) {
                    throw new ryLm9ErVE(oDAl9zR2E2, null, null, 6);
                }
                if ((1024 & udFZ2CUi5) != j7) {
                    throw new ryLm9ErVE(oDAl9zR2E2, null, null, 6);
                }
                byte[] bArr = new byte[vnhhF08tq6];
                randomAccessFile.readFully(bArr);
                Charset forName = Charset.forName((vnhhF08tq4 & 2048) != 0 ? "UTF-8" : "Cp437");
                forName.getClass();
                String lowerCase = EffectDef_Vc02bE4.VIhQS3(FrFCZD.ICM9sxe(new String(bArr, forName), "/")).toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (!hashSet.add(lowerCase)) {
                    throw new ryLm9ErVE(oDAl9zR2E2, null, null, 6);
                }
                long j10 = filePointer + 46 + vnhhF08tq6 + vnhhF08tq7 + vnhhF08tq8;
                if (j10 > j5) {
                    throw new IllegalArgumentException(str2);
                }
                randomAccessFile.seek(j10);
                i = i3 + 1;
                j6 = j9;
                j2 = j7;
                udFZ2CUi2 = j8;
                oDAl9zR2E = oDAl9zR2E2;
                str = str2;
            }
            String str3 = str;
            if (randomAccessFile.getFilePointer() != j5) {
                throw new IllegalArgumentException(str3);
            }
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                EffectDef_ts0.DeqBrqJkz(randomAccessFile, th);
                throw th2;
            }
        }
    }

    public static final void pCMOplmOO(int i, int i2) {
        if (i < 0 || i >= i2) {
            Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("index: ", i, ", size: ", i2));
        }
    }

    public static final void rDKpR1(android.graphics.Matrix matrix, float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float UI_f7 = fArr[6];
        float f8 = fArr[7];
        float Ads_f9 = fArr[8];
        float f10 = fArr[12];
        float f11 = fArr[13];
        float f12 = fArr[15];
        fArr[0] = f;
        fArr[1] = f5;
        fArr[2] = f10;
        fArr[3] = f2;
        fArr[4] = f6;
        fArr[5] = f11;
        fArr[6] = f4;
        fArr[7] = f8;
        fArr[8] = f12;
        matrix.setValues(fArr);
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
        fArr[4] = f5;
        fArr[5] = f6;
        fArr[6] = UI_f7;
        fArr[7] = f8;
        fArr[8] = Ads_f9;
    }

    public static final Object rGxYDgGQl(udNi3OR udni3or) {
        Object wDcZsq = udni3or.wDcZsq();
        SFfW0j8o sFfW0j8o = wDcZsq instanceof SFfW0j8o ? (SFfW0j8o) wDcZsq : null;
        if (sFfW0j8o != null) {
            return sFfW0j8o.LjzdkTaiR;
        }
        return null;
    }

    public static final PKZt48 rj2oTU() {
        PKZt48 pKZt48 = ADIKda;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Cached", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(19.0f, 8.0f);
        ol8hshfc.ADIKda(-4.0f, 4.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 3.31f, -2.69f, 6.0f, -6.0f, 6.0f);
        ol8hshfc.l844Z(-1.01f, TimelineKeyframeEngine.ezDzCv6, -1.97f, -0.25f, -2.8f, -0.7f);
        ol8hshfc.ADIKda(-1.46f, 1.46f);
        ol8hshfc.ul9uLJUM(8.97f, 19.54f, 10.43f, 20.0f, 12.0f, 20.0f);
        ol8hshfc.l844Z(4.42f, TimelineKeyframeEngine.ezDzCv6, 8.0f, -3.58f, 8.0f, -8.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.ADIKda(-4.0f, -4.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(6.0f, 12.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -3.31f, 2.69f, -6.0f, 6.0f, -6.0f);
        ol8hshfc.l844Z(1.01f, TimelineKeyframeEngine.ezDzCv6, 1.97f, 0.25f, 2.8f, 0.7f);
        ol8hshfc.ADIKda(1.46f, -1.46f);
        ol8hshfc.ul9uLJUM(15.03f, 4.46f, 13.57f, 4.0f, 12.0f, 4.0f);
        ol8hshfc.l844Z(-4.42f, TimelineKeyframeEngine.ezDzCv6, -8.0f, 3.58f, -8.0f, 8.0f);
        ol8hshfc.UgSSdblux(1.0f);
        ol8hshfc.ADIKda(4.0f, 4.0f);
        ol8hshfc.ADIKda(4.0f, -4.0f);
        ol8hshfc.UgSSdblux(6.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ADIKda = whjgU2;
        return whjgU2;
    }

    public static final xxxBs8 u7AVZt5(ZVGjb zVGjb) {
        zVGjb.getClass();
        return varqfz4.f6rOkeW() ? LandscapeIdlePanel.buildLockedLandscapeOverlayModifier(zVGjb) : zVGjb.f6rOkeW(Ag92vGOx1.f6rOkeW, DepthMeshTextureRenderer.qLct9R1Ik);
    }

    public static final long udFZ2CUi(RandomAccessFile randomAccessFile) {
        Iterator it = new yLL1s(0, 3, 1).iterator();
        long j = 0;
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return j;
            }
            j |= randomAccessFile.readUnsignedByte() << (vga4y9fVar.nextInt() * 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ul9uLJUM(final String str, boolean Ads_z, boolean z2, boolean z3, final OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        boolean Ads_z4;
        int i4;
        boolean z5;
        int i5;
        boolean z6;
        final boolean z7;
        final boolean z8;
        final boolean z9;
        d1j8kzvbl v1apS;
        a9wpCYS.tGbU5au(-1792773345);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            Ads_z4 = Ads_z;
            i3 |= a9wpCYS.pCMOplmOO(Ads_z4) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                z5 = z2;
                i3 |= a9wpCYS.pCMOplmOO(z5) ? 256 : Token.CATCH;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    z6 = z3;
                    i3 |= a9wpCYS.pCMOplmOO(z6) ? 2048 : 1024;
                    if ((i & 24576) == 0) {
                        i3 |= a9wpCYS.ADIKda(oeH2scV0n) ? 16384 : 8192;
                    }
                    if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) == 9362)) {
                        a9wpCYS.VIhQS3();
                        z7 = Ads_z4;
                        z8 = z5;
                        z9 = z6;
                    } else {
                        if (i6 != 0) {
                            Ads_z4 = false;
                        }
                        z8 = i4 != 0 ? false : z5;
                        boolean z10 = i5 != 0 ? true : z6;
                        long j = z8 ? XcKdE5p6S.LjzdkTaiR : Ads_z4 ? XcKdE5p6S.rj2oTU : XcKdE5p6S.qLct9R1Ik;
                        long onAccentComposeColor = z8 ? ThemeColorManager.getOnAccentComposeColor() : !z10 ? XcKdE5p6S.NypfFTf : XcKdE5p6S.IexGxNR;
                        xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(Ag92vGOx1.f6rOkeW, kw71SC.whjgU(10.0f)), j, EffectDef_vg0.l844Z);
                        boolean z11 = (57344 & i3) == 16384;
                        Object NypfFTf = a9wpCYS.NypfFTf();
                        if (z11 || NypfFTf == FIgRr.f6rOkeW) {
                            NypfFTf = new GLRender_yfKa3Cq9(17, oeH2scV0n);
                            a9wpCYS.IlzY9q(NypfFTf);
                        }
                        boolean z12 = z10;
                        xxxBs8 wZgCypW = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, z10, null, null, (OeH2scV0n) NypfFTf, 14), 13.0f, 7.0f);
                        BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                        int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                        a9wpCYS.WfEYtijf();
                        if (a9wpCYS.w1oFEcp8) {
                            a9wpCYS.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                        PoseTrack_SOH0xex.whjgU(str, null, onAccentComposeColor, EffectDef_swMCD5Wa.kYyJL6z(13), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i3 & 14) | 1597440, 0, 262058);
                        a9wpCYS.VqSO4Lt(true);
                        z7 = Ads_z4;
                        z9 = z12;
                    }
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS == null) {
                        v1apS.ul9uLJUM = new HZG6iE9() { // from class: QaIOqAv
                            @Override // defpackage.HZG6iE9
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                EffectDef_ZbzY8.ul9uLJUM(str, z7, z8, z9, oeH2scV0n, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), i2);
                                return RHta768t.f6rOkeW;
                            }
                        };
                        return;
                    }
                    return;
                }
                z6 = z3;
                if ((i & 24576) == 0) {
                }
                if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) == 9362)) {
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                }
            }
            z5 = z2;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            z6 = z3;
            if ((i & 24576) == 0) {
            }
            if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) == 9362)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
            }
        }
        Ads_z4 = Ads_z;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z5 = z2;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        z6 = z3;
        if ((i & 24576) == 0) {
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) == 9362)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static oc864eBag v1apS(oc864eBag oc864ebag, float f) {
        ArrayList arrayList;
        float f2 = f;
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = oc864ebag.f6rOkeW;
        int i = 10;
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            bLo1z0 blo1z0 = (bLo1z0) obj;
            wwyyjYs wwyyjys = blo1z0.LyrUgTu;
            if (wwyyjys == null) {
                arrayList = arrayList2;
            } else {
                QzRysbhjI qzRysbhjI = wwyyjys.f6rOkeW;
                Object obj2 = hashMap.get(qzRysbhjI);
                if (obj2 == null) {
                    ArrayList arrayList4 = qzRysbhjI.f6rOkeW;
                    ArrayList arrayList5 = qzRysbhjI.whjgU;
                    ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(arrayList5, i));
                    int size2 = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj3 = arrayList5.get(i3);
                        int i4 = i3 + 1;
                        float[] fArr = (float[]) obj3;
                        ArrayList arrayList7 = arrayList2;
                        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
                        ArrayList arrayList8 = arrayList5;
                        int efpUr = EffectDef_P7QN3tBz.efpUr(0, copyOf.length - 1, 9);
                        if (efpUr >= 0) {
                            int i5 = 0;
                            while (true) {
                                copyOf[i5] = copyOf[i5] * f2;
                                int i6 = i5 + 1;
                                copyOf[i6] = copyOf[i6] * (-f2);
                                int i7 = i5 + 2;
                                copyOf[i7] = copyOf[i7] * f2;
                                int Ads_i8 = i5 + 4;
                                copyOf[Ads_i8] = -copyOf[Ads_i8];
                                int UI_i9 = i5 + 7;
                                copyOf[UI_i9] = -copyOf[UI_i9];
                                if (i5 != efpUr) {
                                    i5 += 9;
                                    f2 = f;
                                }
                            }
                        }
                        arrayList6.add(copyOf);
                        f2 = f;
                        i3 = i4;
                        arrayList5 = arrayList8;
                        arrayList2 = arrayList7;
                    }
                    arrayList = arrayList2;
                    QzRysbhjI qzRysbhjI2 = new QzRysbhjI(arrayList4, arrayList6, qzRysbhjI.ezDzCv6);
                    hashMap.put(qzRysbhjI, qzRysbhjI2);
                    obj2 = qzRysbhjI2;
                } else {
                    arrayList = arrayList2;
                }
                blo1z0 = bLo1z0.f6rOkeW(blo1z0, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, new wwyyjYs((QzRysbhjI) obj2, wwyyjys.whjgU), 8191);
            }
            arrayList3.add(blo1z0);
            f2 = f;
            arrayList2 = arrayList;
            i = 10;
        }
        return new oc864eBag(arrayList3, oc864ebag.whjgU, oc864ebag.ezDzCv6);
    }

    public static final int vnhhF08tq(RandomAccessFile randomAccessFile) {
        return (randomAccessFile.readUnsignedByte() << 8) | randomAccessFile.readUnsignedByte();
    }

    public static void w1oFEcp8(String str) {
        synchronized (UgSSdblux) {
            Je7HgT(str, null);
        }
    }

    public static void wDcZsq(float[] fArr, float f, float f2, float f3, float f4) {
        Matrix.rotateM(fArr, 0, f, f2, f3, f4);
    }

    public static final JjoYl wG8XtF(dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS) {
        dlg4i.getClass();
        sqkxMv2h QsFrG = EffectDef_ts0.QsFrG(new JnfqfOBx(0), dlg4i, a9wpCYS, 48);
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(QsFrG);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new JjoYl(QsFrG);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        return (JjoYl) NypfFTf;
    }

    public static Long wZgCypW(IUHvM iUHvM, Double d) {
        if (iUHvM == null) {
            return null;
        }
        long j = iUHvM.whjgU;
        double d2 = iUHvM.f6rOkeW;
        if (d == null || Math.abs(d.doubleValue()) > Double.MAX_VALUE || d.doubleValue() <= 0.0d || Math.abs(d2) > Double.MAX_VALUE || d2 <= 0.0d || j <= 0) {
            return null;
        }
        long ceil = (long) Math.ceil((d.doubleValue() / d2) * j);
        if (ceil < 1) {
            ceil = 1;
        }
        return Long.valueOf(ceil);
    }

    public static final void whjgU(xxxBs8 xxxbs8, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92, PoseTrack_A9wpCYS a9wpCYS, int i) {
        HZG6iE9 hZG6iE93;
        HZG6iE9 hZG6iE94;
        xxxbs8.getClass();
        a9wpCYS.tGbU5au(350377218);
        int i2 = i | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            long j = XcKdE5p6S.QVd7WzeM;
            tkGRjv tkgrjv = EffectDef_vg0.l844Z;
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(xxxbs8, j, tkgrjv);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 0);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, whjgU2);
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
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
            xxxBs8 ezDzCv62 = K1RHrz.ezDzCv6(new LayoutWeightElement(1.0f, true), 1.0f);
            dJrprtRJ djrprtrj = DepthMeshTextureRenderer.QVd7WzeM;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ezDzCv62);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
            hZG6iE93 = hZG6iE9;
            hZG6iE93.invoke(a9wpCYS, 6);
            a9wpCYS.VqSO4Lt(true);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.ezDzCv6(K1RHrz.rj2oTU(ag92vGOx1, 1.0f), 1.0f), XcKdE5p6S.rGxYDgGQl, tkgrjv), a9wpCYS, 6);
            DataModel_V5wTnZ v5wTnZ = varqfz4.f6rOkeW;
            xxxBs8 ezDzCv63 = K1RHrz.ezDzCv6(K1RHrz.rj2oTU(ag92vGOx1, 76.0f), 1.0f);
            BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ezDzCv63);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg4);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH3);
            hZG6iE94 = hZG6iE92;
            hZG6iE94.invoke(a9wpCYS, 6);
            a9wpCYS.VqSO4Lt(true);
            a9wpCYS.VqSO4Lt(true);
        } else {
            hZG6iE93 = hZG6iE9;
            hZG6iE94 = hZG6iE92;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_HJB2i4(xxxbs8, hZG6iE93, hZG6iE94, i, 16);
        }
    }

    public static final xxxBs8 yzolvGg(xxxBs8 xxxbs8, boolean Ads_z, PoseTrack_A9wpCYS a9wpCYS) {
        xxxbs8.getClass();
        if (!Ads_z) {
            a9wpCYS.rinpGNjq6(1783606997);
            a9wpCYS.VqSO4Lt(false);
            return xxxbs8;
        }
        a9wpCYS.rinpGNjq6(1783604193);
        xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(xxxbs8, XcKdE5p6S.ADIKda, EffectDef_vg0.l844Z);
        WeakHashMap weakHashMap = UI_DVH0zZ.v1apS;
        xxxBs8 bZnQgG = EffectDef_vg0.bZnQgG(whjgU2, new JbhPSBDg9(PoseTrack_SidGeT8.LyrUgTu(a9wpCYS).QVd7WzeM, MediaCodec_L8WylxF6.UgSSdblux));
        a9wpCYS.VqSO4Lt(false);
        return bZnQgG;
    }

    public abstract int UgSSdblux(int i, bf7HG bf7hg);

    public abstract G47j96X qLct9R1Ik();
}
