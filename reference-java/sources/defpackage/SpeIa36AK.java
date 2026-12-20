package defpackage;

import android.os.Looper;
import com.alluka.keyflawx.auth.AuthConfig;
import java.Ads_io.BufferedReader;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.Closeable;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileOutputStream;
import java.Ads_io.StringWriter;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class SpeIa36AK {
    public static final Object[] VjuiSz15 = new Object[0];

    public static void CGCJaHsiIM(Object obj) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        OoSFfuaRsz(nullPointerException, SpeIa36AK.class.getName());
        throw nullPointerException;
    }

    public static int DPcYq08IPM(float f) {
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f);
    }

    public static void GKq38MfC(Object obj, String str) {
        if (obj == null) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = SpeIa36AK.class.getName();
            int i = 0;
            while (!stackTrace[i].getClassName().equals(name)) {
                i++;
            }
            while (stackTrace[i].getClassName().equals(name)) {
                i++;
            }
            StackTraceElement stackTraceElement = stackTrace[i];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null Net_is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            OoSFfuaRsz(nullPointerException, SpeIa36AK.class.getName());
            throw nullPointerException;
        }
    }

    public static boolean GNJJJSAf(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static final void IIZXRTC(File file) {
        File[] listFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                IIZXRTC(file2);
            }
        }
        file.delete();
    }

    public static long KFWzVXZUa(double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d);
    }

    public static void OoSFfuaRsz(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    public static lavxrMEB PQeTSVc(JSONObject jSONObject) {
        boolean Ads_z;
        List list;
        String CGCJaHsiIM = PoseTrack_sBdI1DoRUZ.CGCJaHsiIM(w0KhwPmH4());
        boolean optBoolean = jSONObject.optBoolean("app_enabled", true);
        boolean optBoolean2 = jSONObject.optBoolean("maintenance_mode", false);
        String optString = jSONObject.optString("maintenance_title", "Temporarily Unavailable");
        String optString2 = jSONObject.optString("maintenance_message", "KeyflawX Net_is currently under maintenance. Please try again later.");
        String optString3 = jSONObject.optString("minimum_version", "0.0.1");
        int optInt = jSONObject.optInt("minimum_build", 0);
        String optString4 = jSONObject.optString("latest_version", AuthConfig.APP_VERSION);
        int optInt2 = jSONObject.optInt("latest_build", 45);
        String optString5 = jSONObject.optString("release_date", "2026-12-07");
        String optString6 = jSONObject.optString("update_url", CGCJaHsiIM);
        String optString7 = jSONObject.optString("telegram_url", CGCJaHsiIM);
        String optString8 = jSONObject.optString("update_title", "Update Required");
        String optString9 = jSONObject.optString("update_message", "A newer version Ads_of KeyflawX Net_is available. Please update to continue.");
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("changelog");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            Ads_z = optBoolean2;
            int i = 0;
            while (i < length) {
                int i2 = length;
                String obj = DtCPkAhvHS.YlnM712G(optJSONArray.optString(i, "")).toString();
                if (obj.length() > 0) {
                    arrayList.add(obj);
                }
                i++;
                length = i2;
            }
        } else {
            Ads_z = optBoolean2;
            String optString10 = jSONObject.optString("changelog", "");
            if (!DtCPkAhvHS.rGbTXx59A(optString10)) {
                Pattern compile = Pattern.compile("\\r?\\n");
                UHRdfFZU(compile, "compile(...)");
                GKq38MfC(optString10, "input");
                Matcher matcher = compile.matcher(optString10);
                if (matcher.find()) {
                    ArrayList arrayList2 = new ArrayList(10);
                    int i3 = 0;
                    do {
                        arrayList2.add(optString10.subSequence(i3, matcher.start()).toString());
                        i3 = matcher.end();
                    } while (matcher.find());
                    arrayList2.add(optString10.subSequence(i3, optString10.length()).toString());
                    list = arrayList2;
                } else {
                    list = MLInfer_YEM40JkT.be1UVu8(optString10.toString());
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String obj2 = DtCPkAhvHS.YlnM712G((String) it.next()).toString();
                    if (DtCPkAhvHS.Zzys6L4(obj2, "- ") || DtCPkAhvHS.Zzys6L4(obj2, "• ")) {
                        String substring = obj2.substring(2);
                        UHRdfFZU(substring, "substring(...)");
                        obj2 = DtCPkAhvHS.YlnM712G(substring).toString();
                    }
                    if (obj2.length() > 0) {
                        arrayList.add(obj2);
                    }
                }
            }
        }
        return new lavxrMEB(optBoolean, Ads_z, optString, optString2, optString3, optInt, optString4, optInt2, optString5, optString6, optString7, optString8, optString9, arrayList, jSONObject.optBoolean("enable_new_editor", true), jSONObject.optBoolean("enable_ai_features", true), jSONObject.optBoolean("enable_experimental_effects", false), jSONObject.optBoolean("enable_cloud_features", true), jSONObject.optBoolean("enable_beta_features", false));
    }

    public static final Object[] RgszFzzQd(Collection collection, Object[] objArr) {
        Object[] objArr2;
        int size = collection.size();
        int i = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArr2 = objArr;
                } else {
                    Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    gF9zmS4(newInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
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
                        UHRdfFZU(objArr2, "copyOf(...)");
                    } else if (!it.hasNext()) {
                        if (objArr2 == objArr) {
                            objArr[i2] = null;
                            return objArr;
                        }
                        Object[] copyOf = Arrays.copyOf(objArr2, i2);
                        UHRdfFZU(copyOf, "copyOf(...)");
                        return copyOf;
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

    public static void TmbWSdE() {
        Graphics_G5cJYzR g5cJYzR = (Graphics_G5cJYzR) UI_jKZ8nzRQhB.CGCJaHsiIM.get();
        if (g5cJYzR == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            g5cJYzR.CGCJaHsiIM();
        } else {
            UI_jKZ8nzRQhB.VjuiSz15.post(new UI_rfDOEE8y6(5));
        }
    }

    public static void UHRdfFZU(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str.concat(" must not be null"));
        OoSFfuaRsz(nullPointerException, SpeIa36AK.class.getName());
        throw nullPointerException;
    }

    public static final Object[] UycxZ1sk(Collection collection) {
        int size = collection.size();
        Object[] objArr = VjuiSz15;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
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
                        UHRdfFZU(objArr2, "copyOf(...)");
                    } else if (!it.hasNext()) {
                        Object[] copyOf = Arrays.copyOf(objArr2, i2);
                        UHRdfFZU(copyOf, "copyOf(...)");
                        return copyOf;
                    }
                    i = i2;
                }
            }
        }
        return objArr;
    }

    public static String VjuiSz15(byte[] bArr, int i) {
        byte[] bArr2 = new byte[bArr.length];
        int i2 = i ^ 1531279968;
        int length = bArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            i2 = (i2 * 1664525) + 1013904223;
            bArr2[i3] = (byte) (bArr[i3] ^ ((i2 >>> 16) & 255));
        }
        return new String(bArr2, zBCF1fWsz6.VjuiSz15);
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x0173, code lost:
    
        r11.append("Invalid suite package: missing or empty suite.json ID.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0178, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final RVOPG4v9f be1UVu8(File file, File file2, StringBuilder sb) {
        File file3;
        boolean Ads_z;
        if (file.exists()) {
            try {
                String rebHBOT7M = rebHBOT7M(file);
                if (rebHBOT7M != null && !DtCPkAhvHS.rGbTXx59A(rebHBOT7M)) {
                    String obj = DtCPkAhvHS.YlnM712G(rebHBOT7M).toString();
                    Pattern compile = Pattern.compile("[^a-zA-Z0-9_-]");
                    UHRdfFZU(compile, "compile(...)");
                    GKq38MfC(obj, "input");
                    String replaceAll = compile.matcher(obj).replaceAll("_");
                    UHRdfFZU(replaceAll, "replaceAll(...)");
                    file3 = new File(file2, ".staging_" + replaceAll + '_' + System.currentTimeMillis());
                    try {
                        IIZXRTC(file3);
                        file3.mkdirs();
                        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));
                        try {
                            byte[] bArr = new byte[8192];
                            while (true) {
                                ZipEntry nextEntry = zipInputStream.getNextEntry();
                                if (nextEntry == null) {
                                    break;
                                }
                                String name = nextEntry.getName();
                                if (name != null && !DtCPkAhvHS.RgszFzzQd(name, "..") && !DtCPkAhvHS.Zzys6L4(name, "/")) {
                                    File file4 = new File(file3, name);
                                    if (nextEntry.isDirectory()) {
                                        file4.mkdirs();
                                    } else {
                                        File parentFile = file4.getParentFile();
                                        if (parentFile != null && !parentFile.exists()) {
                                            parentFile.mkdirs();
                                        }
                                        FileOutputStream fileOutputStream = new FileOutputStream(file4);
                                        while (true) {
                                            try {
                                                int read = zipInputStream.read(bArr);
                                                if (read == -1) {
                                                    break;
                                                }
                                                fileOutputStream.write(bArr, 0, read);
                                            } finally {
                                            }
                                        }
                                        fileOutputStream.close();
                                    }
                                    zipInputStream.closeEntry();
                                }
                            }
                            zipInputStream.close();
                            RVOPG4v9f w0KhwPmH4 = MLInfer_YEM40JkT.w0KhwPmH4(file3);
                            if (w0KhwPmH4 == null) {
                                if (sb != null) {
                                    sb.append("Failed to parse suite metadata from suite.json.");
                                }
                                IIZXRTC(file3);
                                return null;
                            }
                            if (w0KhwPmH4.gF9zmS4.isEmpty()) {
                                if (sb != null) {
                                    sb.append("Suite package contains Ads_no valid effects in effects/ directory.");
                                }
                                IIZXRTC(file3);
                                return null;
                            }
                            ArrayList arrayList = w0KhwPmH4.gF9zmS4;
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                M4FSz2N1fE m4FSz2N1fE = (M4FSz2N1fE) obj2;
                                String str = m4FSz2N1fE.GNJJJSAf;
                                if (str != null && !DtCPkAhvHS.rGbTXx59A(str)) {
                                    Ads_z = true;
                                    boolean isEmpty = m4FSz2N1fE.GKq38MfC.isEmpty();
                                    if (Ads_z && isEmpty) {
                                        if (sb != null) {
                                            sb.append("Effect '" + m4FSz2N1fE.gF9zmS4 + "' has empty shader.glsl.");
                                        }
                                        IIZXRTC(file3);
                                        return null;
                                    }
                                }
                                Ads_z = false;
                                boolean isEmpty2 = m4FSz2N1fE.GKq38MfC.isEmpty();
                                if (Ads_z) {
                                }
                            }
                            File file5 = new File(file2, replaceAll);
                            if (file5.exists()) {
                                IIZXRTC(file5);
                            }
                            if (!file3.renameTo(file5)) {
                                sJLpDVHI(file3, file5);
                                IIZXRTC(file3);
                            }
                            return MLInfer_YEM40JkT.w0KhwPmH4(file5);
                        } finally {
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (sb != null) {
                            sb.append("Import error: " + th.getMessage());
                        }
                        if (file3 != null) {
                            IIZXRTC(file3);
                        }
                        return null;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                file3 = null;
            }
        } else if (sb != null) {
            sb.append("Source package file not found.");
            return null;
        }
        return null;
    }

    public static final void c3kDDFvK3(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                if (th != th2) {
                    Integer num = O3hpRvT8.VjuiSz15;
                    if (num == null || num.intValue() >= 19) {
                        th.addSuppressed(th2);
                        return;
                    }
                    Method method = wo1RtZAKz.VjuiSz15;
                    if (method != null) {
                        method.invoke(th, th2);
                    }
                }
            }
        }
    }

    public static void gF9zmS4(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        OoSFfuaRsz(nullPointerException, SpeIa36AK.class.getName());
        throw nullPointerException;
    }

    public static final String hwGIq43(String str) {
        return VjuiSz15(new byte[]{45, 10, -29, 14, -107, 103, 65, 3, 5, Byte.MIN_VALUE, 110, -63, -61, 88, -26, 66, -43, -35, -123, 104, -62, -54, 69, -81, 104, -31, 103, 35, 29, 102, -112, -55, -15, 77, 77, 98, 30, 108, -62, -92, -42, 14, 67, 29, -12, 76, 41, 66, -60, 75, 99, 61, -30, 117, -121, 53, -74, 12, -77, 107, -114, 96, -46}, 2058577137) + str + VjuiSz15(new byte[]{-33, -11, 63, 103, -96, 82, -127, 28, -33, 126}, 1111393557);
    }

    public static final String iAaOLnv(BufferedReader bufferedReader) {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int read = bufferedReader.read(cArr);
        while (read >= 0) {
            stringWriter.write(cArr, 0, read);
            read = bufferedReader.read(cArr);
        }
        String stringWriter2 = stringWriter.toString();
        UHRdfFZU(stringWriter2, "toString(...)");
        return stringWriter2;
    }

    public static Set oS1pctgTVU(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return My7Calf.VjuiSz15;
        }
        if (length == 1) {
            Set singleton = Collections.singleton(objArr[0]);
            UHRdfFZU(singleton, "singleton(...)");
            return singleton;
        }
        int length2 = objArr.length;
        if (length2 >= 0) {
            length2 = length2 < 3 ? length2 + 1 : length2 < 1073741824 ? (int) ((length2 / 0.75f) + 1.0f) : Integer.MAX_VALUE;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(length2);
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }

    public static final String rebHBOT7M(File file) {
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        zipInputStream.close();
                        return null;
                    }
                    String name = nextEntry.getName();
                    if (name != null && (name.equalsIgnoreCase("suite.json") || name.endsWith("/suite.json"))) {
                        break;
                    }
                    zipInputStream.closeEntry();
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int read = zipInputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                String optString = new JSONObject(new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8)).optString("id", "");
                if (optString.length() == 0) {
                    optString = null;
                }
                zipInputStream.close();
                return optString;
            } finally {
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void sJLpDVHI(File file, File file2) {
        if (file.isDirectory()) {
            file2.mkdirs();
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file3 : listFiles) {
                    sJLpDVHI(file3, new File(file2, file3.getName()));
                }
                return;
            }
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read == -1) {
                        fileOutputStream.close();
                        fileInputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                c3kDDFvK3(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static final String w0KhwPmH4() {
        return VjuiSz15(new byte[]{90, 43, 110, 98, 58, -40, 78, 32, -104, -38, 107, -44, 82, 121, -88, 68, 0, 48, 126, -53, 87, 56, -40, 57, -9, 58, -108, 57, 89, 62}, 77644785);
    }

    public static void wMfnL4Ss(String str) {
        bCGxr6C bcgxr6c = new bCGxr6C("lateinit property " + str + " has not been initialized");
        OoSFfuaRsz(bcgxr6c, SpeIa36AK.class.getName());
        throw bcgxr6c;
    }
}
