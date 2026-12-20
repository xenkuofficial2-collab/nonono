package defpackage;

import android.content.Context;
import java.Ads_io.File;
import java.Ads_io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.util.LinkedHashSet;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public abstract class GZJKf1Pc {
    public static boolean UgSSdblux;
    public static volatile File f6rOkeW;
    public static final ConcurrentHashMap whjgU = new ConcurrentHashMap();
    public static final ConcurrentHashMap.KeySetView ezDzCv6 = ConcurrentHashMap.newKeySet();
    public static final ConcurrentHashMap.KeySetView ul9uLJUM = ConcurrentHashMap.newKeySet();
    public static final GLRender_lv1 l844Z = new GLRender_lv1(18, (byte) 0);
    public static final ExecutorService HFMOOd6dn = Executors.newSingleThreadExecutor(new sQ0XsBTfx(9));

    public static void UgSSdblux(File file) {
        File parentFile = file.getParentFile();
        File[] listFiles = parentFile != null ? parentFile.listFiles(new VfysDNL(3)) : null;
        if (listFiles == null) {
            listFiles = new File[0];
        }
        long j = 0;
        for (File file2 : listFiles) {
            j += file2.length();
        }
        for (File file3 : vgE25n5N.vw9q9qHLp(listFiles, new H6eEapd(26))) {
            if (j <= 536870912) {
                return;
            }
            if (!EffectDef_kpF3wsvz.efpUr(file3, file)) {
                long length = file3.length();
                if (file3.delete()) {
                    j -= length;
                }
            }
        }
    }

    public static void ezDzCv6(Context context) {
        f6rOkeW = new File(context.getApplicationContext().getCacheDir(), "preview-pcm-v1");
    }

    public static void f6rOkeW(String str, boolean Ads_z) {
        GLRender_lv1 lv1Var = l844Z;
        synchronized (lv1Var) {
            if (ezDzCv6.add(str)) {
                LinkedHashSet linkedHashSet = (LinkedHashSet) lv1Var.AAWjF6fH;
                LinkedHashSet linkedHashSet2 = (LinkedHashSet) lv1Var.QVd7WzeM;
                str.getClass();
                if (!str.equals((String) lv1Var.ETXmI) && !linkedHashSet2.contains(str)) {
                    if (Ads_z) {
                        linkedHashSet.remove(str);
                        linkedHashSet2.add(str);
                    } else if (!linkedHashSet.contains(str)) {
                        linkedHashSet.add(str);
                    }
                }
            } else if (Ads_z) {
                str.getClass();
                if (((LinkedHashSet) lv1Var.AAWjF6fH).remove(str)) {
                    ((LinkedHashSet) lv1Var.QVd7WzeM).add(str);
                }
            }
            if (!UgSSdblux && (!((LinkedHashSet) lv1Var.AAWjF6fH).isEmpty() || !((LinkedHashSet) lv1Var.QVd7WzeM).isEmpty())) {
                UgSSdblux = true;
                HFMOOd6dn.execute(new GLRender_jWmbC7V0(5));
            }
        }
    }

    public static boolean l844Z(String str) {
        Object qTFpCLH;
        Object qTFpCLH2;
        HfW5n hfW5n;
        File whjgU2 = whjgU(str);
        if (whjgU2 == null) {
            return false;
        }
        String name = whjgU2.getName();
        ConcurrentHashMap.KeySetView keySetView = ul9uLJUM;
        if (keySetView.contains(name)) {
            return false;
        }
        if (whjgU2.isFile()) {
            return true;
        }
        CompletableFuture completableFuture = new CompletableFuture();
        String name2 = whjgU2.getName();
        ConcurrentHashMap concurrentHashMap = whjgU;
        CompletableFuture completableFuture2 = (CompletableFuture) concurrentHashMap.putIfAbsent(name2, completableFuture);
        if (completableFuture2 != null) {
            try {
                qTFpCLH = (Boolean) completableFuture2.get();
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            Object obj = Boolean.FALSE;
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = obj;
            }
            return ((Boolean) qTFpCLH).booleanValue();
        }
        File file = new File(whjgU2.getParentFile(), v9PYFr2V.AAWjF6fH(whjgU2.getName(), ".tmp"));
        try {
            File parentFile = whjgU2.getParentFile();
            parentFile.getClass();
            if (!parentFile.mkdirs()) {
                File parentFile2 = whjgU2.getParentFile();
                parentFile2.getClass();
                if (!parentFile2.isDirectory()) {
                    throw new IllegalStateException("Check failed.");
                }
            }
            hfW5n = new HfW5n(file);
            try {
            } finally {
            }
        } catch (Throwable th2) {
            qTFpCLH2 = new DataModel_QTFpCLH(th2);
        }
        if (!ModelVideoImportPipeline.rDKpR1(str, new uQa1eLz(hfW5n))) {
            throw new IllegalStateException("Check failed.");
        }
        RandomAccessFile randomAccessFile = hfW5n.ADIKda;
        if (hfW5n.AAWjF6fH > 0) {
            byte[] array = ByteBuffer.allocate(16).order(ByteOrder.LITTLE_ENDIAN).putInt(1262899249).putInt(48000).putLong(hfW5n.AAWjF6fH).array();
            randomAccessFile.seek(0L);
            randomAccessFile.write(array);
        } else {
            Analytics_hLre3N.wZgCypW("Empty audio cache");
        }
        Graphics_lc1.O6GpiiET(hfW5n);
        if (!file.renameTo(whjgU2)) {
            throw new IllegalStateException("Check failed.");
        }
        UgSSdblux(whjgU2);
        JAvXTOIr7 jAvXTOIr7 = u0PklcW1.f6rOkeW;
        u0PklcW1.f6rOkeW("PCM ready for " + new File(str).getName() + ": " + (whjgU2.length() / 1024) + "KiB");
        qTFpCLH2 = Boolean.TRUE;
        Throwable f6rOkeW2 = DataModel_YFwOZ.f6rOkeW(qTFpCLH2);
        if (f6rOkeW2 != null) {
            keySetView.add(whjgU2.getName());
            file.delete();
            JAvXTOIr7 jAvXTOIr72 = u0PklcW1.f6rOkeW;
            u0PklcW1.f6rOkeW("PCM preparation unavailable for " + new File(str).getName() + ": " + f6rOkeW2.getClass().getSimpleName());
        }
        Boolean bool = Boolean.FALSE;
        if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
            qTFpCLH2 = bool;
        }
        Boolean bool2 = (Boolean) qTFpCLH2;
        boolean booleanValue = bool2.booleanValue();
        completableFuture.complete(bool2);
        concurrentHashMap.remove(whjgU2.getName(), completableFuture);
        return booleanValue;
    }

    public static b8UgUGh7 ul9uLJUM(String str) {
        Object qTFpCLH;
        str.getClass();
        File whjgU2 = whjgU(str);
        if (whjgU2 != null) {
            if (whjgU2.isFile()) {
                try {
                    qTFpCLH = new b8UgUGh7(whjgU2);
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                boolean Ads_z = qTFpCLH instanceof DataModel_QTFpCLH;
                if (!Ads_z) {
                    whjgU2.setLastModified(System.currentTimeMillis());
                }
                if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
                    whjgU2.delete();
                }
                return (b8UgUGh7) (Ads_z ? null : qTFpCLH);
            }
            if (!ul9uLJUM.contains(whjgU2.getName()) && !whjgU.containsKey(whjgU2.getName())) {
                ezDzCv6.remove(str);
            }
        }
        return null;
    }

    public static File whjgU(String str) {
        File file = f6rOkeW;
        if (file == null) {
            return null;
        }
        File file2 = new File(str);
        if (!file2.isFile()) {
            return null;
        }
        String str2 = str + "|" + file2.length() + "|" + file2.lastModified();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str2.getBytes(ePEtAg9.f6rOkeW);
        bytes.getClass();
        byte[] digest = messageDigest.digest(bytes);
        digest.getClass();
        return new File(file, vgE25n5N.qKXwb9(digest, "", new eLrpWci2(24), 30).concat(".pcm"));
    }
}
