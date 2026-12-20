package defpackage;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.alluka.keyflawx.MainActivity;
import com.alluka.keyflawx.auth.AccountPolicyManager;
import com.alluka.keyflawx.effects.loader.SuiteRegistrar;
import java.Ads_io.File;
import java.Ads_io.FileNotFoundException;
import java.Ads_io.FileOutputStream;
import java.Ads_io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class UI_mkTB6dO {
    public static volatile Context CGCJaHsiIM;
    public static Toast GKq38MfC;
    public static boolean UHRdfFZU;
    public static final UI_mkTB6dO VjuiSz15 = new UI_mkTB6dO();
    public static volatile WeakReference GNJJJSAf = new WeakReference(null);
    public static final ArrayList gF9zmS4 = new ArrayList();

    public static void CGCJaHsiIM(String str, String str2) {
        File UHRdfFZU2;
        if (str2 != null) {
            try {
                SpeIa36AK.IIZXRTC(new File(str2));
            } catch (Throwable unused) {
            }
        }
        if (str == null || (UHRdfFZU2 = UHRdfFZU()) == null) {
            return;
        }
        String obj = DtCPkAhvHS.YlnM712G(str).toString();
        Pattern compile = Pattern.compile("[^a-zA-Z0-9_-]");
        SpeIa36AK.UHRdfFZU(compile, "compile(...)");
        SpeIa36AK.GKq38MfC(obj, "input");
        String replaceAll = compile.matcher(obj).replaceAll("_");
        SpeIa36AK.UHRdfFZU(replaceAll, "replaceAll(...)");
        try {
            SpeIa36AK.IIZXRTC(new File(UHRdfFZU2, str));
            SpeIa36AK.IIZXRTC(new File(UHRdfFZU2, replaceAll));
        } catch (Throwable unused2) {
        }
        File[] listFiles = UHRdfFZU2.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (file != null && file.isDirectory()) {
                    String name = file.getName();
                    if (SpeIa36AK.GNJJJSAf(name, str) || DtCPkAhvHS.G6qHT2S(name, replaceAll)) {
                        SpeIa36AK.IIZXRTC(file);
                    } else {
                        try {
                            File file2 = new File(file, "suite.json");
                            if (file2.exists() && file2.isFile() && str.equals(new JSONObject(MLInfer_YEM40JkT.KFWzVXZUa(file2)).optString("id", ""))) {
                                SpeIa36AK.IIZXRTC(file);
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        }
    }

    public static final synchronized void GKq38MfC(MainActivity mainActivity) {
        synchronized (UI_mkTB6dO.class) {
            GNJJJSAf = new WeakReference(mainActivity);
            CGCJaHsiIM = mainActivity.getApplicationContext();
            if (!UHRdfFZU) {
                UHRdfFZU = true;
                Thread thread = new Thread(new UI_rfDOEE8y6(12), "kf-suite-init");
                thread.setDaemon(true);
                thread.start();
            }
        }
    }

    public static File GNJJJSAf(Uri uri) {
        Context context = CGCJaHsiIM;
        if (context == null) {
            throw new IllegalStateException("SuiteManager context Net_is not initialized");
        }
        File file = new File(context.getCacheDir(), "import_temp_" + System.currentTimeMillis() + ".kfpack");
        InputStream openInputStream = context.getContentResolver().openInputStream(uri);
        if (openInputStream == null) {
            throw new FileNotFoundException("Unable to open input stream for " + uri);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = openInputStream.read(bArr);
                    if (read == -1) {
                        fileOutputStream.close();
                        openInputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } finally {
        }
    }

    public static final void IIZXRTC() {
        ArrayList arrayList;
        synchronized (VjuiSz15) {
            arrayList = new ArrayList(gF9zmS4);
        }
        if (arrayList.isEmpty()) {
            Thread thread = new Thread(new UI_rfDOEE8y6(11), "kf-suite-catalog");
            thread.setDaemon(true);
            thread.start();
        } else {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                SuiteRegistrar.GNJJJSAf((RVOPG4v9f) obj);
            }
        }
    }

    public static File UHRdfFZU() {
        Activity gF9zmS42;
        Context context = CGCJaHsiIM;
        if (context == null && (gF9zmS42 = gF9zmS4()) != null) {
            context = gF9zmS42.getApplicationContext();
            CGCJaHsiIM = context;
        }
        if (context != null) {
            return new File(context.getFilesDir(), "effect_suites");
        }
        return null;
    }

    public static final void VjuiSz15(File file) {
        String absolutePath;
        File[] listFiles;
        if (AccountPolicyManager.isFeatureAllowed("plugins")) {
            ArrayList arrayList = new ArrayList(new BkYNKnkbrY(new String[]{"/storage/emulated/0/Download/Telegram", "/storage/emulated/0/Download/Keyflaw", "/storage/emulated/0/Download", "/storage/emulated/0/Documents/Keyflaw/Effects", "/storage/emulated/0/Documents/Keyflaw", "/storage/emulated/0/Documents", "/storage/emulated/0/Android/media/com.eureka.keytools", "/storage/emulated/0/Android/data/org.telegram.messenger/files/Telegram/Telegram Files", "/storage/emulated/0/Android/data/org.telegram.messenger/files/Telegram/Telegram Documents"}));
            Context context = CGCJaHsiIM;
            if (context != null) {
                try {
                    File externalFilesDir = context.getExternalFilesDir(null);
                    if (externalFilesDir != null && (absolutePath = externalFilesDir.getAbsolutePath()) != null) {
                        arrayList.add(absolutePath);
                    }
                } catch (Throwable unused) {
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                try {
                    File file2 = new File((String) obj);
                    if (file2.exists() && file2.isDirectory() && (listFiles = file2.listFiles()) != null) {
                        for (File file3 : listFiles) {
                            if (file3 != null && file3.isFile()) {
                                String lowerCase = file3.getName().toLowerCase(Locale.ROOT);
                                SpeIa36AK.UHRdfFZU(lowerCase, "toLowerCase(...)");
                                if (lowerCase.endsWith(".kfpack") || lowerCase.endsWith(".kf")) {
                                    String rebHBOT7M = SpeIa36AK.rebHBOT7M(file3);
                                    String obj2 = rebHBOT7M != null ? DtCPkAhvHS.YlnM712G(rebHBOT7M).toString() : null;
                                    if (obj2 != null && obj2.length() != 0) {
                                        Pattern compile = Pattern.compile("[^a-zA-Z0-9_-]");
                                        SpeIa36AK.UHRdfFZU(compile, "compile(...)");
                                        String replaceAll = compile.matcher(obj2).replaceAll("_");
                                        SpeIa36AK.UHRdfFZU(replaceAll, "replaceAll(...)");
                                        if (!new File(new File(file, replaceAll), "suite.json").exists() && !new File(new File(file, obj2), "suite.json").exists()) {
                                            SpeIa36AK.be1UVu8(file3, file, null);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public static final void be1UVu8(String str) {
        new Handler(Looper.getMainLooper()).post(new UI_cJB1w7ykp(str, 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0077, code lost:
    
        if (r0.endsWith(".kfplug") != false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean c3kDDFvK3(Activity activity, Uri uri) {
        String str;
        Uri uri2;
        String str2;
        String uri3 = uri.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = uri3.toLowerCase(locale);
        SpeIa36AK.UHRdfFZU(lowerCase, "toLowerCase(...)");
        String path = uri.getPath();
        if (path != null) {
            str = path.toLowerCase(locale);
            SpeIa36AK.UHRdfFZU(str, "toLowerCase(...)");
        } else {
            str = "";
        }
        if (!lowerCase.endsWith(".kfpack") && !lowerCase.endsWith(".kfplug") && !str.endsWith(".kfpack") && !str.endsWith(".kfplug")) {
            try {
                uri2 = uri;
                try {
                    Cursor query = activity.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                String string = query.getString(0);
                                if (string != null) {
                                    str2 = string.toLowerCase(locale);
                                    SpeIa36AK.UHRdfFZU(str2, "toLowerCase(...)");
                                } else {
                                    str2 = null;
                                }
                                if (str2 != null) {
                                    if (!str2.endsWith(".kfpack")) {
                                    }
                                    query.close();
                                    return true;
                                }
                            }
                            query.close();
                        } finally {
                        }
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                uri2 = uri;
            }
            try {
                InputStream openInputStream = activity.getContentResolver().openInputStream(uri2);
                if (openInputStream != null) {
                    try {
                        ZipInputStream zipInputStream = new ZipInputStream(openInputStream);
                        int i = 0;
                        while (i < 64) {
                            try {
                                ZipEntry nextEntry = zipInputStream.getNextEntry();
                                if (nextEntry == null) {
                                    break;
                                }
                                i++;
                                String name = nextEntry.getName();
                                if (name == null || !(name.equalsIgnoreCase("suite.json") || name.endsWith("/suite.json"))) {
                                    zipInputStream.closeEntry();
                                } else {
                                    zipInputStream.close();
                                    openInputStream.close();
                                }
                            } finally {
                            }
                        }
                        zipInputStream.close();
                        openInputStream.close();
                    } finally {
                    }
                }
            } catch (Throwable unused3) {
            }
            return false;
        }
        return true;
    }

    public static final Activity gF9zmS4() {
        Activity activity = (Activity) GNJJJSAf.get();
        return (activity == null || activity.isFinishing() || activity.isDestroyed()) ? UI_f3UpLYpsfx.GKq38MfC() : activity;
    }

    public static final synchronized void sJLpDVHI() {
        RVOPG4v9f w0KhwPmH4;
        synchronized (UI_mkTB6dO.class) {
            try {
                gF9zmS4.clear();
                File UHRdfFZU2 = UHRdfFZU();
                if (UHRdfFZU2 == null) {
                    return;
                }
                if (!UHRdfFZU2.exists()) {
                    UHRdfFZU2.mkdirs();
                }
                VjuiSz15(UHRdfFZU2);
                File[] listFiles = UHRdfFZU2.listFiles();
                if (listFiles == null) {
                    return;
                }
                for (File file : listFiles) {
                    if (file.isDirectory() && !DtCPkAhvHS.Zzys6L4(file.getName(), ".") && (w0KhwPmH4 = MLInfer_YEM40JkT.w0KhwPmH4(file)) != null) {
                        gF9zmS4.add(w0KhwPmH4);
                        if (SuiteRegistrar.VjuiSz15()) {
                            SuiteRegistrar.GNJJJSAf(w0KhwPmH4);
                        }
                    }
                }
            } finally {
            }
        }
    }
}
